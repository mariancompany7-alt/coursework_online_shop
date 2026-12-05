# SmachnoBox — Бекенд на Spring Boot + Hibernate (JPA)

Повна заміна Node.js/Express + MongoDB бекенду на **Java 17 + Spring Boot 3.3 + Spring Data JPA (Hibernate) + Spring Security (JWT)** з повною сумісністю JSON-контрактів для існуючого React-фронтенду `client/SmachnoBox`.

## Стек технологій
- **Java 17**, **Spring Boot 3.3.5**
- **Spring Data JPA / Hibernate** (ORM, зв'язки `@ManyToOne`, `@OneToMany`, `@ManyToMany`, `@Embedded`, `@ElementCollection`)
- **PostgreSQL** (основна БД) + **H2** (профіль для миттєвого локального тестування)
- **Spring Security + JJWT 0.12.6 + BCrypt**

## Швидкий старт

### Варіант 1: Без встановлення PostgreSQL (вбудована БД H2)
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

### Варіант 2: З PostgreSQL
1. Створіть базу даних `smachnobox` у PostgreSQL.
2. За потреби задайте змінні середовища `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`.
3. Запустіть:
```bash
mvn spring-boot:run
```

Сервер стартує на `http://localhost:5000` (саме на цей порт налаштований фронтенд `client/SmachnoBox`).

## Тестовий адміністратор (створюється автоматично при першому старті)
- **Email:** `admin@smachnobox.ua`
- **Пароль:** `Admin123`

## Основні API ендпоінти
- `POST /api/users/register` — реєстрація користувача
- `POST /api/users/login` — авторизація (повертає JWT)
- `GET /api/users` — список користувачів (Admin)
- `GET /api/boxes` — список боксів з інгредієнтами та КБЖВ
- `POST / PUT / DELETE /api/boxes/{id}` — керування боксами (Admin)
- `GET / POST / DELETE /api/ingredients` — керування інгредієнтами
- `POST /api/orders` — оформлення замовлення (Customer)
- `GET /api/orders/myorders` — замовлення поточного користувача
- `GET /api/orders`, `PUT /api/orders/{id}/status`, `DELETE /api/orders/{id}` — керування замовленнями (Admin)
