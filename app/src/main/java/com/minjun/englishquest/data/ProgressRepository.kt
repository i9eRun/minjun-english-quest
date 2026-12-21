package com.minjun.englishquest.data

import android.content.Context
import com.minjun.englishquest.BuildConfig
import com.minjun.englishquest.model.AppSettings
import com.minjun.englishquest.model.UserProgressState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class ProgressRepository(context: Context) {

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        encodeDefaults = true
    }

    private val storageFile = File(context.applicationContext.filesDir, "minjun_progress_v1.json")

    private val _state = MutableStateFlow(loadInitialState())
    val state: StateFlow<UserProgressState> = _state.asStateFlow()

    private fun loadInitialState(): UserProgressState {
        val loaded = try {
            if (storageFile.exists()) {
                json.decodeFromString<UserProgressState>(storageFile.readText())
            } else {
                UserProgressState()
            }
        } catch (_: Exception) {
            UserProgressState()
        }

        // 공용 다운로드 허브(i9eRun/app-releases) 자동 마이그레이션:
        // 기존 구버전(v1.x~v2.0.0)에서 단일 저장소(minjun-english-quest)로 저장돼 있던 경우 새 공용 허브로 전환
        val mergedOwner = loaded.settings.githubOwner
            .takeIf { it.isNotBlank() && it != "YOUR_GITHUB_USERNAME" }
            ?: BuildConfig.GITHUB_OWNER
        val mergedRepo = loaded.settings.githubRepo
            .takeIf { it.isNotBlank() && it != "minjun-english-quest" }
            ?: BuildConfig.GITHUB_REPO
        return loaded.copy(
            settings = loaded.settings.copy(
                githubOwner = mergedOwner,
                githubRepo = mergedRepo
            )
        )
    }

    @Synchronized
    fun update(transform: (UserProgressState) -> UserProgressState): UserProgressState {
        val next = transform(_state.value)
        _state.value = next
        save(next)
        return next
    }

    @Synchronized
    fun updateSettings(transform: (AppSettings) -> AppSettings): UserProgressState {
        return update { it.copy(settings = transform(it.settings)) }
    }

    private fun save(state: UserProgressState) {
        try {
            val tmp = File(storageFile.parentFile, "${storageFile.name}.tmp")
            tmp.writeText(json.encodeToString(state))
            if (tmp.exists()) {
                tmp.renameTo(storageFile)
            }
        } catch (_: Exception) {
            try {
                storageFile.writeText(json.encodeToString(state))
            } catch (_: Exception) {
            }
        }
    }
}
