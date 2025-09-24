package com.compose.app.news_list.data

import com.compose.app.news_list.domain.Header
import com.compose.app.news_list.domain.ListItem
import com.compose.app.news_list.domain.News
import com.compose.app.news_list.domain.NewsRepository
import kotlinx.coroutines.delay

class NewsRepositoryImpl : NewsRepository {

    private val mockNews = listOf<ListItem>(
        Header(
            title = "Новости недели",
        ),
        News(
            id = 0,
            title = "Compose получил оптимизацию",
            subtitle = "Прорыв от Google",
            content = "Команда разработчиков заявила: чтобы ваши списки никогда не лагали, нужно всего лишь..."
        ),
        Header(
            title = "Сегодня",
        ),
        News(
            id = 1,
            title = "Compose Multiplatform расширяется",
            subtitle = "Поддержка iOS и Desktop",
            content = "JetBrains анонсировала улучшения в Compose Multiplatform: теперь ещё проще писать кроссплатформенные UI для Android, iOS и Desktop..."
        ),
        News(
            id = 2,
            title = "Google I/O 2025",
            subtitle = "Новые анонсы",
            content = "Google представил новые инструменты для Android-разработчиков..."
        ),
        News(
            id = 3,
            title = "VK Запустил новую фичу",
            subtitle = "Аналитика отзывов",
            content = "Теперь бизнес-страницы могут автоматически анализировать отзывы пользователей..."
        ),
        News(
            id = 4,
            title = "Tesla открывает завод",
            subtitle = "Производство в Европе",
            content = "Илон Маск сообщил, что Tesla запускает новый завод по производству электромобилей..."
        ),
        News(
            id = 5,
            title = "Microsoft представила Windows 12",
            subtitle = "Новый интерфейс",
            content = "Компания обновила дизайн и добавила функции с интеграцией ИИ..."
        ),
        News(
            id = 6,
            title = "Samsung Galaxy Z Fold7",
            subtitle = "Флагманский складной смартфон",
            content = "Новый Galaxy получил улучшенный дисплей и увеличенное время автономной работы..."
        ),
        News(
            id = 7,
            title = "OpenAI анонсировал GPT-6",
            subtitle = "Прорыв в ИИ",
            content = "Модель стала точнее и быстрее, открывая новые сценарии использования..."
        ),
        News(
            id = 8,
            title = "SpaceX готовит запуск Starship",
            subtitle = "Миссия на Марс",
            content = "Компания планирует первую тестовую миссию к орбите Марса уже в следующем году..."
        ),
        News(
            id = 9,
            title = "Apple выпустила iPhone 17",
            subtitle = "Минимализм и мощность",
            content = "Новый смартфон получил улучшенную камеру и уникальный безрамочный дизайн..."
        ),
        News(
            id = 10,
            title = "Netflix запускает игры",
            subtitle = "Расширение сервиса",
            content = "Подписчики теперь смогут играть в эксклюзивные проекты прямо в приложении Netflix..."
        ),
        News(
            id = 11,
            title = "Яндекс добавил голосовой перевод",
            subtitle = "Новые возможности Алисы",
            content = "Алиса теперь может переводить живую речь в реальном времени на несколько языков..."
        )
    )

    override suspend fun loadNews(): List<ListItem> {
        delay(1000)
        return mockNews
    }
}
