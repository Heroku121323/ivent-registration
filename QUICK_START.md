# 🚀 Быстрый старт

## Запуск приложения

### Способ 1: Используя Maven (рекомендуется для разработки)

```bash
# Клонировать репозиторий
git clone https://github.com/Heroku121323/ivent-registration.git
cd ivent-registration

# Запустить приложение
mvn spring-boot:run
```

### Способ 2: Используя JAR файл

```bash
# Собрать проект
mvn clean package -DskipTests

# Запустить JAR
java -jar target/registration-1.0.0.jar
```

### Способ 3: Используя IDE (IntelliJ IDEA / Eclipse)

1. Откройте проект в IDE
2. Найдите класс `EventRegistrationApplication.java`
3. Запустите метод `main()`

## Доступ к приложению

После запуска приложение будет доступно по адресу:

- **Главная страница**: http://localhost:8080/
- **Регистрация**: http://localhost:8080/register
- **Список участников**: http://localhost:8080/participants
- **H2 Console** (для разработки): http://localhost:8080/h2-console

### Параметры подключения к H2 Console

- **JDBC URL**: `jdbc:h2:mem:eventdb`
- **Username**: `sa`
- **Password**: (оставьте пустым)

## Требования

- Java 17 или выше
- Maven 3.6+ (опционально, можно использовать встроенный wrapper)

## Остановка приложения

Нажмите `Ctrl + C` в терминале где запущено приложение.

## Порты

По умолчанию приложение использует порт **8080**. 

Если порт занят, вы можете изменить его в файле `src/main/resources/application.properties`:

```properties
server.port=8081
```

## Возможные проблемы

### Порт 8080 занят

```bash
# Linux/Mac - найти и остановить процесс на порту 8080
lsof -ti:8080 | xargs kill -9

# Или изменить порт в application.properties
```

### Ошибка компиляции

Убедитесь, что у вас установлена Java 17+:

```bash
java -version
```

## Дополнительная информация

Подробная документация доступна в [README.md](README.md)

