package com.example.homework_4
import android.content.Context
import android.os.Build
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class AnimeItem(
    val id: Int,
    val title: String,
    val date: LocalDate
) {
    fun formattedDate(): String {
        val formatter = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            DateTimeFormatter.ofPattern("dd.MM.yyyy")
        } else {
            TODO("VERSION.SDK_INT < O")
        }
        return date.format(formatter)
    }
}

enum class SortType(val title: String) {
    ALPHABETICAL("По алфавиту"),
    ID("По ID"),
    DATE_NEWEST("По дате (сначала новые)")
}

class PreferencesManagers(context: Context) {
    private val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    var isOnboardingCompleted: Boolean
        get() = prefs.getBoolean("onboarding_completed", false)
        set(value) = prefs.edit().putBoolean("onboarding_completed", value).apply()

    var sortType: SortType
        get() {
            val saved = prefs.getString("sort_type", SortType.ALPHABETICAL.name)
            return SortType.entries.find { it.name == saved } ?: SortType.ALPHABETICAL
        }
        set(value) = prefs.edit().putString("sort_type", value.name).apply()
}

val sampleItems = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    listOf(
        AnimeItem(101, "Наруто", LocalDate.of(2002, 10, 3)),
        AnimeItem(102, "Атака титанов", LocalDate.of(2013, 4, 7)),
        AnimeItem(103, "Тетрадь смерти", LocalDate.of(2006, 10, 4)),
        AnimeItem(104, "Стальной алхимик: Братство", LocalDate.of(2009, 4, 5)),
        AnimeItem(105, "Ван-Пис", LocalDate.of(1999, 10, 20)),
        AnimeItem(106, "Клинок, рассекающий демонов", LocalDate.of(2019, 4, 6)),
        AnimeItem(107, "Магическая битва", LocalDate.of(2020, 10, 3)),
        AnimeItem(108, "Хантер х Хантер", LocalDate.of(2011, 10, 2)),
        AnimeItem(109, "Блич", LocalDate.of(2004, 10, 5)),
        AnimeItem(110, "Токийский гуль", LocalDate.of(2014, 7, 4)),
        AnimeItem(111, "Врата Штейна", LocalDate.of(2011, 4, 6)),
        AnimeItem(112, "Код Гиас", LocalDate.of(2006, 10, 6)),
        AnimeItem(113, "Ковбой Бибоп", LocalDate.of(1998, 4, 3)),
        AnimeItem(114, "Евангелион", LocalDate.of(1995, 10, 4)),
        AnimeItem(115, "Моб Психо 100", LocalDate.of(2016, 7, 11)),
        AnimeItem(116, "Ванпанчмен", LocalDate.of(2015, 10, 5)),
        AnimeItem(117, "Сага о Винланде", LocalDate.of(2019, 7, 8)),
        AnimeItem(118, "Человек-бензопила", LocalDate.of(2022, 10, 12)),
        AnimeItem(119, "Провожающая в последний путь Фрирен", LocalDate.of(2023, 9, 29)),
        AnimeItem(120, "Поднятие уровня в одиночку", LocalDate.of(2024, 1, 7))
    )
} else {
    TODO("VERSION.SDK_INT < O")
}