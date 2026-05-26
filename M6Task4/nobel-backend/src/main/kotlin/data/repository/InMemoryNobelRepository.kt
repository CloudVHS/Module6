package com.success.data.repository

import com.success.domain.model.Laureate
import com.success.domain.model.NobelPrize
import com.success.domain.repository.NobelRepository

class InMemoryNobelRepository : NobelRepository {

    private val prizes = listOf(
        NobelPrize(
            awardYear = "1901",
            category = "physics",
            categoryFullName = "Physics",
            laureates = listOf(
                Laureate(
                    id = "1",
                    fullName = "Wilhelm Conrad Röntgen",
                    motivation = "in recognition of the extraordinary services he has rendered by the discovery of the remarkable rays subsequently named after him",
                    portion = "1/1"
                )
            )
        ),
        NobelPrize(
            awardYear = "1901",
            category = "chemistry",
            categoryFullName = "Chemistry",
            laureates = listOf(
                Laureate(
                    id = "2",
                    fullName = "Jacobus Henricus van 't Hoff",
                    motivation = "in recognition of the extraordinary services he has rendered by the discovery of the laws of chemical dynamics and osmotic pressure in solutions",
                    portion = "1/1"
                )
            )
        ),
        NobelPrize(
            awardYear = "1901",
            category = "medicine",
            categoryFullName = "Physiology or Medicine",
            laureates = listOf(
                Laureate(
                    id = "3",
                    fullName = "Emil von Behring",
                    motivation = "for his work on serum therapy, especially its application against diphtheria, by which he has opened a new road in the domain of medical science and thereby placed in the hands of the physician a victorious weapon against illness and deaths",
                    portion = "1/1"
                )
            )
        ),
        NobelPrize(
            awardYear = "1901",
            category = "literature",
            categoryFullName = "Literature",
            laureates = listOf(
                Laureate(
                    id = "4",
                    fullName = "Sully Prudhomme",
                    motivation = "in special recognition of his poetic composition, which gives evidence of lofty idealism, artistic perfection and a rare combination of the qualities of both heart and intellect",
                    portion = "1/1"
                )
            )
        ),
        NobelPrize(
            awardYear = "1901",
            category = "peace",
            categoryFullName = "Peace",
            laureates = listOf(
                Laureate(
                    id = "5",
                    fullName = "Henry Dunant",
                    motivation = "for his role in founding the International Committee of the Red Cross",
                    portion = "1/2"
                ),
                Laureate(
                    id = "6",
                    fullName = "Frédéric Passy",
                    motivation = "for his work as founder of the first French peace society",
                    portion = "1/2"
                )
            )
        ),
        NobelPrize(
            awardYear = "1903",
            category = "physics",
            categoryFullName = "Physics",
            laureates = listOf(
                Laureate(
                    id = "7",
                    fullName = "Henri Becquerel",
                    motivation = "in recognition of the extraordinary services he has rendered by his discovery of spontaneous radioactivity",
                    portion = "1/2"
                ),
                Laureate(
                    id = "8",
                    fullName = "Pierre Curie",
                    motivation = "in recognition of the extraordinary services they have rendered by their joint researches on the radiation phenomena discovered by Professor Henri Becquerel",
                    portion = "1/4"
                ),
                Laureate(
                    id = "9",
                    fullName = "Marie Curie",
                    motivation = "in recognition of the extraordinary services they have rendered by their joint researches on the radiation phenomena discovered by Professor Henri Becquerel",
                    portion = "1/4"
                )
            )
        ),
        NobelPrize(
            awardYear = "1915",
            category = "physics",
            categoryFullName = "Physics",
            laureates = listOf(
                Laureate(
                    id = "10",
                    fullName = "William Henry Bragg",
                    motivation = "for their services in the analysis of crystal structure by means of X-rays",
                    portion = "1/2"
                ),
                Laureate(
                    id = "11",
                    fullName = "William Lawrence Bragg",
                    motivation = "for their services in the analysis of crystal structure by means of X-rays",
                    portion = "1/2"
                )
            )
        ),
        NobelPrize(
            awardYear = "1921",
            category = "physics",
            categoryFullName = "Physics",
            laureates = listOf(
                Laureate(
                    id = "12",
                    fullName = "Albert Einstein",
                    motivation = "for his services to Theoretical Physics, and especially for his discovery of the law of the photoelectric effect",
                    portion = "1/1"
                )
            )
        ),
        NobelPrize(
            awardYear = "2010",
            category = "physics",
            categoryFullName = "Physics",
            laureates = listOf(
                Laureate(
                    id = "13",
                    fullName = "Andre Geim",
                    motivation = "for groundbreaking experiments regarding the two-dimensional material graphene",
                    portion = "1/2"
                ),
                Laureate(
                    id = "14",
                    fullName = "Konstantin Novoselov",
                    motivation = "for groundbreaking experiments regarding the two-dimensional material graphene",
                    portion = "1/2"
                )
            )
        )
    )

    override suspend fun getAllPrizes(): List<NobelPrize> = prizes

    override suspend fun getPrizeByYearAndCategory(year: String, category: String): NobelPrize? {
        return prizes.find { it.awardYear == year && it.category == category }
    }

    override suspend fun getLaureatesByYearAndCategory(year: String, category: String): List<Laureate> {
        return getPrizeByYearAndCategory(year, category)?.laureates ?: emptyList()
    }

}