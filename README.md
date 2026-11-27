# SmartLearn — AI тьюторы бар онлайн-курс платформасы

## Технологиялар
Java 21, Spring Boot 3, Spring Data JPA, PostgreSQL, Flyway, Spring Security + JWT,
Swagger, JUnit 5 + Mockito, React + Tailwind, Gemini API, Docker.

## Іске қосу
1. База мен backend: `docker compose up --build`
   (Docker-сіз: PostgreSQL-де `smartlearn` базасын ашып, `cd backend && mvn spring-boot:run`)
2. Frontend: `cd frontend && npm install && npm run dev` → http://localhost:5173
3. Swagger: http://localhost:8080/swagger-ui.html
4. Тесттер: `cd backend && mvn test`

ADMIN (тек жергілікті сынақ): `admin@smartlearn.kz` / `admin12345`.
Gemini кілті болмаса, AI **mock режимінде** жұмыс істейді.

## Рөлдер
- **USER**: курс іздеу, жазылу, прогресс, AI чат / тест / ұсыныс
- **ADMIN**: USER мүмкіндіктері + курс пен сабақты басқару

## Архитектура
React → Controller → Service → Repository → PostgreSQL; AiService → AiProvider → Gemini / Mock

## Дизайн үлгілері
- **Strategy** — `AiProvider`: `GeminiAiProvider`, `MockAiProvider`
- **Builder** — entity объектілерін құру (`Course.builder()`)
- **DTO + Mapper** — entity тікелей API-ға шықпайды

## ER-диаграмма
```mermaid
erDiagram
  USERS ||--o{ ENROLLMENTS : has
  COURSES ||--o{ ENROLLMENTS : has
  COURSES ||--o{ LESSONS : contains
```

## Use-case
```mermaid
flowchart LR
  U([USER]) --> A[Курсқа жазылу]
  U --> B[AI тьюторға сұрақ]
  U --> C[Прогресс белгілеу]
  D([ADMIN]) --> E[Курс пен сабақты басқару]
```

## API
| Метод | URL | Кім |
|---|---|---|
| POST | /api/auth/register, /api/auth/login | бәрі |
| GET | /api/courses?query=&page=, /api/courses/{id} | бәрі |
| POST, PUT, DELETE | /api/courses | ADMIN |
| GET | /api/lessons?courseId=, /api/lessons/{id} | кірген қолданушы |
| POST, PUT, DELETE | /api/lessons | ADMIN |
| GET, POST, PATCH, DELETE | /api/enrollments | өз жазбалары |
| POST | /api/ai/chat, /api/ai/quiz/{lessonId} | кірген қолданушы |
| GET | /api/ai/recommend | кірген қолданушы |

## Деплой
База — Neon/Supabase, backend — Render/Railway (`backend/Dockerfile`),
frontend — Vercel (root: `frontend`). Айнымалылар `.env.example` файлында.
Деплойда `JWT_SECRET` мен `ADMIN_PASSWORD` міндетті түрде ауыстырылсын.
