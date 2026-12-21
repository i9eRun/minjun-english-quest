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

        // BuildConfig에 주입된 GitHub 소유자/저장소 기본값 적용 (아직 비어있거나 플레이스홀더인 경우)
        val mergedOwner = loaded.settings.githubOwner.ifBlank { BuildConfig.GITHUB_OWNER }
        val mergedRepo = loaded.settings.githubRepo.ifBlank { BuildConfig.GITHUB_REPO }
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
