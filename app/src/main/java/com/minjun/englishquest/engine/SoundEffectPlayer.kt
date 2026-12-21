package com.minjun.englishquest.engine

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import com.minjun.englishquest.R

enum class GameSfx {
    CLICK,
    COIN,
    CORRECT,
    COMBO,
    WRONG,
    STAGE_CLEAR,
    PERFECT,
    LEVEL_UP
}

/**
 * 게임 버튼, 정답, 콤보, 코인, 스테이지 클리어, PERFECT 팡파레를
 * 지연 없이 즉시 재생하는 SoundPool 기반 효과음 엔진.
 */
class SoundEffectPlayer(context: Context) {

    private val soundPool: SoundPool
    private val soundIds = mutableMapOf<GameSfx, Int>()
    var enabled: Boolean = true

    init {
        val attrs = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(6)
            .setAudioAttributes(attrs)
            .build()

        val appCtx = context.applicationContext
        soundIds[GameSfx.CLICK] = soundPool.load(appCtx, R.raw.sfx_click, 1)
        soundIds[GameSfx.COIN] = soundPool.load(appCtx, R.raw.sfx_coin, 1)
        soundIds[GameSfx.CORRECT] = soundPool.load(appCtx, R.raw.sfx_correct, 1)
        soundIds[GameSfx.COMBO] = soundPool.load(appCtx, R.raw.sfx_combo, 1)
        soundIds[GameSfx.WRONG] = soundPool.load(appCtx, R.raw.sfx_wrong, 1)
        soundIds[GameSfx.STAGE_CLEAR] = soundPool.load(appCtx, R.raw.sfx_stage_clear, 1)
        soundIds[GameSfx.PERFECT] = soundPool.load(appCtx, R.raw.sfx_perfect, 1)
        soundIds[GameSfx.LEVEL_UP] = soundPool.load(appCtx, R.raw.sfx_levelup, 1)
    }

    fun play(sfx: GameSfx, volume: Float = 0.9f) {
        if (!enabled) return
        val id = soundIds[sfx] ?: return
        try {
            soundPool.play(id, volume, volume, 1, 0, 1.0f)
        } catch (_: Exception) {
        }
    }

    fun release() {
        try {
            soundPool.release()
        } catch (_: Exception) {
        }
    }
}
