# Fitness App

A full-stack Android fitness app where trainers build workout plans for clients, and everyone can log workouts, plan their calendar and chat in groups. Built by a four-person team for COM S 3090 at Iowa State University, Spring 2026.

## Features

- **Workouts and plans:** log workouts, build workout plans, assign them to clients or groups, and see who has completed them
- **Live group chat:** real-time messages over WebSockets, with image messages and captions
- **Calendar:** one-time and recurring events, with other users invited as participants
- **Notifications:** delivered live over WebSockets, with read and unread tracking
- **Personal bests:** record and track lifts by exercise
- **Roles:** client, trainer and admin accounts, plus permissions inside each group

## Tech stack

| Part | Built with |
| --- | --- |
| Android app | Java, Volley, OkHttp WebSockets, Material Components |
| Backend | Java 17, Spring Boot 3, Spring Data JPA, WebSockets |
| Database | MySQL (H2 in memory for tests) |
| Testing | JUnit 5, REST Assured, Espresso, JaCoCo |
| CI/CD | GitLab CI |

## Project layout

```
Backend/tutorials-springboot_unit3_1_onetoone_mysql/springboot_example   Spring Boot API
Frontend/AndroidExample                                                  Android app
.gitlab-ci.yml                                                           Build, test and deploy pipeline
```

## Running it

### Backend

You need Java 17 and MySQL. Create an empty database called `fitness`, then give the backend your own login:

```bash
cd Backend/tutorials-springboot_unit3_1_onetoone_mysql/springboot_example
export DB_USERNAME=your_user
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```

It starts on port 8080 and creates its tables on first run. To use a different database, set `DB_URL` as well, for example `jdbc:mysql://localhost:3306/fitness?useSSL=false`.

### Android app

Open `Frontend/AndroidExample` in Android Studio and run it on an emulator. The app looks for the backend on the computer running the emulator. To use another address, change the two values in `ServerConfig.java`.

### Tests

```bash
cd Backend/tutorials-springboot_unit3_1_onetoone_mysql/springboot_example
./mvnw test
```

The backend tests use an in-memory database, so they don't need MySQL. The Android UI tests are in `app/src/androidTest` and need an emulator.

## Known limits

This was a class project and isn't ready for real users. Passwords are stored as plain text, and the API trusts the user ID sent with each request.

## Team

- Chris Lopez
- Matthew Smith
- David Sanders
- Gavin Thennes
