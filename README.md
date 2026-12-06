# demo — Spring Boot (заготовка: университет)

Учебная заготовка на **Spring Boot 3** с PostgreSQL: модели факультета, группы и студента.

## Модели

| Модель | Поля |
|---|---|
| **Faculty** | факультет |
| **Group** | id, groupName, faculty, students |
| **Student** | id, age, name, lastname, group |

## API

Контроллер `/reservation`:
- `GET /reservation/{id}` — получить по id;
- `DELETE /reservation/{id}` — удалить.

Методы создания, изменения и получения списка написаны, но закомментированы — проект в процессе.

## Технологии

Java 17 · Spring Boot 3 (Web, Data JPA) · PostgreSQL · Lombok

## Запуск

PostgreSQL на `localhost:5432` (база `postgres`), пароль — в `application.properties`, затем `./mvnw spring-boot:run`.
