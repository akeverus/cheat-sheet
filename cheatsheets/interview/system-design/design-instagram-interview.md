---
title: "System Design: Дизайн Instagram"
description: "Полный дизайн Instagram: media pipeline, feed (push/pull), stories (TTL), DMs, explore (ML), search, sharding, capacity planning."
tags:
  - interview
  - system-design
  - design-instagram
type: "interview"
difficulty: "advanced"
aliases:
  - "Design Instagram interview"
  - "Instagram system design"
  - "Дизайн Instagram собеседование"
  - "Photo sharing system"
updated: "2026-05-22"
---

# System Design: Дизайн `Instagram`

Учебный дизайн сервиса обмена фото и видео. Для расчётов примем 2 млрд зарегистрированных пользователей, 500 млн активных в сутки и 100 млн загрузок в сутки. Числа описывают заданный сценарий.

## Полезные ссылки

- [Instagram Engineering Blog](https://instagram-engineering.com/)
- [Scaling Instagram Infrastructure (F8)](https://www.youtube.com/watch?v=hnpzNAPiC0E)
- [Designing Instagram — System Design Primer](https://github.com/donnemartin/system-design-primer/blob/master/solutions/system_design/instagram/README.md)
- [PgBouncer RR в Instagram](https://instagram-engineering.com/open-sourcing-pgbouncer-rr-replication-and-routing-modifications-150549a8b7c2)
- [Instagram Stories — backend story (High Scalability)](http://highscalability.com/blog/2017/12/11/how-instagram-stories-uses-machine-learning-to-build-better.html)
- [CloudFront image optimization at edge](https://aws.amazon.com/cloudfront/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Requirements и capacity**
- [Q1. (!) Functional и non-functional requirements?](#q1--functional-и-non-functional-requirements)
- [Q2. (!) Оценка нагрузки: QPS, объём хранилища, bandwidth?](#q2--оценка-нагрузки-qps-объём-хранилища-bandwidth)
- [Q3. API design: основные endpoints?](#q3-api-design-основные-endpoints)

**Media upload pipeline**
- [Q4. (!) Upload flow: presigned URL и почему НЕ через app server?](#q4--upload-flow-presigned-url-и-почему-не-через-app-server)
- [Q5. Асинхронная обработка медиа: thumbnails, transcoding, модерация?](#q5-асинхронная-обработка-медиа-thumbnails-transcoding-модерация)
- [Q6. Resumable upload для больших видео?](#q6-resumable-upload-для-больших-видео)

**Storage и sharding**
- [Q7. (!) Storage architecture: метаданные vs media files?](#q7--storage-architecture-метаданные-vs-media-files)
- [Q8. (!) Sharding strategy для photos и feed?](#q8--sharding-strategy-для-photos-и-feed)
- [Q9. Схема таблиц: User, Photo, Follow, Like, Comment?](#q9-схема-таблиц-user-photo-follow-like-comment)

**Feed и Stories**
- [Q10. (!) High-level архитектура?](#q10--high-level-архитектура)
- [Q11. (!) Генерация ленты: fan-out on write или гибрид?](#q11--генерация-ленты-fan-out-on-write-или-гибрид)
- [Q12. Stories: 24h TTL и read-heavy паттерн?](#q12-stories-24h-ttl-и-read-heavy-паттерн)
- [Q13. Likes counter: hot photos и write-behind?](#q13-likes-counter-hot-photos-и-write-behind)

**DMs и Notifications**
- [Q14. (!) Direct Messages: WebSocket и Cassandra?](#q14--direct-messages-websocket-и-cassandra)
- [Q15. Push notifications: APNs/FCM и Kafka pipeline?](#q15-push-notifications-apnsfcm-и-kafka-pipeline)

**Search и Explore (ML)**
- [Q16. (!) Поиск: hashtag, username, автодополнение?](#q16--поиск-hashtag-username-автодополнение)
- [Q17. (!) Explore page: ML pipeline и offline batch?](#q17--explore-page-ml-pipeline-и-offline-batch)
- [Q18. Модерация контента: ML + human-in-loop?](#q18-модерация-контента-ml--human-in-loop)

**CDN и optimization**
- [Q19. (!) Стратегия CDN: CloudFront, edge resize, HTTP/3?](#q19--стратегия-cdn-cloudfront-edge-resize-http3)
- [Q20. Viral photo: hot key и prefetch?](#q20-viral-photo-hot-key-и-prefetch)
- [Q21. Cache invalidation при delete photo?](#q21-cache-invalidation-при-delete-photo)

**Edge cases и trade-offs**
- [Q22. (!) Multi-region deployment и consistency?](#q22--multi-region-deployment-и-consistency)
- [Q23. Rate limiting: загрузки и API?](#q23-rate-limiting-загрузки-и-api)
- [Q24. Failed uploads и idempotency?](#q24-failed-uploads-и-idempotency)
- [Q25. AP vs CP: какой trade-off выбирает Instagram?](#q25-ap-vs-cp-какой-trade-off-выбирает-instagram)
- [Q26. Capacity planning: число серверов и рост?](#q26-capacity-planning-число-серверов-и-рост)
- [Q27. Главные lessons и pitfalls дизайна?](#q27-главные-lessons-и-pitfalls-дизайна)

---

## Q1. (!) Functional и non-functional requirements?

```text
Сервис поддерживает публикацию фото, асимметричные подписки, ленту, stories и личные сообщения. Целевой p99 ленты 200 мс, годовая доступность 99,95%. Отчёты и реклама вне задачи. Какие требования описывают функции, а какие задают качество сервиса?
```

**Функциональные**:

- Загрузка фото/видео (одиночное или carousel до 10 медиа).
- Просмотр ленты (home timeline отсортирован по релевантности/времени).
- Follow/unfollow пользователей → асимметричный social graph (followers != following).
- Лайки, комментарии, сохранение поста.
- Stories — эфемерный контент с TTL 24 часа.
- Direct Messages (1:1 и групповые чаты).
- Поиск: hashtag, username, локация.
- Explore page — персонализированные рекомендации.
- Уведомления: лайк, комментарий, новый follower, DM.

**Нефункциональные**:

| Параметр | Значение |
|----------|----------|
| Всего пользователей | 2B |
| DAU | 500M |
| Загрузки | 100M фото/день |
| Чтения (просмотры ленты) | 25 млрд просмотров отдельных фото в сутки. Запросы ленты считаются отдельно (Q2) |
| Доступность | 99.95% (≈ 4,38 часа простоя за 365 дней) |
| Задержка чтения (лента) | p99 < 200ms |
| Задержка загрузки | p99 < 2s (до presigned URL) |
| Консистентность | задержка обновления ленты допустима. Автор лайка видит результат своего действия |
| Долговечность | 11 девяток для медиа (S3) |

**Вне области охвата** (типичный объём для интервью): реалтайм-аналитика, реклама, специфика IGTV/Reels, Shop.

---

## Q2. (!) Оценка нагрузки: QPS, объём хранилища, bandwidth?

```text
За сутки 100 млн загрузок (80% фото по 350 KB, 20% видео по 1 MB с производными). 500 млн DAU просматривают по 50 фото, по 20 фото за запрос ленты. CDN отдаёт 50 KB на просмотр. Год 365 суток, пик ×3, единицы десятичные. Оцените потоки, прирост медиа и трафик.
```

В модели один запрос ленты возвращает в среднем 20 просмотренных фото. Суточные средние делим на 86 400 секунд. Множитель пика ×3 применяется к среднему.

| Поток | Среднее | Пик ×3 |
|--------|---------|--------|
| 100 млн загрузок/сутки | 1 157 загрузок/с | 3 472 загрузки/с |
| 500 млн × 50 просмотров фото/сутки | 289 352 фото/с | 868 056 фото/с |
| 25 млрд просмотров / 20 фото на запрос | 14 468 запросов ленты/с | 43 403 запроса/с |

Размеры десятичные. 80 млн фото × 350 KB дают 28 TB/сутки, а 20 млн видео × 1 MB дают 20 TB/сутки. Итого **48 TB/сутки и 17,52 PB за 365 дней** без удаления. В 350 KB входят оригинал (200 KB) и производные (150 KB). 1 MB для видео в этой модели включает оригинал и результаты обработки.

Метаданные по 1 KB на загрузку дают 100 GB/сутки и 36,5 TB/год до индексов и реплик. При отдельной полной копии медиа в другом регионе получаем 35,04 PB полезных данных за год. Внутреннюю избыточность S3 отдельно не умножаем.

25 млрд × 50 KB дают **1,25 PB/сутки** исходящего трафика CDN. Это 115,74 Gbit/s в среднем и 347,22 Gbit/s в пик. Доля попаданий в CDN нужна отдельно для оценки трафика origin. Видео зрителей и служебные запросы в этой оценке не учтены. Число инстансов из пропускной способности считаем в Q26.

---

## Q3. API design: основные endpoints?

```text
Клиент отправляет крупный файл, затем передаёт подпись к фото и проверяет статус обработки. У ленты порядок по (created_at, photo_id), сверху появляются новые записи. DM нужны входящие события в реальном времени. Какие интерфейсы подойдут?
```

API REST-style и группируется по доменам: загрузка (двухэтапная – сначала presigned URL, потом finalize), лента, stories, социальные действия, DM (с WebSocket для realtime), поиск и explore. Два сквозных решения: пагинация всегда по курсору с полным ключом порядка, аутентификация – OAuth 2.0 bearer-token.

```http
# Upload (2-этапный: получить presigned URL, потом upload в S3)
POST /api/v1/photos/upload-url
  Body: { contentType: "image/jpeg", sizeBytes: 204800 }
  Response: { uploadUrl: "https://s3...?X-Amz-Signature=...", photoId: "uuid" }

POST /api/v1/photos/{photoId}/finalize
  Body: { caption, location, tags: ["@user1", "#hashtag"] }
  Response: 202 { photoId, status: "PROCESSING" }

GET /api/v1/photos/{photoId}
  Response: { photoId, status, urls /* только при READY и наличии доступа */ }

# Feed
GET /api/v1/feed?cursor=<token>&limit=20
  Response: { items: [...], nextCursor: "..." }

# Stories
POST /api/v1/stories  (multipart, обычно <5MB)
GET  /api/v1/stories/feed                       # stories друзей
POST /api/v1/stories/{storyId}/view             # mark watched

# Social
POST /api/v1/users/{userId}/follow
DELETE /api/v1/users/{userId}/follow
POST /api/v1/photos/{photoId}/like
POST /api/v1/photos/{photoId}/comments

# DM
POST /api/v1/conversations/{convId}/messages
GET  /api/v1/conversations/{convId}/messages?cursor=...
WS   /ws/dm                                     # WebSocket для realtime

# Search и Explore
GET  /api/v1/search?q=<term>&type=user|hashtag|place
GET  /api/v1/explore                            # персонализированная лента
```

**Пагинация**: курсор по полному ключу порядка, например `(created_at, photo_id)` для хронологии. При изменяемом ранге может потребоваться закреплённая версия выдачи. Курсор сам по себе не фиксирует снимок.

**Аутентификация**: OAuth 2.0 bearer token, refresh token в HttpOnly cookie. Rate limit на токен и IP.

---

## Q4. (!) Upload flow: presigned URL и почему НЕ через app server?

```text
Клиенту нужно загрузить 200 MB. Сервер приложения должен ограничить разрешение одним ключом на 10 минут и связать объект с аккаунтом. Публикация появится после проверки и обработки. Какие запросы проходят через API и какие несут байты?
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant A as API
    participant S as Хранилище
    C->>A: запрос на загрузку 200 MB
    Note over C,S: объект записан, публикация ещё недоступна
    Note over A,S: впереди фиксация и проверка
```

Клиент грузит медиа **напрямую в S3** по короткоживущему presigned URL, а app server лишь подписывает запрос и сохраняет метаданные. Байты файла через бэкенд не проходят — это снимает с него весь media-трафик.

**Почему не гнать файл через app server** (клиент → app server → S3):

- App server становится узким местом по media-трафику (терабайты в час).
- При проксировании сервер приложения принимает и пересылает каждый байт файла.
- App server тратит CPU просто на перекачку байт.

**Как работает presigned URL** — клиент напрямую в S3:

```mermaid
sequenceDiagram
    autonumber
    participant C as Client
    participant API as Upload Service
    participant S3 as S3 Bucket
    participant Q as Kafka
    participant W as Media Worker
    participant CDN as CloudFront

    C->>API: POST /upload-url (contentType, size)
    API->>API: validate user, rate-limit, allocate photoId
    API->>API: sign PUT for allocated key, TTL 10 min
    API-->>C: { uploadUrl, photoId }

    C->>S3: PUT uploadUrl + binary body
    S3-->>C: 200 OK

    C->>API: POST /photos/{photoId}/finalize (caption, tags)
    API->>S3: check staging object and resolve version
    API->>API: commit metadata PROCESSING + outbox
    API-->>C: 202 Accepted (photoId)
    API->>Q: relay delivers event from outbox

    W->>Q: consume PhotoUploaded
    W->>S3: GET original
    W->>W: generate thumbnails (150, 320, 1080)
    W->>W: HEIC → JPEG, EXIF strip, content moderation
    W->>S3: PUT thumbnails (photoId_150.jpg, ...)
    W->>API: status=READY
    W->>CDN: warm cache (optional prefetch)
```

Пример генерации presigned URL (Java, AWS SDK v2):

```java
@Service
@RequiredArgsConstructor
public class PresignedUrlService {
    private final S3Presigner presigner;

    public PresignedUploadResponse generate(String userId, String contentType, long size) {
        String photoId = UUID.randomUUID().toString();
        String key = "uploads/%s/%s.bin".formatted(userId, photoId);

        PutObjectRequest objectRequest = PutObjectRequest.builder()
            .bucket("instagram-uploads")
            .key(key)
            .contentType(contentType)
            .contentLength(size)
            .build();

        PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
            .signatureDuration(Duration.ofMinutes(10))
            .putObjectRequest(objectRequest)
            .build();

        var signed = presigner.presignPutObject(presignRequest);
        return new PresignedUploadResponse(
            signed.url().toString(), photoId, signed.signedHeaders());
    }
}
```

**Преимущества**:

- App server обрабатывает только небольшие JSON-метаданные. Выигрыш измеряют на своей нагрузке.
- S3 масштабирует загрузку параллельно без вмешательства.
- Multipart upload для больших файлов требует отдельного протокола (Q6).

В учебной конфигурации staging-бакет закрыт и использует S3 Versioning. `finalize` проверяет принадлежность upload-сессии и связывает метаданные с конкретной версией объекта. Ожидаемые размер и контрольную сумму проверяют по контракту сессии. Воркер читает закреплённую версию. Заголовки, участвующие в подписи, должны соответствовать запросу клиента. Пример возвращает сведения о подписанных заголовках для клиента, который может сформировать требуемый PUT. Для браузера отдельно проверяют ограничения Fetch, CORS и подпись с учётом заголовков, которые браузер выставляет сам. Успех PUT подтверждает запись объекта. `202` подтверждает принятие метаданных в обработку. Доступность для зрителя начинается после `READY` и проверки прав. [Presigned URL в Amazon S3](https://docs.aws.amazon.com/AmazonS3/latest/userguide/using-presigned-url.html)

---

## Q5. Асинхронная обработка медиа: thumbnails, transcoding, модерация?

```text
Объект принят в staging. Видео требует нескольких вариантов, обязательная модерация ещё не завершена. API не ждёт транскодинга. Воркер может упасть после записи производных, Kafka повторяет событие. Для того же исходника v3 назначили новое поколение обработки g2. Оно ещё в PROCESSING, когда старый воркер g1 заканчивает все свои шаги. Как вести состояние публикации и обработку?
```

API фиксирует метаданные и запись outbox о принятом объекте одной транзакцией. Kafka доставляет событие воркеру. Он готовит производные и проверяет правила модерации. До завершения обязательных этапов файлы недоступны зрителям.

**Конвейер обработки фото**:

| Этап | Инструмент | Назначение |
|------|------|------------|
| Декодирование | libjpeg/libheif | Поддержка HEIC из iOS |
| Ресайз | ImageMagick / libvips | 4 размера: 150, 320, 720, 1080 |
| Формат | Кодирование в JPEG/WebP/AVIF | Формат по поддержке клиента. Размер и качество измеряют на своей выборке |
| EXIF | exiftool | Вырезать GPS, серийный номер камеры |
| ML | TensorFlow Serving | NSFW, насилие, спам, классификация контента |
| OCR | Tesseract | Текст на картинках для модерации/поиска |
| Эмбеддинги | CLIP | Вектор для explore page и поиска похожих изображений |
| Детекция лиц | RetinaFace | Подсказки для tag friends |

**Видео** (более тяжёлый pipeline):

```bash
# Пример для исходного видео 16:9 с аудио
ffmpeg -i input.mp4 \
  -map 0:v:0 -map 0:a:0 -map 0:v:0 -map 0:a:0 \
  -c:v libx264 -c:a aac -b:a 96k \
  -s:v:0 640x360 -b:v:0 800k -s:v:1 1280x720 -b:v:1 3000k \
  -force_key_frames 'expr:gte(t,n_forced*4)' \
  -f hls -hls_time 4 -hls_playlist_type vod \
  -var_stream_map 'v:0,a:0 v:1,a:1' \
  -master_pl_name master.m3u8 -hls_segment_filename 'seg_%v_%03d.ts' output_%v.m3u8
```

**Пропускная способность**:

- 80 млн фото/сутки при 5 фото/с на воркер требуют 186 воркеров под средний поток и 556 под пик ×3 без запаса (Q2).
- Видео обрабатывает отдельный пул. Мощность зависит от длительности, кодека и профилей выхода.

Задание несёт ID медиа, версию исходника и поколение обработки. Поколение меняется при переназначении, в том числе при смене версии конвейера для прежнего исходника. Детерминированные ключи производных включают все три поля и имя профиля, например `media/42/v3/g2/720p`. Запись производных g1 затрагивает только пространство ключей g1. Процесс выдачи читает опубликованный набор из метаданных.

После проверки всех обязательных шагов для своего задания воркер выполняет условный переход в PostgreSQL. В примере `media_id` является PK в `media_processing`. Параметры берутся из задания, а событие сохраняется в outbox только для строки, которую обновил этот оператор.

```sql
WITH promoted AS (
    UPDATE media_processing
    SET status = 'READY'
    WHERE media_id = :media_id
      AND source_version = :source_version
      AND generation = :generation
      AND status = 'PROCESSING'
    RETURNING media_id, source_version, generation
)
INSERT INTO media_outbox (media_id, source_version, generation, event_type)
SELECT media_id, source_version, generation, 'MEDIA_READY'
FROM promoted;
```

Если g1 завершился после назначения g2 для v3, условие по поколению оставляет g2 в PROCESSING и outbox пустым. Позже успешный g2 фиксирует READY и событие одной транзакцией. Если отправка требует повторного чтения события, relay использует устойчивый ID для дедупликации. Сбой до коммита допускает повтор обработки, а повтор после коммита видит READY и не создаёт ещё одно событие. [FFmpeg HLS](https://ffmpeg.org/ffmpeg-formats.html#hls-2)

---

## Q6. Resumable upload для больших видео?

```text
Клиент загружает видео через S3 Multipart Upload в general purpose bucket четырьмя частями по 8 MiB. При открытии сессии сервер закрепил номера 1–4 за четырьмя последовательными диапазонами файла. Карта остаётся неизменной до завершения этой сессии. Upload ID и ETag частей 1 и 2 сохранены. Запрос части 3 оборвался без ответа, её ETag неизвестен. Часть 4 ещё не отправлялась. Как безопасно повторить запрос и завершить сборку?
```

Большой файл бьётся на части, и каждая загружается отдельным запросом — при обрыве сети докачиваются только недостающие части, а не весь файл заново. Стандартные механизмы: **S3 Multipart Upload** или **протокол TUS**.

```java
// Первая попытка S3 Multipart Upload через AWS SDK for Java 2.x
CreateMultipartUploadResponse init = s3.createMultipartUpload(b -> b
    .bucket("uploads").key(key));
String uploadId = init.uploadId();
// При поддержке возобновления сохранить uploadId до отправки частей.

// Каждая часть от 5 MiB (кроме последней)
for (int partNum = 1; partNum <= totalParts; partNum++) {
    UploadPartRequest req = UploadPartRequest.builder()
        .bucket("uploads").key(key)
        .uploadId(uploadId).partNumber(partNum).build();
    byte[] chunk = readPart(partNum);
    UploadPartResponse resp = s3.uploadPart(req, RequestBody.fromBytes(chunk));
    // В возобновляемой загрузке сохранить номер и ETag до отметки об успехе.
    completedParts.add(CompletedPart.builder()
        .partNumber(partNum).eTag(resp.eTag()).build());
}

s3.completeMultipartUpload(b -> b
    .bucket("uploads").key(key).uploadId(uploadId)
    .multipartUpload(m -> m.parts(completedParts)));
```

**Что даёт**:

- Клиент сохраняет upload ID и пары номер/ETag из ответов UploadPart. Пусть часть 3 успела записаться с e3a, но ответ потерялся. Повтор тех же байтов с тем же номером заменяет часть и возвращает e3b. В Complete передают e3b и остальные пары из собственного журнала в порядке номеров. ListParts используют для сверки с журналом. Координатор загрузки исключает конкурирующие записи части 3 и перед сборкой убеждается, что прежний запрос уже не сможет её изменить. Если это невозможно подтвердить, безопасный запасной путь использует новый upload ID, а старую сессию закрывает отдельно.
- Complete собирает только перечисленные части по возрастанию номера. В general purpose bucket без дополнительных checksums в запросе завершения номера могут иметь пропуски. При использовании дополнительных checksums S3 требует последовательные номера, начиная с 1. Даже там, где S3 принимает пропуски, карта нашей сессии закрепляет третий диапазон за номером 3, а четвёртый за номером 4. Листинг показывает первую отправку по фиксированной карте. При возобновлении журнал исходящих запросов и ответов ведётся долговечно. [CompleteMultipartUpload](https://docs.aws.amazon.com/AmazonS3/latest/API/API_CompleteMultipartUpload.html)
- Части с разными номерами загружаются параллельно. Например, повтор части 3 и загрузку части 4 можно выполнять одновременно после устранения гонки по номеру 3. Для мобильного клиента API может подписать отдельные запросы частей.
- Например, правило lifecycle очищает незавершённые части после 7 дней с момента начала загрузки.

Для небольших фото обычно проще одиночный PUT. AbortIncompleteMultipartUpload очищает незавершённые части. За завершённый объект отвечает отдельная политика (Q24). [Amazon S3 Multipart Upload](https://docs.aws.amazon.com/AmazonS3/latest/userguide/mpuoverview.html)

---

## Q7. (!) Storage architecture: метаданные vs media files?

```text
Оригиналы и варианты изображения весят мегабайты. По владельцу нужны транзакционные обновления метаданных. Лента читает последние 20 ID, чат читает страницы сообщений в разговоре. Какие свойства хранилищ нужны этим потокам?
```

Единого хранилища нет: под каждый тип данных выбирается своё, исходя из паттерна доступа. Бинарное медиа лежит в object storage (S3), структурированные метаданные — в реляционной БД, лента и счётчики — в Redis. Так каждое хранилище решает ровно одну задачу и масштабируется независимо.

| Данные | Хранилище | Почему |
|--------|---------|--------|
| Метаданные фото (id, user, caption, tags, location, timestamp) | PostgreSQL (sharded) | ACID, индексы, joins |
| Оригинал + транскодированные медиа (binary) | S3 + CloudFront | долговечное объектное хранилище и доставка через CDN |
| Лента (предрассчитанный timeline) | Redis (sorted set ZADD) | O(log N + M) для выдачи M элементов, задержка в мс |
| Stories | Метаданные и объект + активный индекс в Redis | expires_at и быстрый просмотр |
| Direct Messages | Cassandra | много записей, partition по (conversation_id, bucket) |
| Social graph (follows) | Sharded Postgres ИЛИ Cassandra | много чтений, простой поиск по ключу |
| Поисковый индекс | Elasticsearch | full-text, edge n-grams для автодополнения |
| Эмбеддинги (ML) | Faiss / Milvus / PG pgvector | ANN-поиск для explore |
| Счётчик лайков | Долговечные реакции + агрегат в Redis/PostgreSQL | избегает конкуренции за горячую строку |
| Горячий кэш (популярные фото) | Redis + репликация на edge | ответ < 1 мс |

**Принцип**: разделять хранилища по **паттерну доступа**, а не по domain entity.

---

## Q8. (!) Sharding strategy для photos и feed?

```text
Основной запрос к каталогу перечисляет публикации автора. В ленте читатель получает последние 20 входящих ссылок. У одного автора 100 млн подписчиков. Как выбрать ключи шардирования и не перегрузить запись одной публикации?
```

Ключ шардирования выбирается под главный запрос: фото шардируются по `user_id` (профиль = один shard), а лента — по `follower_id` (чтение ленты = один Redis-node). Разные сущности шардируются по разным ключам, потому что у них разные паттерны доступа.

**Фото** — шардирование по `user_id`:

```sql
-- shard_id = hash(user_id) % NUM_SHARDS
-- N = 1024 shards (64 physical hosts × 16 logical на хост = легко rebalance)

-- Routing layer:
SELECT * FROM photos WHERE user_id = ? AND photo_id = ?
-- → идёт в shard_N
```

Почему по `user_id`:

- Запросы «фото пользователя X» (профиль) → один shard.
- Для поиска по одному photo_id нужен маршрут к шарду владельца, например отображение photo_id → user_id.

**Лента** — шардирование по `follower_id`:

```
Если хранить feed для каждого user в Redis ZSET timeline:{follower_id}
→ shard by hash(follower_id) → один Redis node на user
→ GET feed = ZREVRANGE на одном ноде
```

Подробнее про сравнение стратегий см. [Database sharding](../databases/database-sharding-interview.md).

**Проблема горячего шарда** (hot shard): один пост знаменитости порождает миллионы записей в ленты подписчиков, разбросанные по всем shards.

- Знаменитость (например, учебный автор с 100 млн подписчиков) → не делаем fan-out по всем shards.
- Решение: для аккаунтов выше celebrity-порога (~100k подписчиков, см. Q11) — pull-модель (на чтении ленты обращаемся к их inbox), для остальных — push (fan-out на запись).

При фиксированных 1024 логических бакетах карта bucket → узел позволяет перенести только переназначенные бакеты. Их долю задаёт ребалансировка. Redis Cluster использует карту из 16 384 hash slots. [Спецификация Redis Cluster](https://redis.io/docs/latest/operate/oss_and_stack/reference/cluster-spec/)

---

## Q9. Схема таблиц: User, Photo, Follow, Like, Comment?

```text
A подписан на B. B может подписаться на A независимо. В существующей таблице Follow каждая строка хранит состояние одной подписки одного пользователя на другого. Нужны запросы «на кого подписан A», «кто подписан на B» и «последние публикации A». Одному фото соответствует несколько хештегов. Какие ключи и индексы обслужат эти запросы?
```

Ядро — пять сущностей в PostgreSQL. Главные приёмы: социальный граф асимметричен (две строки нужны для взаимной подписки, поэтому ключ `(follower_id, followee_id)` плюс обратный индекс по `followee_id`), а связи many-to-many (хештеги) выносятся в junction-таблицу. Под каждый частый запрос заводится составной индекс.

PostgreSQL (упрощённо), полные определения ниже:

```sql
CREATE TABLE users (
    user_id      BIGINT PRIMARY KEY,
    username     VARCHAR(50) UNIQUE NOT NULL,
    email_hash   BYTEA,
    created_at   TIMESTAMPTZ DEFAULT now(),
    profile_pic  TEXT,
    bio          TEXT,
    is_private   BOOLEAN DEFAULT false,
    is_verified  BOOLEAN DEFAULT false
);

CREATE TABLE photos (
    photo_id     UUID PRIMARY KEY,
    user_id      BIGINT NOT NULL,
    s3_key       TEXT NOT NULL,
    caption      TEXT,
    location_id  BIGINT,
    created_at   TIMESTAMPTZ DEFAULT now(),
    status       VARCHAR(16) DEFAULT 'PROCESSING',  -- PROCESSING, READY, FAILED, DELETED
    width        INT,
    height       INT,
    media_type   VARCHAR(8)                          -- PHOTO, VIDEO, CAROUSEL
);
CREATE INDEX idx_photos_user_ts ON photos(user_id, created_at DESC, photo_id DESC);

-- Hashtag — many-to-many через junction
CREATE TABLE photo_hashtags (
    photo_id  UUID,
    hashtag   VARCHAR(140),
    PRIMARY KEY (photo_id, hashtag)
);
CREATE INDEX idx_hashtag_photo ON photo_hashtags(hashtag, photo_id);

-- Follow: асимметрично (A может следить за B, но не наоборот)
CREATE TABLE follows (
    follower_id  BIGINT,
    followee_id  BIGINT,
    created_at   TIMESTAMPTZ DEFAULT now(),
    PRIMARY KEY (follower_id, followee_id)
);
CREATE INDEX idx_follows_followee ON follows(followee_id, follower_id);

-- Like — write-heavy → отдельный shard ключ
CREATE TABLE likes (
    photo_id    UUID,
    user_id     BIGINT,
    created_at  TIMESTAMPTZ DEFAULT now(),
    PRIMARY KEY (photo_id, user_id)
);

-- Comments
CREATE TABLE comments (
    comment_id  BIGINT PRIMARY KEY,
    photo_id    UUID NOT NULL,
    user_id     BIGINT NOT NULL,
    parent_id   BIGINT,                    -- nested
    text        TEXT,
    created_at  TIMESTAMPTZ DEFAULT now()
);
CREATE INDEX idx_comments_photo_ts ON comments(photo_id, created_at);
```

Историю личных сообщений хранит таблица `conversation_messages` из Q14. Ключ партиции `(conv_id, bucket)` ограничивает запрос разговором и временным бакетом, ключ кластеризации `seq` задаёт порядок и диапазон внутри него. `msg_id` типа TIMEUUID служит устойчивым идентификатором сообщения.

При взаимной подписке A и B получаем (A, B) и (B, A). Обратный индекс обслуживает поиск подписчиков. При отписке A удаляется только (A, B). Для другой схемы с одной строкой на неупорядоченную пару потребовались бы два независимых признака направления и отдельные индексируемые пути для обеих выдач. Ограничение UNIQUE на отдельных шардах не обеспечивает глобальную уникальность имени. При шардировании пользователей по user_id можно хранить отдельный согласованный реестр имён.

---

## Q10. (!) High-level архитектура?

```text
Мобильный клиент читает 20 карточек. p99 чтения ленты ограничен 200 мс. После загрузки объекта finalize должен подтвердить принятие за 300 мс по p99. Транскодинг и массовый fan-out в этом сценарии занимают секунды. Клиент может отдельно дождаться готовности, появление в ленте допускается позже. Что входит в каждый синхронный путь?
```

```mermaid
flowchart LR
    U[Клиент] --> F[Выдача ленты: p99 200 мс]
    U --> P[Finalize: p99 подтверждения 300 мс]
    P -.- T[Транскодинг занимает секунды]
    P -.- N[Публикация может затронуть миллионы подписчиков]
```

Система делится на пять слоёв: edge (DNS + CDN), API gateway (auth, rate-limit), stateless-микросервисы по доменам, асинхронная шина Kafka с воркерами (media, ML, fan-out) и гетерогенное хранилище. Главный приём — синхронный путь делает минимум (валидация + запись метаданных), а всё тяжёлое уходит в Kafka и обрабатывается воркерами в фоне.

```mermaid
flowchart TB
    subgraph Client
        IOS[iOS App]
        AND[Android App]
        WEB[Web]
    end

    LB[Global Load Balancer<br/>+ Anycast DNS]
    CDN[CloudFront CDN<br/>edge image resize]
    GW[API Gateway<br/>auth, rate-limit, routing]

    subgraph Services
        UPL[Upload Service]
        FEED[Feed Service]
        STORY[Story Service]
        SOC[Social Graph Service]
        SEARCH[Search Service]
        EXPL[Explore Service]
        NOTIF[Notification Service]
        DM[DM Service<br/>WebSocket]
    end

    subgraph Async
        KAFKA[(Kafka)]
        MEDIAW[Media Workers<br/>thumbnails, transcoding]
        MLW[ML Workers<br/>moderation, embeddings]
        FANOUT[Fan-out Workers<br/>feed pre-compute]
    end

    subgraph Storage
        PG[(Sharded Postgres<br/>1024 shards<br/>metadata, social graph)]
        S3[(S3 Object Storage<br/>media)]
        REDIS[(Redis Cluster<br/>feed, stories, counters)]
        CASS[(Cassandra<br/>DMs)]
        ES[(Elasticsearch<br/>search index)]
        VEC[(Faiss/pgvector<br/>embeddings)]
    end

    IOS & AND & WEB --> LB
    LB --> CDN
    LB --> GW
    GW --> UPL & FEED & STORY & SOC & SEARCH & EXPL & NOTIF & DM

    UPL -->|presigned URL| S3
    UPL -->|metadata + outbox| PG
    PG -.->|outbox relay| KAFKA
    KAFKA --> MEDIAW --> S3
    KAFKA --> MLW --> VEC
    KAFKA --> FANOUT --> REDIS

    FEED --> REDIS
    FEED --> PG
    STORY --> REDIS
    SOC --> PG
    SEARCH --> ES
    EXPL --> VEC
    EXPL --> REDIS
    DM --> CASS
    KAFKA --> NOTIF

    S3 --> CDN
```

В бюджете finalize помещаются проверка staging-версии и фиксация метаданных с outbox. Ответ `202 PROCESSING` подтверждает принятие. Транскодинг и обязательные проверки переводят публикацию в `READY`. Затем событие публикации обновляет проекцию ленты. При ожидании этих этапов отдельный пул может защитить задержку чтения, но finalize всё равно выйдет за свой бюджет.

**Слои**:

1. **Edge** — Anycast DNS, GeoDNS направляет в ближайший регион. CloudFront раздаёт медиа.
2. **API gateway** — аутентификация (OAuth2), rate-limit, A/B-маршрутизация.
3. **Микросервисы** — stateless, разделены по доменам.
4. **Kafka** — основная асинхронная шина (PhotoUploaded, UserFollowed, MessageSent).
5. **Хранилище** — гетерогенное: каждое под свой паттерн доступа.

---

## Q11. (!) Генерация ленты: fan-out on write или гибрид?

```text
Обычный автор имеет 200 подписчиков, популярный 2 млн. Лента нужна за 200 мс. Публикации кандидатов упорядочены по паре (время, ID), а один ID может прийти двумя путями. Среди первых кандидатов бывают скрытые посты. Как распределить работу записи и чтения и добрать страницу?
```

```mermaid
flowchart LR
    A[Автор A: 200 подписчиков] --- U[Читатель F подписан на обоих]
    B[Автор B: 2 млн подписчиков] --- U
    U --- S[Лента: p99 меньше 200 мс]
```

В учебной модели используется гибрид. Для обычных авторов публикация добавляется в ленты подписчиков. Для авторов с дорогим fan-out последние публикации автора подмешиваются на чтении. Порог зависит от стоимости записи, доли активных читателей и допустимой задержки.

Базовые подходы (детально в [Design Feed System](design-feed-system-interview.md)):

| Подход | Плюсы | Минусы |
|--------|------|------|
| **Push (fan-out on write)** | ограниченная выборка из готового списка | дорого для знаменитостей (write × N followers) |
| **Pull (fan-out on read)** | дешёвая запись | дорогое чтение: join по N followees |
| **Hybrid** | лучшее из обоих | сложнее логика |

**Гибрид для учебного проекта**:

```
WHEN user_X публикует photo:
    IF followers_count(X) < 100_000:
        // fan-out on write
        FOR each follower F of X:
            ZADD feed:{F} timestamp photo_id  // push
    ELSE:
        // celebrity — pull on read
        celebrity_inbox:{X}.append(photo_id)

WHEN follower F открывает feed(limit, cursor):
    streams = открыть ленту F и ветки популярных авторов
              строго ниже cursor по (ts_micros, photo_id)
    result = []
    seen = set()
    last_examined = cursor
    WHILE result.size < limit AND остался бюджет:
        item = взять максимальную голову среди всех веток
        IF item отсутствует:
            break
        last_examined = item.order_key
        IF item.photo_id ещё не в seen AND item видим для F:
            result.add(item)
        seen.add(item.photo_id)
        // При исчерпании буфера запросить следующую порцию этой ветки.
    return result, last_examined если есть продолжение
```

```mermaid
sequenceDiagram
    autonumber
    participant U as User upload
    participant FS as Feed Service
    participant FO as Fan-out Worker
    participant K as Kafka
    participant R as Redis ZSET<br/>feed:{follower}
    participant V as Viewer

    U->>FS: публикация перешла в READY
    FS->>K: PhotoPublished(photoId, authorId) из outbox
    FO->>K: consume
    FO->>FO: load followers(authorId)
    alt followers < 100k
        loop each follower
            FO->>R: ZADD feed:{F} ts photoId
        end
    else celebrity
        FO->>R: ZADD celeb_inbox:{authorId} ts photoId
    end

    V->>FS: GET /feed
    FS->>R: порция feed:{viewerId} ниже общего курсора
    FS->>R: порции celeb_inbox:{C} ниже общего курсора
    FS->>FS: общий порядок, dedup, проверка видимости
    opt не набрали страницу и есть бюджет
        FS->>R: дочитать порции под границами веток
    end
    FS-->>V: feed items
```

Структура Redis ZSET:

```
KEY: feed:{viewerId}
VALUE: ZSET, score = ts_micros, member = photo_id
TTL:   30 days (старее уходит в paginated DB fetch)

CACHE SIZE: 500M users × 500 items × 50 bytes = 12,5 TB полезных данных без накладных расходов
SHARDING: slot ключа feed:{viewerId}
```

**Обрезка (trim)**: фид в Redis ограничен ~1000 последними элементами, иначе ZSET рос бы безгранично; что старее — догружается пагинацией через Postgres.

Обе ветки используют неизменяемую пару `(ts_micros, photo_id)` в порядке убывания. При равном score обратный диапазон Redis сравнивает байты member в обратном лексикографическом порядке. Храните UUID как канонические строки фиксированной длины в нижнем регистре. Используйте эквивалентное байтовое сравнение в БД, приложении и курсоре. Выборка на границе равных score учитывает ID. [Redis ZRANGE](https://redis.io/docs/latest/commands/zrange/)

Копии одного поста из разных веток несут одну пару сортировки. Если из первых 20 кандидатов пять скрыты, доберите следующие порции в том же порядке. При исчерпании бюджета верните укороченную страницу с курсором последнего проверенного ключа, если обход можно продолжить. Для меняющегося ML-ранга используйте пагинацию по закреплённой версии выдачи.


---

## Q12. Stories: 24h TTL и read-heavy паттерн?

```text
Две stories одного автора опубликованы в 12:00 и 12:30. Каждая доступна 24 часа. В 12:15 следующего дня обе записи ещё есть в индексе Redis. Для обычного автора нужен список зрителей, для популярного достаточно оценки числа. Как обслужить чтение?
```

Срок story отсчитывается от публикации. Запишите `expires_at = published_at + 24h` в авторитетных метаданных. При чтении проверяйте время и право просмотра. Redis ускоряет чтение активного набора. У ZSET нет TTL на отдельного члена. Истечение ключа удалит весь индекс автора.

```redis
SET story:s1 "<metadata>" EXAT 1760000000
ZADD user_stories:7 1760000000 s1
ZADD user_stories:7 1760001800 s2
ZRANGEBYSCORE user_stories:7 (1760000000 +inf
ZREMRANGEBYSCORE user_stories:7 -inf 1760000000
```

В примере время чтения 1760000000 в секундах Unix. Запрос выбирает только s2. Метаданные s2 хранятся отдельным ключом до своего дедлайна. `SET EXAT` доступен в Redis 6.2+. При ранней потере ключа метаданные можно восстановить из источника. Поздняя запись с тем же абсолютным дедлайном не продлевает story. Выдача медиа также учитывает дедлайн и полномочия. [Redis SET](https://redis.io/docs/latest/commands/set/) · [Redis EXPIRE](https://redis.io/docs/latest/commands/expire/)

500 млн зрителей при 5 просмотренных stories в сутки дают 2,5 млрд просмотров. Для точного списка используется множество зрителей (`SADD`) с отдельным сроком хранения. Если нужен только приблизительный размер аудитории, `PFADD` и `PFCOUNT` дают оценку кардинальности с относительной стандартной ошибкой около 0,81%. HyperLogLog не позволяет перечислить зрителей. [Redis HyperLogLog](https://redis.io/docs/latest/develop/data-types/probabilistic/hyperloglogs/)

---

## Q13. Likes counter: hot photos и write-behind?

```text
Вирусное фото получает 10 000 изменений реакций/с. Пользователь должен сразу видеть свой лайк. Подтверждённая реакция должна пережить потерю оперативного буфера. Агрегат может отставать, журнал доставляет повторы. Для одного бакета после unlike проекция получает значения 100/v41, 99/v42 и повтор 100/v41. Как сохранять реакции и счётчик?
```

```mermaid
sequenceDiagram
    participant S as Журнал проекции
    participant P as Воркер одного бакета
    S->>P: v41, count=100
    S->>P: v42, count=99 после unlike
    S->>P: повтор v41, count=100
```

Отделите долговечную реакцию пользователя от агрегата. Подтверждение лайка означает, что реакция сохранена. Счётчик может запаздывать. Изменение реакции и событие outbox записывают одной транзакцией. Повтор без изменения состояния не создаёт дельту.

```mermaid
flowchart LR
    API[Like API] --> TX[Реакция и outbox в одной транзакции]
    TX --> K[Kafka]
    K --> C[Проекция по бакетам с дедупликацией событий]
    C --> R[Счётчик в Redis]
    C --> P[Пакетная фиксация версий агрегата в PostgreSQL]
```

Для горячего фото распределите реакции по бакетам на основе user_id. Воркеры пакетно применяют +1 и −1. Фиксация дельты и отметки обработки event_id должна быть атомарной в долговечной проекции. Альтернатива состоит в повторном построении состояния из журнала с согласованного checkpoint. Redis можно заполнить из проекции. Сбой между отдельными `SADD` и `INCR` оставил бы неверный счётчик даже при повторе, поскольку `SADD` уже принял пользователя. [Transactional outbox](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html)

Пусть один бакет хранит 100/v41. После unlike приходит 99/v42, а затем повтор 100/v41. Условная запись заменяет пару только при большей версии этого бакета. Остаётся 99/v42. Максимум значений ошибочно оставил бы 100. Если другой бакет хранит 12/v7, агрегат этих двух бакетов равен 111. Версии сравнивают только внутри бакета. Состояние «я поставил лайк» читается по реакции пользователя с требуемой гарантией read-your-writes.

---

## Q14. (!) Direct Messages: WebSocket и Cassandra?

```text
Участники чата подключены к разным gateway, получатель иногда офлайн. Сообщение после accepted должно пережить падение gateway. При повторе сохраняется client_message_id. При переподключении клиент ещё не получил m7, а через сокет уже приходит m8. Историю читают страницами одного разговора. Как организовать доставку и восстановление?
```

```mermaid
sequenceDiagram
    participant A as Отправитель
    participant G as Gateway A
    participant B as Получатель на другом gateway
    A->>G: команда m7
    G-->>A: accepted
    Note over G,B: gateway A падает, B переподключается
    Note over B: m8 пришло через сокет, m7 ещё не получено
```

Доставка сообщений в реальном времени держится на двух опорах: **WebSocket** даёт постоянное двунаправленное соединение для мгновенного push, а **Cassandra** хранит историю – партиции разделены по разговору и временному бакету. Между ними Kafka разносит сообщение на тот gateway, к которому подключён получатель.

Архитектура чата (детально в [Design Chat System](design-chat-system-interview.md)), полный flow ниже:

```mermaid
sequenceDiagram
    autonumber
    participant A as User A
    participant LB as Connection LB
    participant GW1 as Gateway-1<br/>(WebSocket)
    participant GW2 as Gateway-2
    participant REDIS as Redis<br/>(sessions map)
    participant W as Сервис записи
    participant K as Kafka<br/>messages
    participant CASS as Cassandra<br/>(persist)
    participant B as User B

    A->>LB: WS Upgrade
    LB->>GW1: route by hash(userA)
    GW1->>REDIS: SET session:A → GW1

    A->>GW1: send msg(convId, clientMessageId, body)
    GW1->>W: передать команду с clientMessageId
    W->>K: транзакция Streams с событием и журналом состояния
    K-->>W: закоммиченный результат read_committed
    W-->>GW1: msgId и seq
    GW1-->>A: accepted(msgId)
    K->>CASS: запись с прежними bucket, msgId и seq
    K->>GW2: route using live session map
    GW2->>REDIS: check session generation
    GW2->>B: push via WS
    B->>GW2: ack delivered
    GW2->>CASS: persist receipt separately
```

**Схема Cassandra**:

```cql
CREATE TABLE conversation_messages (
    conv_id     UUID,
    bucket      INT,                  -- день, для time-bucketing
    seq         BIGINT,
    msg_id      TIMEUUID,
    sender_id   BIGINT,
    body        TEXT,
    media_url   TEXT,
    PRIMARY KEY ((conv_id, bucket), seq)
) WITH CLUSTERING ORDER BY (seq DESC);

CREATE TABLE user_conversations (
    user_id     BIGINT,
    last_msg_ts TIMESTAMP,
    conv_id     UUID,
    unread_count INT,
    PRIMARY KEY (user_id, last_msg_ts, conv_id)
) WITH CLUSTERING ORDER BY (last_msg_ts DESC);
```

**Почему Cassandra**:

- История принимает много вставок и обслуживает диапазон по ключу раздела. Горячий разговор требует отдельного расчёта.
- Partition по `(conv_id, bucket)` ограничивает объём раздела. Для очень активного разговора одного дневного бакета может быть слишком много.
- TTL: можно задать retention (например, 1 год).
- Multi-DC репликация для гео-доступности.

**Масштабирование WebSocket**:

- 500M DAU × ~30% активных одновременно = ~150M одновременных соединений.
- 100k соединений на инстанс → 1500 gateway-нод.
- Sticky-маршрутизация через consistent hash по `userId`.
- При смерти gateway-ноды — клиент переподключается (auto-reconnect), экспоненциальный backoff.

Сервис записи сериализует команды разговора в одной партиции Kafka. До `accepted` он фиксирует соответствие `(conv_id, sender_id, client_message_id) → (msg_id, seq, bucket)` вместе с каноническим событием. В примере Kafka Streams работает с `processing.guarantee=exactly_once_v2`. State store хранит соответствие ключа и результат команды. Kafka-транзакция фиксирует changelog этого состояния, каноническое событие с `msg_id`, `seq` и `bucket`, а также позицию входа. Слой ответа выдаёт `accepted(msgId)` после чтения закоммиченного результата с `read_committed`. Для повторной команды он получает ранее назначенные значения из результата дедупликации. Cassandra и WebSocket находятся за пределами этой транзакции. [Kafka Streams 4.3, гарантии обработки](https://kafka.apache.org/43/streams/core-concepts/) Материализатор берёт идентификаторы из события, поэтому повтор попадает в ту же строку Cassandra. Если схема использует TIMEUUID как ключ строки, он тоже должен оставаться прежним.

`accepted` после коммита журнала переживает потерю gateway. Для отказа одного брокера в учебной конфигурации используйте replication factor 3, `acks=all`, `min.insync.replicas=2` и запрет нечистого выбора лидера. Если нужное число реплик недоступно, подтверждение записи не выдаётся. Потребители Kafka читают закоммиченные события. [Kafka 4.3, настройки producer](https://kafka.apache.org/43/configuration/producer-configs/#acks)

История публикует непрерывную позицию материализатора после сохранения всех сообщений до неё. Согласованность записи и чтения истории должна позволять дочитать этот диапазон. Клиент при переподключении подписывается на события, буферизует новые номера и дочитывает историю до заявленной позиции. Если курсор клиента и история на 6, а сокет принёс 8, курсор остаётся на 6. Когда история доступна до 7, клиент дочитывает 7, применяет буферизованное 8 и сохраняет курсор 8. Повторы по seq отбрасываются. Receipt хранится на получателя или устройство по контракту продукта.

Модель порядка и границы гарантии доставки описаны в документации Kafka. [Kafka 4.3, Design](https://kafka.apache.org/43/design/design/)

---

## Q15. Push notifications: APNs/FCM и Kafka pipeline?

```text
До закрытия минутного окна пришло 1000 уникальных событий лайка одного фото, разрешённых настройками пользователя. Ограничение «одна сводка на окно» относится к логической сводке. При потерянном ответе провайдера допустим статус «исход неизвестен», автоматический повтор в этом случае запрещён. Kafka повторяет отдельные события. Путь события проходит через входной журнал, обработчик и диспетчер push. Обработчик может упасть между чтением входа и сохранением результата. Отправитель может получить явный временный отказ, позднюю ошибку для прежней регистрации или потерять ответ. Как вести очередь и результаты?
```

События (лайк, комментарий, follow, DM) проходят через Kafka в NotificationService, который фильтрует их по настройкам пользователя и батчит, а затем отдаёт в платформенные шлюзы — APNs для iOS и FCM для Android. Асинхронный конвейер нужен, чтобы всплеск событий не ронял отправку и позволял схлопывать спам в одно уведомление.

**Конвейер**:

```
Event (like/comment/follow/dm)
    ↓ Kafka topic "user-events"
NotificationService
    ↓ проверка настроек пользователя
Kafka topic "outgoing-push"
    ↓
Push-Dispatcher
    ↓
APNs (iOS) / FCM (Android) / WebPush
```

```text
handle(event):
    transaction:
        if event.id ещё не обработан:
            сохранить отметку event.id
            if настройки разрешают отправку:
                if event.type == LIKE:
                    обновить долговечную пачку для получателя, фото и окна
                else:
                    записать исходящее уведомление в outbox
    подтвердить входную позицию после коммита

close(window):
    transaction:
        если окно ещё открыто и срок закончился:
            закрыть окно и сохранить сводку в outbox с уникальным ключом окна
```

При закрытии окна с 1000 уникальных разрешённых событий в логической сводке `count=1000`. Повторы Kafka внутри окна не увеличивают счётчик.

**APNs**:

- HTTP/2, мультиплексированное постоянное соединение.
- Соединения переиспользуют. Параллелизм и пропускную способность определяют по ответам провайдера и измерениям.
- Истёк push-токен → очистка.

**Сбои**:

- APNs `BadDeviceToken` требует проверить токен и окружение. `Unregistered` относится к регистрации из запроса. Поздняя ошибка не должна отключить уже обновлённую регистрацию.
- На временный отказ применяют правила провайдера и дедлайн сообщения. Для FCM учитывают Retry-After, если он передан. [APNs](https://developer.apple.com/documentation/usernotifications/handling-notification-responses-from-apns) · [FCM](https://firebase.google.com/docs/cloud-messaging/error-codes)

Отметка event_id и эффект фиксируются одной транзакцией. Повтор после коммита не увеличит пачку второй раз. Закрытие окна и запись сводки в outbox тоже атомарны. Опоздавшие события обрабатываются по политике окна. Relay отправляет записи в outgoing-push с устойчивым ID для дедупликации. При параллельной обработке соблюдайте границу непрерывного прогресса из Q24. Диспетчер фиксирует явный временный отказ и может повторить запрос по правилам провайдера до истечения дедлайна. При потере ответа запрос мог быть принят. Диспетчер сохраняет статус «исход неизвестен» и по контракту задачи прекращает автоматические повторы. Если другая политика разрешает повтор с неизвестным исходом, пользователь может увидеть дубль даже при единственной записи outbox. Приём запроса провайдером, доставка на устройство и показ пользователю имеют отдельные гарантии. [Стадии доставки FCM](https://firebase.google.com/docs/cloud-messaging/understand-delivery)

Например, запрос ушёл на регистрацию v7. Пока он был в пути, устройство записало v8. Поздний ответ `Unregistered` для v7 вызывает условное снятие регистрации только при совпадении версии текущей записи с версией запроса. v8 остаётся активной.

---

## Q16. (!) Поиск: hashtag, username, автодополнение?

```text
В поиске есть cristiano и crystal. При вводе crist первый подходит, совпадения только по cr недостаточно. Требуются поиск по username, хештеги и обновление индекса с допустимым отставанием. Как построить индекс и анализ запроса?
```

Поиск строится на **Elasticsearch**: full-text по username/bio/хештегам, а автодополнение «по мере набора» – на edge n-grams, которые заранее режут `cristiano` на префиксы `cr`, `cri`, `cris`… Релевантность подкручивается популярностью аккаунта (число подписчиков). Индекс наполняется из Postgres через CDC, с измеряемой задержкой от коммита до видимости в поиске.

**Elasticsearch** (см. [Elasticsearch](../databases/elasticsearch-interview.md)):

Индекс для users:

```json
PUT /users
{
  "mappings": {
    "properties": {
      "username":      { "type": "text", "analyzer": "username_analyzer", "search_analyzer": "username_search" },
      "username_kw":   { "type": "keyword" },
      "display_name":  { "type": "text" },
      "bio":           { "type": "text" },
      "followers":     { "type": "long" }
    }
  },
  "settings": {
    "analysis": {
      "analyzer": {
        "username_search": { "tokenizer": "keyword", "filter": ["lowercase"] },
        "username_analyzer": {
          "tokenizer": "edge_ngram_tokenizer",
          "filter": ["lowercase"]
        }
      },
      "tokenizer": {
        "edge_ngram_tokenizer": {
          "type": "edge_ngram",
          "min_gram": 2,
          "max_gram": 20
        }
      }
    }
  }
}
```

**Запрос автодополнения**:

```json
GET /users/_search
{
  "query": {
    "function_score": {
      "query": { "match": { "username": "crist" } },
      "field_value_factor": {
        "field": "followers",
        "modifier": "log1p"
      }
    }
  },
  "size": 10
}
```

В примере `log1p` использует десятичный логарифм. В режиме по умолчанию функция умножает исходный балл совпадения. При followers = 0 множитель будет нулевым. Для продуктового ранжирования можно добавить ненулевую базу или выбрать другой способ комбинирования.

Здесь `username_analyzer` на edge n-grams позволяет находить аккаунт уже по первым 2 символам ввода.

**Поиск по хештегам**:

- Индекс `hashtags` со счётчиком постов.
- Trending можно строить на оконном потоке Kafka, поддерживая набор кандидатов и оценивая их частоты через Count-Min Sketch. Сам sketch отвечает на запрос частоты по ключу, поэтому набор кандидатов ведут отдельно.

**Конвейер индексации**:

```
Postgres CDC (Debezium) → Kafka → Elasticsearch indexer
Lag: измерять время от коммита до видимости в поиске
```

Префиксы строятся при индексации. При вводе crist поисковый анализатор оставляет целый нормализованный токен. Совпадения только по cr недостаточно. Для ввода длиннее max_gram нужен запасной путь. Закрытие доступа проверяют по актуальной политике поверх индекса. [Elastic edge n-gram tokenizer](https://www.elastic.co/docs/reference/text-analysis/analysis-edgengram-tokenizer) · [Elastic function score](https://www.elastic.co/docs/reference/query-languages/query-dsl/query-dsl-function-score-query)

---

## Q17. (!) Explore page: ML pipeline и offline batch?

```text
Explore должен вернуть до 30 позиций за 100 мс. Реакции пользователя после ночного пересчёта должны учитываться в порядке выдачи в течение минуты. Полный поиск на запрос дороже бюджета. Чтение ограниченного набора и свежих признаков вместе с оценкой набора и остальным путём ответа укладываются в 100 мс. Для нового пользователя персональной истории нет. Где выполнять этапы?
```

```mermaid
flowchart LR
    U[Открыть Explore] --> P[До 30 результатов за 100 мс]
    C[Полный каталог] --- B[Полный проход дороже бюджета]
    E[Учесть реакции в порядке в течение минуты] --- P
```

В учебной модели ночной batch заготавливает до 500 кандидатов на пользователя. На запросе модель пересортировывает кандидатов по свежим признакам и возвращает до 30. Пул можно дополнять онлайн. Реакция в 10:03 должна учитываться уже в 10:04. Этот срок относится к обновлению признаков и к кэшу ранжированного ответа. Meta описывает многоступенчатый Explore с retrieval и несколькими проходами ранжирования. [Engineering at Meta](https://engineering.fb.com/2023/08/09/ml-applications/scaling-instagram-explore-recommendations-system/)

Архитектура и алгоритм ниже:

```mermaid
flowchart TB
    EVENTS[User events<br/>like, comment, save, dwell time]
    LAKE[(Data Lake<br/>S3 Parquet)]
    SPARK[Spark/Flink batch jobs<br/>nightly]
    EMB[Embedding model<br/>collaborative + content]
    VEC[(Vector store<br/>Faiss/Milvus)]
    PRECOMPUTE[Pre-compute candidates<br/>per user]
    REDIS[(Redis<br/>explore:user_id)]
    API[Explore API]
    USER[User device]

    EVENTS --> LAKE
    LAKE --> SPARK
    SPARK --> EMB
    EMB --> VEC
    VEC --> PRECOMPUTE
    PRECOMPUTE --> REDIS
    USER --> API
    API --> REDIS
    API --> EMB
    EMB -.->|real-time features| API
```

**Двухступенчатая модель**:

1. **Генерация кандидатов** (offline, ночью):
   - Collaborative filtering: ALS / matrix factorization → эмбеддинг пользователя.
   - Content-based: CLIP/ResNet эмбеддинг фото → ANN-поиск «похожих на ранее залайканные».
   - Топ-500 кандидатов на пользователя сохраняем в `explore:{userId}`.

2. **Онлайн-ранжирование** (real-time на каждый GET /explore):
   - GBDT (XGBoost/LightGBM) или DNN.
   - Признаки: свежесть, engagement rate фото, история взаимодействия пользователь-автор, локация, время суток, устройство.
   - Сортирует 500 кандидатов → топ-30 в ответ.

Подробнее про эмбеддинги — [Embeddings](../ai-ml/embeddings-interview.md).

**Холодный старт**: новый пользователь → trending-контент в его регионе + по языку.

**Разнообразие**: после ранжирования применяется reranker (MMR — Maximal Marginal Relevance), чтобы не показывать 20 фото кошек подряд.

Свежий рейтинг не исправит пустой пул кандидатов. Дополнительный retrieval помогает с новым контентом и холодным стартом. Перед показом применяют актуальную видимость, модерацию и удаление к кандидатам из всех источников.

---

## Q18. Модерация контента: ML + human-in-loop?

```text
Нужна проверка больших объёмов медиа до показа. Известный запрещённый материал можно сопоставлять по отпечаткам. Модель даёт оценки, пограничные случаи требуют человека, ручной ресурс ограничен. Как организовать проверки и очередь?
```

Каскад использует совпадения с известным набором, классификаторы медиа, OCR и ручную проверку пограничных случаев. Задержки и пороги в примере иллюстративны. Их выбирают по валидации модели, правилам продукта и мощности очереди.

**Уровни**:

| Уровень | Что | Задержка |
|---------|-----|---------|
| L1: hash-match | PhotoDNA hash для известного CSAM, террористического контента | < 1 сек |
| L2: ML-классификатор | NSFW, насилие, hate speech, спам | 100-500 мс |
| L3: OCR + текстовый классификатор | Текст на картинках → токсичные формулировки | 1-2 сек |
| L4: Человек-ревьюер | Попадает в очередь ревьюеров, если максимальный score попал в диапазон 0,50–0,95 включительно | минуты–часы |

**Pipeline**:

```
moderate(media):
    fingerprint = check_fingerprint(media)
    if fingerprint == CONFIRMED_BLOCKLIST_MATCH:
        BLOCK
        return
    if fingerprint != NO_MATCH:
        KEEP_PRIVATE_PENDING
        return

    scores = run_required_classifiers_and_ocr(media)
    if any_required_check_failed(scores):
        KEEP_PRIVATE_PENDING
        return
    max_score = max(scores)
    if max_score > 0.95:
        BLOCK_AND_NOTIFY
    elif max_score >= 0.5:
        KEEP_PRIVATE_AND_QUEUE_REVIEW
    else:
        ALLOW_MODERATION_STAGE
```

Подтверждённое запрещённое совпадение блокирует медиа до оценки моделями. Без совпадения и при успешно пройденных обязательных проверках оценка 0,72 оставляет медиа закрытым до ручного решения. При тех же предпосылках 0,24 позволяет пройти этап модерации. Публикация требует остальных обязательных этапов текущего задания из Q5. При сбое обязательной проверки задача остаётся закрытой в ожидании результата проверки.

**Очередь на ручную проверку**:

- Kafka topic `moderation-queue`.
- Пример цели для непустой когорты задач, поступивших в ручную очередь за сутки. За 24 часа с момента постановки решение должно быть принято по 95% всех задач этой когорты. Пустую когорту отмечают как отсутствие наблюдений. Мощность ручной очереди рассчитывают по доле пограничных случаев среди всех задач с валидным результатом обязательных автоматических проверок за тот же период.

**Ложные срабатывания**: процесс апелляций — пользователь может оспорить, второй ревьюер пересматривает.

---

## Q19. (!) Стратегия CDN: CloudFront, edge resize, HTTP/3?

```text
Публичное фото отдают в 150, 320 и 1080 px и в JPEG или AVIF. Готовые варианты неизменяемы. Один размер и формат должны повторно использовать общий CDN-кэш. Что входит в выбор и ключ варианта, как участвуют edge и HTTP/3?
```

CDN кеширует публичные варианты изображения рядом со зрителем. В учебной схеме CloudFront Function выбирает путь заранее подготовленного варианта, а отсутствующие варианты при необходимости создаёт отдельный обработчик. Разные размеры и форматы должны давать разные ключи. Для закрытых файлов действуют отдельные правила доступа.

Поток получения фото:

```
Client request: GET /p/abc123.jpg?w=320&fmt=avif
    ↓
Viewer-request: /p/abc123_320.avif, query string пуст
    ↓
CloudFront edge: поиск варианта /p/abc123_320.avif
    ├─ HIT: ответ за ~20-50 мс
    └─ MISS:
        ↓ Origin Shield (regional cache)
        ↓ S3: объект p/abc123_320.avif
```

**Оптимизация изображений на edge**:

- Viewer-request функция переводит параметры запроса в нормализованный путь варианта. Вычисление байтов выполняет media worker или сервис преобразования.
- В этом примере идентификатор в пути содержит только латинские буквы и цифры. Исходный путь `/p/<id>.jpg` принимает параметры `w` и `fmt`. При отсутствии или неподдерживаемом значении подставляются `320` и `jpg` соответственно.
- Готовый путь `/p/<id>_<размер>.<формат>` уже задаёт вариант. На нём параметры запроса игнорируются. Для обоих путей функция очищает query string, а общая cache policy исключает параметры, cookie и заголовки выбора варианта из ключа. Оба пути обслуживает один cache behavior.

```javascript
function handler(event) {
    var req = event.request;
    var ready = /^\/p\/[A-Za-z0-9]+_(150|320|1080)\.(jpg|avif)$/.test(req.uri);
    if (ready) {
        req.querystring = {};
        return req;
    }

    var source = /^\/p\/([A-Za-z0-9]+)\.jpg$/.exec(req.uri);
    if (!source) {
        return req;
    }

    var widths = { "150": true, "320": true, "1080": true };
    var formats = { "jpg": true, "avif": true };
    var width = req.querystring.w && req.querystring.w.value;
    var format = req.querystring.fmt && req.querystring.fmt.value;
    width = Object.prototype.hasOwnProperty.call(widths, width) ? width : "320";
    format = Object.prototype.hasOwnProperty.call(formats, format) ? format : "jpg";
    req.uri = "/p/" + source[1] + "_" + width + "." + format;
    req.querystring = {};
    return req;
}
```

Проверка на одном фото:

| Запрос | Путь после viewer-request |
| --- | --- |
| `/p/abc123.jpg?w=320&fmt=avif` | `/p/abc123_320.avif` |
| `/p/abc123_320.avif` | `/p/abc123_320.avif` |
| `/p/abc123.jpg` | `/p/abc123_320.jpg` |
| `/p/abc123_320.jpg` | `/p/abc123_320.jpg` |

В пределах одной distribution и этой политики каждая пара использует общий ключ. JPEG и AVIF остаются разными объектами.

**HTTP/3 (QUIC)**:

- Потеря пакета одного потока QUIC может задержать этот поток, пока другие продолжаются. Общий контроль перегрузки всё равно влияет на все потоки.
- Повторное QUIC-соединение может использовать 0-RTT при поддержке со стороны сервера и клиента. Это возможность транспорта, сроки ответа зависят от сети и кэша.

**Cache key**: путь уже содержит размер и формат. При выборе формата из Accept нормализуйте результат в путь аналогично. Для публичных общих вариантов cookie не входят в ключ.

**TTL**:

- Медиафайлы: 30 дней (immutable, URL содержит hash).
- HTML/JSON-ответы API: NO-CACHE или 5-30 сек (через CloudFront для GET).

Формат события функции, политика ключа и транспорт описаны в документации. [CloudFront Functions](https://docs.aws.amazon.com/AmazonCloudFront/latest/DeveloperGuide/functions-event-structure.html) · [Cache key](https://docs.aws.amazon.com/AmazonCloudFront/latest/DeveloperGuide/controlling-the-cache-key.html) · [HTTP/3](https://www.rfc-editor.org/rfc/rfc9114.html)

Подробнее: [CDN interview](../architecture/cdn-interview.md).

---

## Q20. Viral photo: hot key и prefetch?

```text
Публичное изображение с одним URL выходит одновременно в нескольких регионах. Всплеск трафика ожидается через минуту, edge-кэши холодны, origin видит повторные GET за тем же объектом. Чем уменьшить число запросов к origin и когда полезен прогрев?
```

Сначала различите нагрузку на edge, запросы к origin и чтения метаданных. Один популярный объект остаётся одним ключом, даже если к его имени добавить случайный суффикс. Разнести по префиксам можно набор разных объектов. Пропускная способность S3 на partitioned prefix описывает масштабирование, а не универсальный жёсткий предел для одного ключа. При внезапном росте AWS допускает временные 503 Slow Down. [Производительность Amazon S3](https://docs.aws.amazon.com/AmazonS3/latest/userguide/optimizing-performance.html)

Для публичной версии с неизменяемыми байтами используйте общий нормализованный cache key, подходящий TTL и схлопывание одновременных промахов через Origin Shield. Origin Shield помогает собрать запросы за одним объектом из разных edge-кэшей. Его эффект проверяют по origin request rate и задержке. [CloudFront Origin Shield](https://docs.aws.amazon.com/AmazonCloudFront/latest/DeveloperGuide/origin-shield.html)

Ограниченный прогрев из нескольких важных регионов может снизить число холодных промахов перед известным пиком. Отдельный GET не даёт гарантии наполнения всех POP. Для отказоустойчивости origin можно задать резерв и измерить задержку репликации. Для горячих метаданных подходят короткий L1 и чтения с реплик там, где допустима задержка. Проверки доступа используют актуальный источник.

---

## Q21. Cache invalidation при delete photo?

```text
Пост удалён и исчез из выдачи API. В CDN ещё свежа публичная копия, у читателя есть старый прямой URL. После ACK новые запросы в управляемой сети не должны получать байты. Как спроектировать такой контракт и что можно сделать со ссылками, уже выданными публично?
```

Удаление влияет на видимость поста, выдачу байтов по старому URL и физическую очистку. Обновление метаданных скрывает пост в новых ответах ленты после проверки актуального состояния. Свежий cache hit по прямому публичному URL способен выдать старые байты без обращения к origin.

Есть два способа выдержать строгий ACK. Для закрытой раздачи на каждом управляемом пути проверяйте право и актуальный статус до выдачи, включая HIT. При сбое проверки выдача закрывается. TTL и отстающая проекция не подтверждают отзыв.

Для уже выданного публичного URL сначала зафиксируйте tombstone и запретите повторное наполнение по нему на origin и преобразователях Q19. Затем запустите отзыв всех управляемых путей выдачи. В CloudFront перечислите варианты, исходные и переписанные URI, учитываемые query strings и все задействованные distributions. Учитывайте промежуточные кэши и параллельные наполнения. Проверьте завершение инвалидаций и действие запрета выдачи на origin. До выполнения этих условий возвращайте состояние операции, а строгий ACK выдайте после проверки. Гарантия покрывает новые запросы в управляемой сети. Уже выданные байты и ранее скачанные файлы остаются у получателя. [CloudFront, пути инвалидации](https://docs.aws.amazon.com/AmazonCloudFront/latest/DeveloperGuide/invalidation-specifying-objects.html)

Например, для AVIF 320 px из Q19 учтите исходный путь `/p/abc123.jpg` и канонический `/p/abc123_320.avif`. В этом примере функция очищает query string до поиска в кэше. После отзыва проверьте оба входа: `/p/abc123.jpg?w=320&fmt=avif` и прямой `/p/abc123_320.avif`. Пока хотя бы один обслуживающий distribution не завершил отзыв, строгий ACK преждевременен. Статус CloudFront `Completed` подтверждает завершение конкретного пакета путей. Для ACK нужны подтверждения по всем пакетам из плана отзыва и действующий запрет наполнения. [Статус инвалидации CloudFront](https://docs.aws.amazon.com/cloudfront/latest/APIReference/API_Invalidation.html)

Версионированные URL помогают при замене изображения, но старые пути живут по своей политике. Для удаления соберите оригинал, миниатюры и профили видео, реплики, версии объектов и поисковые записи. Срок очистки определяет продуктовая политика хранения. Например, фоновое удаление через 30 дней возможно в системе, где такое окно задано явно и доступ прекращается раньше.

```sql
UPDATE photos
SET status = 'DELETED'
WHERE photo_id = :photo_id AND user_id = :owner_id AND status <> 'DELETED';
-- В той же транзакции записать задачу отзыва известных путей в outbox.
-- Коммит запускает обработку. Строгий ACK ждёт подтверждения по всем путям.
```

---

## Q22. (!) Multi-region deployment и consistency?

```text
У каждого шарда один владелец записи. Читатель в ЕС только что записал данные в домашнем регионе, его локальная реплика дошла до позиции 106, а запись k подтверждена на позиции 108. При потере связи оба региона остаются доступны клиентам. Как дать read-your-writes и безопасно сменить владельца?
```

```mermaid
sequenceDiagram
    participant A as Регион записи
    participant C as Клиент
    participant B as Локальная реплика клиента
    C->>A: запись k
    A-->>C: подтверждение k на позиции 108
    Note over A,B: реплика на позиции 106, связь пропала
    C->>B: чтение k
```

В примере у каждого шарда один активный регион записи. Реплики других регионов догоняют асинхронно. Обычные чтения идут в ближайшую пригодную реплику. Для операций, которым нужны собственная запись или актуальные права, маршрут зависит от позиции репликации и гарантий операции.

Архитектура ниже:

```mermaid
flowchart TB
    subgraph us-east
        USAPP[App tier]
        USPG[(Postgres primary)]
        USREDIS[(Redis cluster)]
    end
    subgraph eu-west
        EUAPP[App tier]
        EUPG[(Postgres primary<br/>для EU users)]
        EUREDIS[(Redis cluster)]
    end
    subgraph apac
        APAPP[App tier]
        APPG[(Postgres primary<br/>для APAC users)]
        APREDIS[(Redis cluster)]
    end

    USPG -->|async| EUREPL[(Replica of US shard in EU)]
    EUPG -->|async| APREPL[(Replica of EU shard in APAC)]
    APPG -->|async| USREPL[(Replica of APAC shard in US)]
    S3GLOBAL[(S3 with cross-region replication)]
    USAPP --> S3GLOBAL
    EUAPP --> S3GLOBAL
    APAPP --> S3GLOBAL
```

**Подход** — geo-partitioning по home-региону пользователя:

- Каждый пользователь приписан к региону при регистрации (по IP).
- Все записи пользователя идут в его home-регион (низкая задержка).
- Чтения предпочитают локальную реплику.
- Cross-region асинхронная репликация (например PostgreSQL logical replication для выбранных таблиц). Лаг измеряется, при отказе он может расти.

**Модель консистентности**:

- Для ленты допустимо отставание в пределах заданного бюджета свежести.
- Для read-your-writes передавайте барьер подтверждённой записи с ID истории и позицией. Читайте на узле, который применил нужную позицию в этой истории или в новой истории, включающей требуемый префикс прежней.
- Глобально уникальное имя требует единственного авторитетного владельца ключа или согласованного кворума.

**Failover**:

- DNS перенаправляет клиентов. Право записи проверяет авторитетный write gate на каждом изменении. Хранилище принимает запись только через этот контур, а контур сверяет поколение владельца при фиксации. При потере связи с кворумом gate прекращает подтверждать записи. Это закрывает запись старого владельца даже для клиентов со старым DNS.
- Если RPO допускает потерю k@108, B можно продвинуть с позиции 106 после закрытия записи у старого владельца и выполнения остальных условий failover. Продвижение даёт право записи. Для read-your-writes клиента отдельно проверяют его барьер, который B в этом случае выполнить не может. Даже позиция 109 новой истории сама по себе ничего не говорит о k. При отсутствии подтверждения переноса нужной записи верните явный статус невозможности гарантированного чтения. Корректность выбора узла проверяйте по истории и применённой позиции.
- Для PostgreSQL 19 logical replication отдельно подготовьте схему и значения последовательностей subscriber перед приёмом записей. [Ограничения логической репликации](https://www.postgresql.org/docs/19/logical-replication-restrictions.html)
- Асинхронная копия может потерять часть подтверждённых записей при аварии. Если данные нельзя потерять, политика подтверждения должна покрывать отказ региона. Отложенный приём в очередь использует отдельное состояние операции и устойчивый ключ повтора.

См. также [CAP theorem](../architecture/cap-theorem-interview.md) и [Consistency patterns](../architecture/consistency-patterns-interview.md).

---

## Q23. Rate limiting: загрузки и API?

```text
Один IP предъявляет много запросов. Один аккаунт загружает файлы напрямую в объектное хранилище и делает много подписок. Для этих действий заданы разные лимиты. Сбой клиента возможен между увеличением счётчика и установкой TTL. Как разделить лимиты?
```

Лимиты накладываются на нескольких уровнях — по IP, по пользователю и по конкретному действию — потому что разные злоупотребления требуют разных ограничений: DDoS режется на IP/edge, спам-подписки — на пользователе. Счётчики живут в Redis с TTL, алгоритм (token bucket / sliding window) подбирается под уровень.

Многоуровневое (см. [Rate limiter](design-rate-limiter-interview.md)):

| Уровень | Лимит | Алгоритм |
|---------|-------|----------|
| Глобально на IP | 1000 req/min | Token bucket в Redis |
| Загрузка фото на пользователя | 100/day | Counter + TTL |
| Загрузка story на пользователя | 50/day | Counter + TTL |
| Лайки на пользователя | 60/min | Sliding window |
| Подписки на пользователя | 200/day (антиспам) | Counter + TTL |
| Поиск на IP | 100/min | Edge (CloudFront) |

```lua
-- Redis Lua. KEYS[1] включает номер окна. ARGV[1] задан целым числом секунд.
local count = redis.call('INCR', KEYS[1])
if count == 1 then
    redis.call('EXPIRE', KEYS[1], tonumber(ARGV[1]))
end
return count
```

**Защита от ботов**:

- ML-классификатор поведения (скорость лайков/подписок, паттерн UA).
- CAPTCHA при повторных нарушениях.
- Для фильтрации по репутации IP на AWS подходят управляемые правила AWS WAF. Сигнал GuardDuty о найденной угрозе требует отдельного решения о блокировке. [AWS WAF IP reputation](https://docs.aws.amazon.com/waf/latest/developerguide/aws-managed-rule-groups-ip-rep.html)

**Мягкий vs жёсткий лимит**:

- Мягкий: показать предупреждение, троттлинг на 1 сек — не блокируем, лишь притормаживаем.
- Жёсткий: 429 Too Many Requests, временный shadow ban.

Вызывающий код сравнивает count с лимитом. Атомарная команда устраняет сбой клиента между INCR и EXPIRE. Ключ фиксированного окна включает номер окна. У границы два всплеска могут пройти почти подряд. Для скользящего ограничения подойдёт sliding window или token bucket с заданным размером всплеска. При прямой загрузке отдельно ограничивают число выданных сессий, размер одной записи и накопление повторных версий. Выдача списывает резерв ожидаемых байтов один раз по ID сессии. Принятая версия переводит соответствующий резерв в учтённое хранилище. Неиспользованный резерв освобождают, когда закрыта возможность новых записей и очищены непринятые данные. Повтор выдачи для той же сессии не списывает резерв заново.

Подписанный URL можно использовать повторно в пределах его действия. В versioned staging каждый успешный PUT может добавить хранимую версию даже при лимите размера одного PUT. Контролируйте фактические байты и число версий, удаляйте непринятые версии с учётом состояния сессии. Если требуется жёсткий предел на PUT или физические байты, применяйте его в контуре, который видит каждую запись. Квота выдачи URL считает только сессии. [S3, подписанные URL](https://docs.aws.amazon.com/AmazonS3/latest/userguide/using-presigned-url.html)

---

## Q24. Failed uploads и idempotency?

```text
Первый finalize мог закоммитить метаданные, но клиент потерял ответ. Повтор приходит с тем же аккаунтом, photo_id, ключом и данными. Воркер может получить повтор события после записи файлов. При параллельной обработке события 42 и 41 одной партиции завершаются в этом порядке. Для просроченной сессии очистка может пересечься с finalize. Что сохранять и когда подтверждать каждый шаг?
```

Если ответ на `finalize` потерян после коммита, повтор должен вернуть сохранённую операцию для того же пользователя, ключа и запроса. Привяжите ключ к владельцу, операции и хешу значащих полей. Повтор ключа с другим запросом отклоняйте. Для первой попытки метаданные, результат принятия и outbox сохраняются одной транзакцией. Уникальный ключ защищает и от двух одновременных попыток.

```java
@PostMapping("/photos/{photoId}/finalize")
public ResponseEntity<FinalizeAccepted> finalizeUpload(
    Principal principal,
    @PathVariable UUID photoId,
    @RequestHeader("Idempotency-Key") String key,
    @RequestBody FinalizeRequest request
) {
    var accepted = photoService.finalizeIdempotent(principal.getName(), photoId, key, request);
    return ResponseEntity.accepted().body(accepted);
}
```

Метод сервиса разрешает конфликт в БД и возвращает результат только после коммита. `ON CONFLICT DO NOTHING` сам по себе не возвращает прежний результат. При PostgreSQL READ COMMITTED после проигранной вставки можно прочитать запись отдельным SQL-оператором с новым снимком и проверить отпечаток запроса. Историю состояния клиент получает через отдельный GET. Если первая транзакция откатилась, повтор может выполнить операцию.

У воркера отдельная идемпотентность. Используйте детерминированные имена файлов для версии обработки и условное завершение состояния с outbox. Kafka offset продвигается после фиксации результата. При последовательной обработке одной партиции это следующая позиция после обработанной записи. При параллельной обработке фиксируйте только позицию за непрерывным префиксом завершённых задач этой партиции. Если 42 завершилась, а 41 ещё выполняется, сохранённая позиция может дойти до 41, а до 43 продвинется после фиксации результата 41. [Kafka 4.3, KafkaConsumer](https://kafka.apache.org/43/javadoc/org/apache/kafka/clients/consumer/KafkaConsumer.html) Offset не связывает транзакцией запись в Kafka, БД и S3. [Transactional outbox](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html)

Обрыв посередине возобновляется по upload ID (Q6). Незавершённые multipart uploads очищает lifecycle. Завершённые осиротевшие объекты удаляет сборщик после атомарного закрытия просроченной сессии для новых finalize. Finalize и сборщик конкурируют за одну запись сессии, например под блокировкой строки до фиксации состояния. Если finalize первым закрепил версию, сборщик сохраняет принятую версию. Если сборщик первым закрыл сессию, новый finalize уже не создаст ссылку. После закрытия сборщик может повторять очистку непринятых версий. При действующей подписи нужно учесть записи, которые ещё могут появиться до истечения разрешения или завершения запроса. Политику по staging-префиксу можно применять, если принятые оригиналы уже перенесены из него или сохранены отдельно. Если повторно загружено то же изображение с новым ключом, perceptual hash подходит для поиска похожего содержимого. Идемпотентность команды определяется её ключом и данными.

[PostgreSQL 19, Read Committed и ON CONFLICT](https://www.postgresql.org/docs/19/transaction-iso.html#XACT-READ-COMMITTED)

---

## Q25. AP vs CP: какой trade-off выбирает Instagram?

```text
Два региона потеряли связь. Лента может быть на несколько секунд старее. Оба региона получили запрос регистрации одного username, который должен принадлежать только одному аккаунту. Какие операции могут ответить локально?
```

Выбор при сетевом разделении относится к операции. Для ленты можно отвечать из отстающей проекции. Для регистрации уникального имени сторона без связи с владельцем или кворумом отклоняет подтверждение. Это сохраняет единственность имени во время разделения.

**Операции с допустимым отставанием**:

- Лента может показать устаревшие данные на несколько секунд → OK.
- Лайки видны не мгновенно во всех регионах → OK.
- Счётчик может быть приблизительным → OK для UI.

**Когда CP всё-таки нужен**:

- Проверка отзыва доступа после подтверждённой смены пароля требует актуального состояния. При потере авторитетного источника чувствительный запрос может завершиться отказом.
- Уникальность username → распределённая блокировка либо запись в один регион.
- Финансовые операции (Instagram Shop, реклама) → ACID-транзакции.

**Практический микс**:

```
read-your-own-writes: читать после проверки истории и позиции записи (Q22)
monotonic reads:      передавать нижнюю границу уже прочитанной позиции
causal consistency:   проверять зависимости перед показом результата
```

Trade-offs:

| Решение | Плюс | Минусы |
|---------|-----|------|
| Денормализация ленты | быстрая выборка готового списка | дополнительные записи и место зависят от fan-out |
| Eventual consistency | высокая доступность | сбивает с толку пользователей (только что лайкнул — не видно) |
| Активное кеширование | низкая задержка | сложная инвалидация кэша |
| Уникальность username в одном регионе | простой constraint | задержка для дальних регионов |

---

## Q26. Capacity planning: число серверов и рост?

```text
У Feed API пиковые 43 403 запроса/с. Нагрузочный тест дал 500 запросов/с на инстанс при целевом p99. Требуется 50% запаса от пика. Сколько инстансов нужно и какие дополнительные данные нужны для оценки очереди, хранилищ и отказа зоны?
```

Для учебного app tier берём пик 43 403 запросов ленты/с из Q2. Один инстанс выдерживает 500 таких запросов/с при целевом p99. При запасе 50% от пика нужно округлить вверх 43 403 × 1,5 / 500, получаем 131 инстанс. Это расчёт только ленты. Для отказа зоны проверьте, что оставшиеся инстансы выдержат пик в заданном SLO.

**Учебная инвентаризация компонентов**. Кроме Feed API, числа ниже иллюстрируют бюджеты из разных сценариев. Их нельзя вывести из одного QPS или считать оценкой действующего Instagram.

| Компонент | Кол-во | Заметка |
|-----------|--------|---------|
| Feed API | 131 | пример по измеренной пропускной способности инстанса и запасу |
| Media workers | 500 | ресайз/транскодинг с большой нагрузкой на CPU |
| ML workers (GPU) | 200 | модерация + эмбеддинги |
| Postgres shards | 1_024 логических / 64 физических хоста | |
| Cassandra nodes (DMs) | 500 | Multi-DC RF=3 |
| Redis nodes | 1_000 | 100 TB горячих данных |
| Elasticsearch | 200 нод | поисковый индекс |
| Kafka brokers | 100 | RF=3, retention 30 дней |
| S3 / Glacier | 500+ PB | lifecycle: hot 90d, cold > 90d |
| CDN POPs | 300+ | CloudFront |

**Учебный прогноз на год**. Можно сценарно заложить +10% пользователей, +30% хранилища и +25% вычислений, затем отдельно проверить долю видео и изменение среднего размера объекта.

**Оптимизация стоимости**:

- Многоуровневое хранилище сравнивают по профилю обращений, цене восстановления и времени до доступности. Медиа, которое API обязано отдать сразу, должно оставаться в пригодном классе.
- Spot-инстансы для асинхронных workers.
- Reserved-инстансы для базового app tier.
- WebP/AVIF могут уменьшить трафик. Выигрыш проверяют на своей выборке при сопоставимом качестве.

Запас 50% задан для расчёта. Отдельно проверьте переживание отказа зоны, всплески одного ключа, рост очереди при остановке воркеров и стоимость холодного архива.

См. [Latency numbers](../architecture/latency-numbers-interview.md) для оценки реалистичных времён.

---

## Q27. Главные lessons и pitfalls дизайна?

```text
В пик замедляется транскодинг, у популярного автора растёт очередь fan-out, при повторной доставке появляются дубли. Срок отзыва доступа ограничен отдельно. Какие решения помогут по каждой причине и какие гарантии следует назвать?
```

**Уроки**:

1. **Чтение и запись — разные системы**. Не пытаться сделать одну БД на всё.
2. **Асинхронность по умолчанию**. Любое тяжёлое действие (миниатюры, модерация, fan-out) → Kafka + worker.
3. **У проекций есть бюджет свежести**. Прогрев уменьшает холодные промахи. Отзыв видимости требует отдельной гарантии.
4. **Согласованность задаётся по операции**. Лента может использовать локальную проекцию, а отзыв доступа требует актуальной авторизации.
5. **Идемпотентность везде**. На каждой точке входа — Idempotency-Key или естественный ключ.

**Подводные камни** при проектировании на интервью:

- Забыть про **проблему знаменитостей** — наивный fan-out не масштабируется.
- Положить медиафайлы в Postgres BLOB → убийца I/O.
- Одно хранилище на всё → не работает при смешанной нагрузке: много чтений + много записей + поиск.
- Игнорировать **холодный старт** (новые пользователи, новые регионы).
- Не учесть стоимость – каждая явно созданная региональная копия добавляет хранение и передачу данных.
- Обновлять общий счётчик каждого горячего фото в одной строке на каждый лайк.
- Игнорировать модерацию — продукт не пройдёт legal/compliance.

**Что обязательно проговорить на интервью**:

- Дизайн API (хотя бы 5 эндпоинтов).
- Расчёт мощностей (числа, а не «много»).
- Один глубокий deep-dive (обычно лента или media pipeline).
- Trade-off хотя бы 2-3 решений.
- Режимы отказа (что если упадёт X?).
- Multi-region (если есть время).

---

## See also

- [System Design](system-design-interview.md) — общие подходы и фреймворк
- [Design Twitter](design-twitter-interview.md) — похожий социальный продукт, меньше акцент на media
- [Design Feed System](design-feed-system-interview.md) — детально про fan-out
- [Design Search](design-search-interview.md) — Elasticsearch и autocomplete
- [Design Chat System](design-chat-system-interview.md) — WebSocket архитектура для DM
- [Design Rate Limiter](design-rate-limiter-interview.md) — алгоритмы и реализация
- [CDN](../architecture/cdn-interview.md) — раздача media через edge
- [Caching strategies](../architecture/caching-strategies-interview.md) — write-behind, hot-key
- [Scalability patterns](../architecture/scalability-patterns-interview.md) — sharding, replication
- [Latency numbers](../architecture/latency-numbers-interview.md) — реальные времена операций
- [Database sharding](../databases/database-sharding-interview.md) — by user_id и follower_id
- [Database replication](../databases/database-replication-interview.md) — async cross-region
- [Cassandra](../databases/cassandra-interview.md) — для DMs
- [Elasticsearch](../databases/elasticsearch-interview.md) — для search
- [Redis](../databases/redis-interview.md) — feed cache, counters, stories TTL
- [Embeddings](../ai-ml/embeddings-interview.md) — для explore page
- [Kafka](../messaging/kafka-interview.md) — async event bus
- [CAP theorem](../architecture/cap-theorem-interview.md) – выбор гарантий по операциям
- [Consistency patterns](../architecture/consistency-patterns-interview.md) — eventual, read-your-writes
