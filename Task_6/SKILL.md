# lab6_2: ресторан, вариант 10

Вариант 10, ресторан. База DAO/JDBC: main 419d2216898b31ae3b53d798041cd1d29010180d, Task_3/part1; schema и seed оттуда.
Java 17, Maven, Jetty 11, Thymeleaf 3.1, MySQL 8.4. Архитектура WAR: Dispatcher -> Command -> DAO -> JDBC -> MySQL -> Thymeleaf.
PowerShell из каталога задания: `$env:DB_PASSWORD="password"; docker compose up -d; mvn clean verify; mvn jetty:run`. Открыть http://localhost:8080/restaurant/app/.
Проверка: список меню и клиентов; оформить заказ из нескольких блюд, история клиента, подтверждение (выставление счета), список подтверждённых, оплата; повторная оплата не меняет данные. Новый сеанс при сохранённых cookies увеличивает счётчик. Проверить ошибку при отключённой БД.
Сборка и живой запуск не проверены в облаке: Maven, JDK-компилятор и Docker недоступны.
Лабораторная 6: таблица users, PBKDF2-HMAC-SHA256 с солью, USER при регистрации, смена ID сессии, logout, CSRF. Для существующего тома: `Get-Content sql/users.sql | docker compose exec -T mysql sh -c 'MYSQL_PWD="$MYSQL_PASSWORD" mysql -u restaurant_app restaurant'`. После регистрации администратора повысить роль только вручную SQL: UPDATE users SET role='ADMIN' WHERE login='admin'; GUEST аналогично. Не принимать роль из формы. Проверка: регистрация, дубликат, неверный пароль, успешный вход, выход.
Часть 2: фильтры в web.xml по порядку. GUEST: главная, меню, вход/регистрация; USER: заказ, история, оплата; ADMIN: все операции, включая клиентов и подтверждение. Учебная модель: USER — оператор заказов, выбирает клиента из справочника; персональная принадлежность заказов аккаунтам не предусмотрена. Проверить редирект на login без сессии, 403 для USER при /confirm, доступ ADMIN. В журнале запросы, регистрация, вход, выход, запреты и исключения.

## Файлы

### ФАЙЛ: `.gitignore`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта .gitignore.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `PLAN.md`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта PLAN.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `compose.yaml`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта compose.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `pom.xml`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта pom.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Декларативная конфигурация XML, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `sql/repair-seed-encoding.sql`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта repair-seed-encoding.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** SQL: DDL/DML, выполняемые MySQL. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `sql/schema.sql`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта schema.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** SQL: DDL/DML, выполняемые MySQL. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `sql/seed.sql`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта seed.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** SQL: DDL/DML, выполняемые MySQL. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `sql/users.sql`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта users.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** SQL: DDL/DML, выполняемые MySQL. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/java/restaurant/auth/Passwords.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта Passwords.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. clearPassword, decode, encodeToString, generateSecret, getDecoder, getEncoded, getEncoder, getInstance, isEqual, nextBytes, split, toCharArray

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** java.security.*; javax.crypto.SecretKeyFactory; javax.crypto.spec.PBEKeySpec; java.util.Base64

### ФАЙЛ: `src/main/java/restaurant/auth/UserDao.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта UserDao.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. borrow, connection, executeQuery, executeUpdate, getLong, getString, hash, length, matches, next, prepareStatement, setString

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.db.ConnectionProvider; java.sql.*

### ФАЙЛ: `src/main/java/restaurant/dao/CatalogDao.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Слой доступа к данным: CatalogDao.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. add, borrow, connection, executeQuery, getBigDecimal, getInt, getLogger, getString, info, next, prepareStatement

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.db.ConnectionProvider; java.math.BigDecimal; java.sql.SQLException; java.util.ArrayList; java.util.List

### ФАЙЛ: `src/main/java/restaurant/dao/OrderDao.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Слой доступа к данным: OrderDao.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. Line, add, addSuppressed, borrow, commit, connection, entrySet, executeQuery, executeUpdate, getBigDecimal, getGeneratedKeys, getInt, getKey, getLogger, getLong, getString, getTimestamp, getValue, id, info, isEmpty, lines, next, prepareStatement, rollback, run, setAutoCommit, setInt, setLong

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.db.ConnectionProvider; restaurant.model.Order; java.sql.Connection; java.sql.ResultSet; java.sql.SQLException; java.sql.Statement; java.util.ArrayList; java.util.List; java.util.Map

### ФАЙЛ: `src/main/java/restaurant/db/ConnectionProvider.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта ConnectionProvider.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. close

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** java.sql.Connection; java.sql.SQLException

### ФАЙЛ: `src/main/java/restaurant/db/DatabaseConfig.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта DatabaseConfig.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. getOrDefault, getProperty, getResourceAsStream, getenv, load

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** java.io.IOException; java.util.Properties

### ФАЙЛ: `src/main/java/restaurant/db/JdbcConnector.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта JdbcConnector.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. closing, getConnection, getLogger, info, password, url, user

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** java.sql.DriverManager; java.sql.SQLException

### ФАЙЛ: `src/main/java/restaurant/model/Order.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Модель/сущность: Order.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. map, multiply, quantity, reduce, stream, unitPrice, valueOf

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** java.math.BigDecimal; java.sql.Timestamp; java.util.List

### ФАЙЛ: `src/main/java/restaurant/web/Command.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта Command.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/Dispatcher.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта Dispatcher.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. UserDao, addCookie, buildApplication, buildExchange, equals, error, execute, get, getAttribute, getContextPath, getCookies, getLogger, getMethod, getName, getParameter, getPathInfo, getSession, getValue, getWriter, info, isSecure, load, max, min, now, parse, parseInt, process, put, randomUUID, setAttribute, setCacheable, setCharacterEncoding, setContentType, setHttpOnly, setMaxAge, setPath, setPrefix, setSecure, setStatus, setSuffix, setTemplateResolver, setVariable, toString

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.servlet.*; jakarta.servlet.http.*; org.thymeleaf.*; org.thymeleaf.context.WebContext; org.thymeleaf.templateresolver.WebApplicationTemplateResolver; org.thymeleaf.web.servlet.JakartaServletWebApplication; restaurant.dao.*; restaurant.db.*; restaurant.web.controller.*; java.util.*; java.io.IOException; java.time.Instant; org.slf4j.*

### ФАЙЛ: `src/main/java/restaurant/web/controller/ConfirmController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: ConfirmController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. confirm, getParameter, parseLong, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command; restaurant.dao.*; jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/controller/ConfirmedController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: ConfirmedController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. confirmedOrders, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command; restaurant.dao.*; jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/controller/CustomersController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: CustomersController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. customers, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command; restaurant.dao.*; jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/controller/LoginController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: LoginController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. authenticate, changeSessionId, equals, getContextPath, getLogger, getMethod, getParameter, getSession, info, login, sendRedirect, setAttribute, setStatus, setVariable, warn

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command;import restaurant.auth.UserDao; jakarta.servlet.http.*;import org.thymeleaf.context.WebContext;import org.slf4j.*

### ФАЙЛ: `src/main/java/restaurant/web/controller/LogoutController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: LogoutController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. getContextPath, getLogger, getSession, info, invalidate, sendRedirect

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command;import jakarta.servlet.http.*;import org.thymeleaf.context.WebContext;import org.slf4j.*

### ФАЙЛ: `src/main/java/restaurant/web/controller/MenuController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: MenuController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. menu, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command; restaurant.dao.*; jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/controller/OrdersController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: OrdersController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. customerOrders, customers, getParameter, parseInt, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command; restaurant.dao.*; jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/controller/PayController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: PayController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. getParameter, parseLong, pay, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command; restaurant.dao.*; jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/controller/PlaceController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: PlaceController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. customers, equals, getMethod, getParameter, id, isBlank, menu, parseInt, place, put, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command; restaurant.dao.*; jakarta.servlet.http.*; org.thymeleaf.context.WebContext

### ФАЙЛ: `src/main/java/restaurant/web/controller/RegisterController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: RegisterController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. equals, getContextPath, getLogger, getMethod, getParameter, info, register, sendRedirect, setVariable

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.web.Command;import restaurant.auth.UserDao; jakarta.servlet.http.*;import org.thymeleaf.context.WebContext;import org.slf4j.*

### ФАЙЛ: `src/main/java/restaurant/web/filter/AuthenticationFilter.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Фильтр обработки запроса: AuthenticationFilter.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. contains, doFilter, getAttribute, getContextPath, getPathInfo, getSession, of, sendRedirect

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import java.util.Set

### ФАЙЛ: `src/main/java/restaurant/web/filter/AuthorizationFilter.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Фильтр обработки запроса: AuthorizationFilter.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. contains, doFilter, equals, getAttribute, getContextPath, getLogger, getPathInfo, getSession, of, role, sendRedirect, warn

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import java.util.Set;import restaurant.auth.UserDao.User;import org.slf4j.*

### ФАЙЛ: `src/main/java/restaurant/web/filter/CharacterEncodingFilter.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Фильтр обработки запроса: CharacterEncodingFilter.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. doFilter, setCharacterEncoding

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.servlet.*;import java.io.IOException

### ФАЙЛ: `src/main/java/restaurant/web/filter/LoggingFilter.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Фильтр обработки запроса: LoggingFilter.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. doFilter, getAttribute, getLogger, getMethod, getRemoteAddr, getRequestURI, getSession, info, login, now

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import org.slf4j.*;import restaurant.auth.UserDao.User

### ФАЙЛ: `src/main/resources/database.properties`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта database.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/logback.xml`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта logback.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Декларативная конфигурация XML, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/403.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы 403.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/confirmed.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы confirmed.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/customers.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы customers.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/error.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы error.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/home.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы home.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/login.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы login.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/menu.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы menu.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/orders.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы orders.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/place.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы place.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/register.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы register.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/templates/result.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы result.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/WEB-INF/web.xml`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта web.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Декларативная конфигурация XML, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/webapp/style.css`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта style.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** CSS, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `SKILL.md`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Описание проекта.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Нет.

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** PLAN.md и исходники.

Сборка создаёт target/, Angular — node_modules/ и dist/; в Git не включаются.
