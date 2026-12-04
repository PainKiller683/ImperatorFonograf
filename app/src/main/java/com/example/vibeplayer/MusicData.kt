package com.example.vibeplayer

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.compose.ui.graphics.Color

// Палитра эпохи Великих реформ (1861 г.)
val ImperialNavyBg = Color(0xFF060D1F)     // Глубокий мундирный синий фон
val VelvetBlueSurface = Color(0xFF0F1E3D)  // Бархатный синий для карточек и плеера
val SapphireAccent = Color(0xFF1D4ED8)     // Сапфировый акцент
val ImperialGold = Color(0xFFD4AF37)       // Сусальное золото
val ParchmentWhite = Color(0xFFF5F0E6)     // Цвет старой бумаги для текста
val MutedSilver = Color(0xFF94A3B8)        // Приглушенный серебристый текст

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val duration: String,
    @DrawableRes val coverResId: Int? = null, // R.drawable.имя_картинки
    @RawRes val audioResId: Int? = null       // R.raw.имя_mp3
)

data class EstatePlaylist(
    val id: String,
    val title: String,
    val subtitle: String,
    val eraNote: String,
    val gradientColors: List<Color>,
    @DrawableRes val coverResId: Int? = null,
    val tracks: List<Track>
)

object ReformMusicRepository {
    val playlists = listOf(
        EstatePlaylist(
            id = "nobility",
            title = "Дворянскіе салоны",
            subtitle = "Вальсы, романсы и балы Петербурга",
            eraNote = "Музыка, звучавшая в Зимнем дворце и усадьбах в дни обсуждения Манифеста 19 февраля 1861 года.",
            gradientColors = listOf(Color(0xFF0B1F4D), Color(0xFF1E3A8A)),
            // coverResId = R.drawable.cover_dvoriane,
            tracks = listOf(
                Track(
                    id = "dvor_1",
                    title = "Вальс-фантазия",
                    artist = "М. И. Глинка • Оркестр (1856)",
                    duration = "8:48",
                    // coverResId = R.drawable.cover_glinka,
                    audioResId = R.raw.dwor_glinka_vals_fantaziya
                ),
                Track(
                    id = "dvor_2",
                    title = "Средь шумного бала",
                    artist = "П. И. Чайковский • Романс, исп. М. Магомаев (1878)",
                    duration = "2:20",
                    audioResId = R.raw.dwor_chaikovskiy_sredi_shumnogo_bala
                ),
                Track(
                    id = "dvor_3",
                    title = "Соловей",
                    artist = "А. А. Алябьев • Романс (1825)",
                    duration = "5:43",
                    audioResId = R.raw.dwor_albiev_solovei
                )
            )
        ),
        EstatePlaylist(
            id = "alexander_ii",
            title = "Александръ II: Освободитель",
            subtitle = "Торжественные марши и гимны реформ",
            eraNote = "Подборка в честь Царя-Освободителя: от отмены крепостного права до судебной и военной реформ.",
            gradientColors = listOf(Color(0xFF172554), Color(0xFF854D0E)),
            // coverResId = R.drawable.cover_tsar,
            tracks = listOf(
                Track(
                    id = "tsar_1",
                    title = "Хор «Славься» (из оперы «Жизнь за царя»)",
                    artist = "М. И. Глинка • Опера «Жизнь за царя» (1836)",
                    duration = "3:52",
                    audioResId = R.raw.tsar_glinka_big_teatr
                ),
                Track(
                    id = "tsar_2",
                    title = "Марш Преображенского полка",
                    artist = "Полковой марш • Духовой оркестр",
                    duration = "3:52",
                    audioResId = R.raw.tsar_marsh_ussr
                ),
                Track(
                    id = "tsar_3",
                    title = "Вечерний звон (1828)",
                    artist = "А. А. Алябьев • Мужской хор (1828)",
                    duration = "4:20",
                    audioResId = R.raw.tsar_zvon_hor
                )
            )
        )
    )
}


