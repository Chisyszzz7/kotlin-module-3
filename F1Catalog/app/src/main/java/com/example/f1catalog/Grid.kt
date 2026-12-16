package com.example.f1catalog

import androidx.annotation.DrawableRes

data class Team(
    val name: String,
    val chassis: String,
    val engine: String,
    @DrawableRes val image: Int
)

data class Driver(val number: Int, val name: String, val country: String)

data class Entry(
    val title: String,
    val description: String,
    @DrawableRes val image: Int,
    val driver: Driver,
    val team: Team
)

private fun pair(team: Team, first: Driver, second: Driver) =
    listOf(first, second).map { pilot ->
        Entry(pilot.name, "${team.name} · ${team.chassis}",
            team.image, pilot, team)
    }

// Состав участников по заявке FIA на Гран-при Монако 2026 года.
val grid = listOf(
    pair(Team("Ferrari", "SF-26", "Ferrari", R.drawable.ferrari),
        Driver(16, "Шарль Леклер", "Монако"),
        Driver(44, "Льюис Хэмилтон", "Великобритания")),
    pair(Team("McLaren", "MCL40", "Mercedes", R.drawable.mclaren),
        Driver(1, "Ландо Норрис", "Великобритания"),
        Driver(81, "Оскар Пиастри", "Австралия")),
    pair(Team("Mercedes", "W17", "Mercedes", R.drawable.mercedes),
        Driver(63, "Джордж Расселл", "Великобритания"),
        Driver(12, "Кими Антонелли", "Италия")),
    pair(Team("Red Bull Racing", "RB22", "Red Bull Ford", R.drawable.redbullracing),
        Driver(3, "Макс Ферстаппен", "Нидерланды"),
        Driver(6, "Изак Аджар", "Франция")),
    pair(Team("Williams", "FW48", "Mercedes", R.drawable.williams),
        Driver(55, "Карлос Сайнс", "Испания"),
        Driver(23, "Александр Албон", "Таиланд")),
    pair(Team("Racing Bulls", "VCARB 03", "Red Bull Ford", R.drawable.racingbulls),
        Driver(30, "Лиам Лоусон", "Новая Зеландия"),
        Driver(41, "Арвид Линдблад", "Великобритания")),
    pair(Team("Aston Martin", "AMR26", "Honda", R.drawable.astonmartin),
        Driver(14, "Фернандо Алонсо", "Испания"),
        Driver(18, "Лэнс Стролл", "Канада")),
    pair(Team("Haas", "VF-26", "Ferrari", R.drawable.haasf1team),
        Driver(31, "Эстебан Окон", "Франция"),
        Driver(87, "Оливер Берман", "Великобритания")),
    pair(Team("Audi", "R26", "Audi", R.drawable.audi),
        Driver(27, "Нико Хюлькенберг", "Германия"),
        Driver(5, "Габриэл Бортолето", "Бразилия")),
    pair(Team("Alpine", "A526", "Mercedes", R.drawable.alpine),
        Driver(10, "Пьер Гасли", "Франция"),
        Driver(43, "Франко Колапинто", "Аргентина")),
    pair(Team("Cadillac", "MAC-26", "Ferrari", R.drawable.cadillac),
        Driver(11, "Серхио Перес", "Мексика"),
        Driver(77, "Валттери Боттас", "Финляндия"))
).flatten()
