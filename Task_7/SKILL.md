# lab7_2: ресторан, вариант 10

Вариант 10, ресторан. Сущности JPA из Task_4, схема и данные Task_3 (main 419d2216898b31ae3b53d798041cd1d29010180d). Spring Boot 3.5, Java 17, Spring Data JPA, Hibernate, Thymeleaf, MySQL.
Контроллер -> сервис -> JpaRepository -> MySQL. Транзакции на сервисе; блокировка заказа при подтверждении/оплате. DTO для просмотра вне транзакции.
PowerShell в Task_7: `$env:DB_PASSWORD="password"; docker compose up -d; mvn clean verify; mvn spring-boot:run`. URL http://localhost:8082/DemoSpring/home. Проверить меню, клиентов, оформление нескольких позиций, подтверждение, оплату, историю.
Ограничение проверки: в облаке нет Maven, javac и Docker, полноценный запуск не выполнен.
Часть 2: фильтр @Slf4j @Component @Order(1), сортировка и пагинация списков, SessionLocaleResolver, сообщения ru/en/de. Проверка: /menu?page=0&size=2, следующая страница; /home?lang=en или de, переход на другие страницы; журнал HTTP.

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

### ФАЙЛ: `src/main/java/restaurant/RestaurantApplication.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта RestaurantApplication.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. run

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.boot.SpringApplication; org.springframework.boot.autoconfigure.SpringBootApplication

### ФАЙЛ: `src/main/java/restaurant/config/LocaleConfig.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта LocaleConfig.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. addInterceptor, forLanguageTag, setDefaultLocale, setParamName

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.context.annotation.*;import org.springframework.web.servlet.config.annotation.*;import org.springframework.web.servlet.i18n.*;import java.util.Locale

### ФАЙЛ: `src/main/java/restaurant/controllers/CatalogController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: CatalogController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. addAttribute, by, customers, getContent, max, menu, min, of

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import restaurant.services.CatalogService

### ФАЙЛ: `src/main/java/restaurant/controllers/OrderController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: OrderController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. addAttribute, by, confirm, confirmed, customers, forEach, getContent, history, isBlank, max, menu, min, of, parseInt, pay, place, put, startsWith, substring

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import restaurant.services.*;import java.util.*

### ФАЙЛ: `src/main/java/restaurant/entity/Customer.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Модель/сущность: Customer.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.persistence.Column; jakarta.persistence.Entity; jakarta.persistence.GeneratedValue; jakarta.persistence.GenerationType; jakarta.persistence.Id; jakarta.persistence.NamedQuery; jakarta.persistence.Table

### ФАЙЛ: `src/main/java/restaurant/entity/Invoice.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Модель/сущность: Invoice.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.persistence.Column; jakarta.persistence.Entity; jakarta.persistence.Id; jakarta.persistence.JoinColumn; jakarta.persistence.MapsId; jakarta.persistence.NamedQuery; jakarta.persistence.OneToOne; jakarta.persistence.Table; java.time.LocalDateTime

### ФАЙЛ: `src/main/java/restaurant/entity/MenuItem.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Модель/сущность: MenuItem.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.persistence.Column; jakarta.persistence.Entity; jakarta.persistence.GeneratedValue; jakarta.persistence.GenerationType; jakarta.persistence.Id; jakarta.persistence.NamedQuery; jakarta.persistence.Table; java.math.BigDecimal

### ФАЙЛ: `src/main/java/restaurant/entity/OrderItem.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Модель/сущность: OrderItem.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. id, price

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.persistence.Column; jakarta.persistence.EmbeddedId; jakarta.persistence.Entity; jakarta.persistence.JoinColumn; jakarta.persistence.ManyToOne; jakarta.persistence.MapsId; jakarta.persistence.Table; java.math.BigDecimal

### ФАЙЛ: `src/main/java/restaurant/entity/OrderItemId.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Модель/сущность: OrderItemId.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. hash

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.persistence.Column; jakarta.persistence.Embeddable; java.io.Serializable; java.util.Objects

### ФАЙЛ: `src/main/java/restaurant/entity/RestaurantOrder.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Модель/сущность: RestaurantOrder.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** jakarta.persistence.Column; jakarta.persistence.Entity; jakarta.persistence.GeneratedValue; jakarta.persistence.GenerationType; jakarta.persistence.Id; jakarta.persistence.JoinColumn; jakarta.persistence.ManyToOne; jakarta.persistence.NamedQueries; jakarta.persistence.NamedQuery; jakarta.persistence.OneToMany; jakarta.persistence.OneToOne; jakarta.persistence.Table; java.time.LocalDateTime; java.util.ArrayList; java.util.List

### ФАЙЛ: `src/main/java/restaurant/filters/LoggingFilter.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Фильтр обработки запроса: LoggingFilter.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. doFilter, getMethod, getRequestURI, getStatus, info

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** lombok.extern.slf4j.Slf4j; org.springframework.stereotype.Component;import org.springframework.core.annotation.Order; jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException

### ФАЙЛ: `src/main/java/restaurant/repositories/CustomerRepository.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Слой доступа к данным: CustomerRepository.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.entity.*; org.springframework.data.jpa.repository.JpaRepository

### ФАЙЛ: `src/main/java/restaurant/repositories/InvoiceRepository.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Слой доступа к данным: InvoiceRepository.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.entity.*; org.springframework.data.jpa.repository.JpaRepository

### ФАЙЛ: `src/main/java/restaurant/repositories/MenuItemRepository.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Слой доступа к данным: MenuItemRepository.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.entity.*; org.springframework.data.jpa.repository.JpaRepository

### ФАЙЛ: `src/main/java/restaurant/repositories/OrderItemRepository.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Слой доступа к данным: OrderItemRepository.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.entity.*; org.springframework.data.jpa.repository.JpaRepository

### ФАЙЛ: `src/main/java/restaurant/repositories/RestaurantOrderRepository.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Слой доступа к данным: RestaurantOrderRepository.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. Lock, Param, Query

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** restaurant.entity.*; org.springframework.data.jpa.repository.JpaRepository

### ФАЙЛ: `src/main/java/restaurant/services/CatalogService.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта CatalogService.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. by, findAll

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.stereotype.Service;import org.springframework.data.domain.*;import restaurant.repositories.*;import restaurant.entity.*;import java.util.List

### ФАЙЛ: `src/main/java/restaurant/services/OrderService.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта OrderService.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. anyMatch, confirm, confirmedAt, createdAt, customer, findByConfirmedAtIsNotNull, findByCustomer_Id, findById, forEach, id, invoice, isEmpty, items, lockById, map, menuItem, multiply, name, now, orElse, orElseThrow, paidAt, pay, price, quantity, reduce, save, saveAndFlush, stream, toList, unitPrice, valueOf, values

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional; restaurant.repositories.*;import restaurant.entity.*;import java.util.*;import java.time.LocalDateTime;import java.math.BigDecimal

### ФАЙЛ: `src/main/resources/application.properties`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта application.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/messages.properties`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта messages.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/messages_de.properties`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта messages_de.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/messages_en.properties`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта messages_en.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/static/style.css`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта style.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** CSS, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/templates/confirmed.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы confirmed.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/templates/customers.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы customers.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/templates/home.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы home.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/templates/menu.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы menu.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/templates/orders.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы orders.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/templates/place.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы place.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `SKILL.md`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Описание проекта.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Нет.

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** PLAN.md и исходники.

Сборка создаёт target/, Angular — node_modules/ и dist/; в Git не включаются.
