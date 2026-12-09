package com.example.vibeplayer

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.compose.ui.graphics.Color

val ImperialNavyBg = Color(0xFF060D1F)
val VelvetBlueSurface = Color(0xFF0F1E3D)
val SapphireAccent = Color(0xFF1D4ED8)
val ImperialGold = Color(0xFFD4AF37)
val ParchmentWhite = Color(0xFFF5F0E6)
val MutedSilver = Color(0xFF94A3B8)

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val duration: String,
    val isModernBridge: Boolean = false,
    @param:DrawableRes val coverResId: Int? = null,
    @param:RawRes val audioResId: Int? = null
)

data class EstatePlaylist(
    val id: String,
    val title: String,
    val subtitle: String,
    val eraNote: String,
    val gradientColors: List<Color>,
    @param:DrawableRes val coverResId: Int? = null,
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
            tracks = listOf(
                Track(
                    id = "dvor_1",
                    title = "Вальс-фантазия",
                    artist = "М. И. Глинка • Оркестр (1856)",
                    duration = "8:48",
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
                ),
                Track(
                    id = "dvor_4",
                    title = "A Dream of You",
                    artist = "Far Caspian",
                    duration = "4:17",
                    audioResId = R.raw.dwor_far_caspian
                ),
                Track(
                    id = "dvor_5",
                    title = "Джаз для успокоения",
                    artist = "Джаз",
                    duration = "5:02",
                    audioResId = R.raw.dwor_dsaz
                ),
                Track(
                    id = "dvor_6",
                    title = "Камерный вечер",
                    artist = "London Symphony Orchestra",
                    duration = "2:43",
                    audioResId = R.raw.dwor_london_symphony_orchestra
                )
            )
        ),
        EstatePlaylist(
            id = "alexander_ii",
            title = "Александръ II: Освободитель",
            subtitle = "Торжественные марши и гимны реформ",
            eraNote = "Подборка в честь Царя-Освободителя: от отмены крепостного права до судебной и военной реформ.",
            gradientColors = listOf(Color(0xFF172554), Color(0xFF854D0E)),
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
                ),
                Track(
                    id = "tsar_4",
                    title = "Улица Роз",
                    artist = "Ария",
                    duration = "6:00",
                    audioResId = R.raw.tsar_aria
                ),
                Track(
                    id = "tsar_5",
                    title = "Flames of War",
                    artist = "Inod",
                    duration = "2:25",
                    audioResId = R.raw.tsar_inod
                ),
                Track(
                    id = "tsar_6",
                    title = "Песня о Советской Армии",
                    artist = "Ансамбль имени А. В. Александрова",
                    duration = "2:18",
                    audioResId = R.raw.tsar_ansam
                )
            )
        ),
        EstatePlaylist(
            id = "cupic_raz",
            title = "Купеческій разгуляй",
            subtitle = "Торжественные марши и гимны реформ",
            eraNote = "Подборка в честь Царя-Освободителя: от отмены крепостного права до судебной и военной реформ.",
            gradientColors = listOf(Color(0xFF172554), Color(0xFF854D0E)),
            tracks = listOf(
                Track(
                    id = "cupic_1",
                    title = "Коробейники",
                    artist = "Ст. Н. А. Некрасова • Исп. Д. Хворостовский (1861)",
                    duration = "3:39",
                    audioResId = R.raw.mer_korobeyniki
                ),
                Track(
                    id = "cupic_2",
                    title = "Очи чёрные",
                    artist = "Ст. Е. П. Гребёнки • Цыганский таборный хор (1843)",
                    duration = "4:42",
                    audioResId = R.raw.mer_tabor
                ),
                Track(
                    id = "cupic_3",
                    title = "Светит месяц",
                    artist = "Русская народная плясовая • Балалайка (XIX в.)",
                    duration = "1:52",
                    audioResId = R.raw.mer_nar
                ),
                Track(
                    id = "cupic_4",
                    title = "Птица",
                    artist = "Youruga",
                    duration = "4:33",
                    audioResId = R.raw.mer_youruga
                ),
                Track(
                    id = "cupic_5",
                    title = "Не для тебя",
                    artist = "Пелагея",
                    duration = "3:14",
                    audioResId = R.raw.mer_pelageia
                ),
                Track(
                    id = "cupic_6",
                    title = "Under a Violet Moon",
                    artist = "Blackmore's Night",
                    duration = "4:22",
                    audioResId = R.raw.mer_under_a_violet_moon
                )
            )
        ),
        EstatePlaylist(
            id = "raz_nar",
            title = "Разночинцы и Народъ",
            subtitle = "Торжественные марши и гимны реформ",
            eraNote = "Подборка в честь Царя-Освободителя: от отмены крепостного права до судебной и военной реформ.",
            gradientColors = listOf(Color(0xFF172554), Color(0xFF854D0E)),
            tracks = listOf(
                Track(
                    id = "nar_1",
                    title = "Дубинушка",
                    artist = "Народная артельная песня • ст. В. И. Богданова (1865)",
                    duration = "5:04",
                    audioResId = R.raw.nar_dubin
                ),
                Track(
                    id = "nar_2",
                    title = "Из-за острова на стрежень",
                    artist = "Народная песня • ст. Д. Н. Садовникова (1883)",
                    duration = "6:21",
                    audioResId = R.raw.nar_izzanar
                ),
                Track(
                    id = "nar_3",
                    title = "Gaudeamus Igitur",
                    artist = "Студенческий гимн • Университетский хор (1863)",
                    duration = "2:14",
                    audioResId = R.raw.nar_gimn
                ),
                Track(
                    id = "nar_4",
                    title = "Alles Meins",
                    artist = "Fyfty Vinc",
                    duration = "3:27",
                    audioResId = R.raw.nar_alles_meins
                ),
                Track(
                    id = "nar_5",
                    title = "Смысл жизни",
                    artist = "Несогласие",
                    duration = "3:46",
                    audioResId = R.raw.nar_smusl
                ),
                Track(
                    id = "nar_6",
                    title = "Спокойная ночь",
                    artist = "Кино",
                    duration = "4:19",
                    audioResId = R.raw.nar_spokoinai_nox
                )
            )
        )
    )
}


