# MEPhI Testing — UI Autotests (Web + Mobile)

Экзаменационный проект по дисциплине **«Тестирование приложений»**.

В проекте реализованы:
- **Web UI** автотесты для сайта: https://the-internet.herokuapp.com/
- **Mobile UI** автотесты для Android-приложения **Wikipedia** (org.wikipedia) через Appium

---

## Стек

- Java 17
- Maven
- TestNG
- Selenium WebDriver + WebDriverManager
- Appium Java Client (UiAutomator2)

---

## Структура проекта

- `com.tk.exam.web.pages` — Page Objects для web
- `com.tk.exam.web.tests` — web-тесты
- `com.tk.exam.mobile.pages` — Page Objects для mobile
- `com.tk.exam.mobile.tests` — mobile-тесты
- `com.tk.exam.core` / `com.tk.exam.web.core` / `com.tk.exam.mobile.core` — фабрики драйверов, ожидания, base-тесты
- `src/test/resources/config.properties` — параметры запуска

---

## Реализованные сценарии

### Web (The Internet)
- Smoke: загрузка главной страницы и навигация
- Формы: Checkboxes (изменение состояния), Dropdown (выбор значения)
- Динамика: Dynamic Loading (ожидание появления элемента)
- Диалоги: JavaScript Alerts (accept/dismiss + проверка результата)
- DataProvider: Inputs (несколько наборов данных)
- Страницы: Status Codes 200 и 404

### Mobile (Wikipedia)
- Поиск статьи и открытие результата + проверка заголовка
- Проверка наличия результатов поиска по “Java”
- Открытие статьи и несколько свайпов (проверка стабильности скролла)

---

## Требования к окружению

### Для Web
- JDK 17
- Maven 3.8+
- Chrome или Firefox

### Для Mobile
- Android Studio + Android Emulator (или реальное устройство)
- Установленное приложение Wikipedia (org.wikipedia)
- Appium Server (Appium 2)

---

## Запуск

### 1) Web-тесты
Запуск только web:
```bash
mvn -q test -Dtestng.dtd.http=true -Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml
```

Headless режим:
```bash
mvn -q test -Dtestng.dtd.http=true -Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml -Dweb.headless=true
```

### 2) Mobile-тесты (Wikipedia)

1) Запустить Android Emulator (Android Studio)  
2) Установить Wikipedia (через Play Market или APK)  
3) Запустить Appium Server локально на `http://127.0.0.1:4723`  
4) Запуск mobile suite:
```bash
mvn -q test -Dtestng.dtd.http=true -Dsurefire.suiteXmlFiles=src/test/resources/testng-mobile.xml
```

---

## Конфигурация

Параметры находятся в `src/test/resources/config.properties`.

Любой параметр можно переопределить через `-D`:
- `-Dweb.headless=true`
- `-Dmobile.platformVersion=14`
- `-Dmobile.deviceName="Pixel 7 API 34"`
- `-Dmobile.serverUrl=http://127.0.0.1:4723`

---

## Примечания

- На первом запуске Wikipedia может показать onboarding — в тестах есть попытка его пропустить.
- Если у вас другая версия Wikipedia и изменились локаторы, корректируйте их в `com.tk.exam.mobile.pages.*`.
