# rest-api-aggregator-part-1-2026-ahtor-InsafM1
# REST API Aggregator (Этап 1)

Консольное приложение на Java, которое агрегирует данные из трёх открытых REST API, приводит их к единой модели и сохраняет в файл (JSON или CSV).

## Выбранные API

1. **Open-Meteo** (Погода)
   * URL: `https://api.open-meteo.com/v1/forecast`
   * Параметры: `latitude`, `longitude`, `current`, `hourly`
   * Особенность: Ответ содержит вложенные объекты и массивы. Работает без ключа.
2. **Frankfurter** (Курсы валют)
   * URL: `https://api.frankfurter.app/latest`
   * Параметры: `base`, `symbols`
   * Особенность: Возвращает вложенный объект `rates` (валюта → курс). Работает без ключа.
3. **JSONPlaceholder** (Тестовые посты)
   * URL: `https://jsonplaceholder.typicode.com/posts`
   * Параметры: `_limit`, `userId`
   * Особенность: Возвращает массив объектов (каждый пост — отдельная запись).

## Архитектура

Приложение разделено на слои:
* **CLI (`cli`):** разбор аргументов командной строки, вызов агрегатора, вывод результатов. Не делает HTTP-запросов.
* **Агрегация (`core.aggregation`):** оркестрация опроса источников, сбор данных, обработка ошибок.
* **Источники (`core.source`):** каждый API в своём подпакете. Отвечают за сборку URL, HTTP-запрос, парсинг JSON (DTO) и маппинг в единую модель.
* **Хранилища (`core.storage`):** интерфейс `Storage` и две реализации: `JsonStorage` и `CsvStorage`.
* **HTTP (`core.http`):** интерфейс `HttpClientWrapper` и реализация на базе `java.net.http.HttpClient`.
* **Модель (`core.model`):** единая модель `AggregatedItem` для всех API.
* **Сборка (`AppFactory`):** единственное место создания объектов (`new`). Зависимости передаются через конструкторы.

## Сборка и запуск

**Требования:** Java 17+, Maven.

## Запуск опроса API (сохранение в файл)

java -jar target/REST-API-part-1-1.0-SNAPSHOT-jar-with-dependencies.jar poll --format json --mode new

--sources — список источников через запятую (если не указан, опрашиваются все).

--format — формат файла (json или csv).

--mode — режим записи (new — перезаписать, append — дописать).

## Просмотр сохранённых данных

# Вывести весь файл
java -jar target/REST-API-part-1-1.0-SNAPSHOT-jar-with-dependencies.jar show --format json

# Вывести данные только от конкретного источника
java -jar target/REST-API-part-1-1.0-SNAPSHOT-jar-with-dependencies.jar show --format json --source open-meteo
