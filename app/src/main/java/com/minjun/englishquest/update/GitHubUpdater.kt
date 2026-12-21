package com.minjun.englishquest.update

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * 공용 다운로드 허브(i9eRun/app-releases)의 앱별 매니페스트(apps/<appId>/latest.json) 모델.
 */
@Serializable
data class HubAppManifest(
    val appId: String = "",
    val appName: String = "",
    val versionName: String = "",
    val versionCode: Int = 0,
    val releaseTag: String = "",
    val apkDownloadUrl: String = "",
    val releasePageUrl: String = "",
    val releaseNotes: String = "",
    val apkSizeBytes: Long = 0L,
    val updatedAt: String = ""
)

@Serializable
data class GitHubReleaseResponse(
    @SerialName("tag_name") val tagName: String = "",
    val name: String = "",
    val body: String = "",
    @SerialName("html_url") val htmlUrl: String = "",
    val assets: List<GitHubAsset> = emptyList()
)

@Serializable
data class GitHubAsset(
    val name: String = "",
    @SerialName("browser_download_url") val browserDownloadUrl: String = "",
    val size: Long = 0L
)

data class UpdateInfo(
    val latestVersion: String,
    val releaseTitle: String,
    val releaseNotes: String,
    val apkDownloadUrl: String,
    val releasePageUrl: String,
    val apkSizeBytes: Long,
    val isUpdateAvailable: Boolean
)

object VersionComparator {
    fun parseVersionParts(version: String): List<Int> {
        val cleaned = version.trim().removePrefix("v").removePrefix("V")
            .substringBefore("-")
            .substringBefore("+")
        return cleaned.split(".")
            .map { part -> part.filter { it.isDigit() }.toIntOrNull() ?: 0 }
            .ifEmpty { listOf(0) }
    }

    fun isNewer(remoteVersion: String, currentVersion: String): Boolean {
        val remote = parseVersionParts(remoteVersion)
        val current = parseVersionParts(currentVersion)
        val maxLen = maxOf(remote.size, current.size)
        for (i in 0 until maxLen) {
            val r = remote.getOrElse(i) { 0 }
            val c = current.getOrElse(i) { 0 }
            if (r > c) return true
            if (r < c) return false
        }
        return false
    }
}

class GitHubUpdater(private val context: Context) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(45, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    companion object {
        private val json = Json { ignoreUnknownKeys = true }

        fun buildHubManifestUrl(owner: String, repo: String, appId: String): String =
            "https://raw.githubusercontent.com/$owner/$repo/main/apps/$appId/latest.json"

        fun parseHubManifest(
            rawJson: String,
            currentVersionName: String,
            currentVersionCode: Int
        ): UpdateInfo? {
            val cleaned = rawJson.trimStart('\uFEFF').trim()
            val manifest = json.decodeFromString<HubAppManifest>(cleaned)
            if (manifest.apkDownloadUrl.isBlank() || manifest.versionName.isBlank()) return null

            val isNewerByName = VersionComparator.isNewer(manifest.versionName, currentVersionName)
            val isSameNameNewerCode = !isNewerByName &&
                !VersionComparator.isNewer(currentVersionName, manifest.versionName) &&
                manifest.versionCode > currentVersionCode

            return UpdateInfo(
                latestVersion = manifest.versionName.removePrefix("v"),
                releaseTitle = manifest.releaseTag.ifBlank { "v${manifest.versionName}" },
                releaseNotes = manifest.releaseNotes.ifBlank { "새로운 학습 기능 및 안정성 개선" },
                apkDownloadUrl = manifest.apkDownloadUrl,
                releasePageUrl = manifest.releasePageUrl,
                apkSizeBytes = manifest.apkSizeBytes,
                isUpdateAvailable = isNewerByName || isSameNameNewerCode
            )
        }
    }

    suspend fun checkLatestRelease(
        owner: String,
        repo: String,
        appId: String,
        currentVersionName: String,
        currentVersionCode: Int
    ): Result<UpdateInfo> = withContext(Dispatchers.IO) {
        if (owner.isBlank() || repo.isBlank()) {
            return@withContext Result.failure(
                IllegalStateException("설정에서 GitHub 다운로드 허브 주소를 입력해 주세요.")
            )
        }

        // 1순위: 공용 다운로드 허브(app-releases)의 앱별 매니페스트(apps/<appId>/latest.json) 조회
        if (appId.isNotBlank()) {
            try {
                val manifestUrl = buildHubManifestUrl(owner, repo, appId) + "?t=${System.currentTimeMillis()}"
                val req = Request.Builder()
                    .url(manifestUrl)
                    .header("User-Agent", "MinjunEnglishQuest-Android")
                    .header("Cache-Control", "no-cache")
                    .build()

                client.newCall(req).execute().use { resp ->
                    if (resp.isSuccessful) {
                        val raw = resp.body?.string().orEmpty()
                        val info = parseHubManifest(raw, currentVersionName, currentVersionCode)
                        if (info != null) {
                            return@withContext Result.success(info)
                        }
                    }
                }
            } catch (_: Exception) {
                // 폴백: 단일 저장소 GitHub Releases API 시도
            }
        }

        // 2순위 폴백: 단일 앱 저장소의 GitHub Releases API (/releases/latest) 조회
        try {
            val apiUrl = "https://api.github.com/repos/$owner/$repo/releases/latest"
            val request = Request.Builder()
                .url(apiUrl)
                .header("Accept", "application/vnd.github+json")
                .header("User-Agent", "MinjunEnglishQuest-Android")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val reason = when (response.code) {
                        404 -> "다운로드 허브($owner/$repo)에서 릴리스 정보를 찾을 수 없어요."
                        403 -> "GitHub API 요청 한도를 초과했어요. 잠시 후 다시 시도해 주세요."
                        else -> "업데이트 서버 응답 오류 (HTTP ${response.code})"
                    }
                    return@withContext Result.failure(IllegalStateException(reason))
                }

                val bodyString = response.body?.string().orEmpty()
                val release = json.decodeFromString<GitHubReleaseResponse>(bodyString)
                val apkAsset = release.assets.firstOrNull { it.name.endsWith(".apk", ignoreCase = true) }
                    ?: return@withContext Result.failure(
                        IllegalStateException("최신 릴리스에 APK 파일이 첨부되어 있지 않아요.")
                    )

                val isNewer = VersionComparator.isNewer(release.tagName, currentVersionName)
                Result.success(
                    UpdateInfo(
                        latestVersion = release.tagName.removePrefix("v"),
                        releaseTitle = release.name.ifBlank { release.tagName },
                        releaseNotes = release.body.ifBlank { "새로운 학습 기능 및 안정성 개선" },
                        apkDownloadUrl = apkAsset.browserDownloadUrl,
                        releasePageUrl = release.htmlUrl,
                        apkSizeBytes = apkAsset.size,
                        isUpdateAvailable = isNewer
                    )
                )
            }
        } catch (e: Exception) {
            Result.failure(IllegalStateException("인터넷 연결을 확인해 주세요: ${e.localizedMessage}"))
        }
    }

    suspend fun downloadApk(
        downloadUrl: String,
        onProgress: (Float) -> Unit
    ): Result<File> = withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder()
                .url(downloadUrl)
                .header("User-Agent", "MinjunEnglishQuest-Android")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@withContext Result.failure(
                        IllegalStateException("APK 다운로드 실패 (HTTP ${response.code})")
                    )
                }

                val body = response.body
                    ?: return@withContext Result.failure(IllegalStateException("빈 파일 응답입니다."))

                val totalBytes = body.contentLength().coerceAtLeast(1L)
                val updateDir = File(context.cacheDir, "updates").apply { mkdirs() }
                val apkFile = File(updateDir, "minjun-english-latest.apk")

                body.byteStream().use { input ->
                    apkFile.outputStream().use { output ->
                        val buffer = ByteArray(8 * 1024)
                        var downloaded = 0L
                        while (true) {
                            val read = input.read(buffer)
                            if (read == -1) break
                            output.write(buffer, 0, read)
                            downloaded += read
                            onProgress((downloaded.toFloat() / totalBytes.toFloat()).coerceIn(0f, 1f))
                        }
                    }
                }
                onProgress(1f)
                Result.success(apkFile)
            }
        } catch (e: Exception) {
            Result.failure(IllegalStateException("다운로드 중 오류: ${e.localizedMessage}"))
        }
    }

    fun canInstallApk(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.packageManager.canRequestPackageInstalls()
        } else {
            true
        }
    }

    fun buildInstallPermissionIntent(): Intent {
        return Intent(
            Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
            Uri.parse("package:${context.packageName}")
        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    fun launchApkInstaller(apkFile: File) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            apkFile
        )
        val installIntent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(installIntent)
    }
}
