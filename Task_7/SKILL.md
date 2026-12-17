# lab7_3: ресторан, вариант 10

Вариант 10, ресторан. Сущности JPA из Task_4, схема и данные Task_3 (main 419d2216898b31ae3b53d798041cd1d29010180d). Spring Boot 3.5, Java 17, Spring Data JPA, Hibernate, Thymeleaf, MySQL.
Контроллер -> сервис -> JpaRepository -> MySQL. Транзакции на сервисе; блокировка заказа при подтверждении/оплате. DTO для просмотра вне транзакции.
PowerShell в Task_7: `$env:DB_PASSWORD="password"; docker compose up -d; mvn clean verify; mvn spring-boot:run`. URL http://localhost:8082/DemoSpring/home. Проверить меню, клиентов, оформление нескольких позиций, подтверждение, оплату, историю.
Ограничение проверки: в облаке нет Maven, javac и Docker, полноценный запуск не выполнен.
Часть 3: REST CRUD /api/menu, CORS 4200, bearer JWT Google с проверкой подписи, issuer, expiration и audience. Spring MVC уже используется, поэтому servlet SecurityFilterChain вместо несовместимого реактивного WebFlux SecurityWebFilterChain; зависимость WebFlux добавлена, MVC остаётся активным. HTML страницы кроме home требуют аутентификации JWT; исходники частей 1/2 сохранены. Angular использует API; обычная навигация браузера без bearer не открывает защищённые HTML страницы.
Angular перенесён из lab2_2 00281d75748735983e80fd8d9f632b3320942d72, MenuService обращается к REST вместо mock. Google Identity Services выдаёт ID JWT без размещения client_secret в браузере (отступление от образца angular-auth-oidc-client/authorization code; Google требует секрет для web code exchange, не публикуем его). Для учебной схемы ID JWT используется как bearer по методичке. Все Google-аккаунты с токеном нужной аудитории имеют доступ к CRUD в данном учебном приложении.
Создать OAuth Web client в Google Cloud, Authorized JavaScript origins http://localhost:4200. В PowerShell задать $env:GOOGLE_CLIENT_ID="ваш client id"; запустить сервер. В angular-menu: npm ci; npm run build; npm start. Открыть http://localhost:4200, ввести тот же ID, нажать кнопку входа Google. Проверить GET без токена -> 401, после входа список, создание/изменение/удаление нового блюда, запрет удаления блюда в заказе -> 409. OAuth live требует пользовательский ID; проверить без него нельзя. npm зависимости не установлены в облаке.

## Файлы

### ФАЙЛ: `.gitignore`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта .gitignore.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `PLAN.md`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта PLAN.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/.gitignore`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта .gitignore.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/angular.json`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта angular.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация/lock-файл, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/package-lock.json`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта package-lock.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация/lock-файл, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/package.json`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта package.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация/lock-файл, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/src/app/Menu/menu-center.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта menu-center.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Component } from '@angular/core'; { RouterLink, RouterOutlet } from '@angular/router'

### ФАЙЛ: `angular-menu/src/app/Menu/menu-details.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта menu-details.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. find, get, params

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { DecimalPipe } from '@angular/common'; { Component, computed, inject } from '@angular/core'; { toSignal } from '@angular/core/rxjs-interop'; { ActivatedRoute } from '@angular/router'; { MenuService } from './services/menu.service'

### ФАЙЛ: `angular-menu/src/app/Menu/menu-editor.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта menu-editor.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. dishes, find, isFinite, remove, resetForm, save, selectDish, trim

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Component, inject } from '@angular/core'; { FormsModule, NgForm } from '@angular/forms'; { MenuService } from './services/menu.service'

### ФАЙЛ: `angular-menu/src/app/Menu/menu-list.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта menu-list.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Component, inject } from '@angular/core'; { RouterLink } from '@angular/router'; { MenuService } from './services/menu.service'

### ФАЙЛ: `angular-menu/src/app/Menu/menu.routes.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта menu.routes.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Routes } from '@angular/router'; { MenuCenter } from './menu-center'; { MenuDetails } from './menu-details'; { MenuEditor } from './menu-editor'; { MenuList } from './menu-list'

### ФАЙЛ: `angular-menu/src/app/Menu/menu.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта menu.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/src/app/Menu/services/menu.service.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта menu.service.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. asReadonly, delete, dishes, find, headers, load, set, token

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Injectable, inject, signal } from '@angular/core'; { HttpClient, HttpHeaders } from '@angular/common/http'; { firstValueFrom } from 'rxjs'; { Menu } from '../menu'; { AuthService } from '../../auth.service'

### ФАЙЛ: `angular-menu/src/app/app.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы app.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/src/app/app.routes.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта app.routes.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Routes } from '@angular/router'; { menuRoutes } from './Menu/menu.routes'

### ФАЙЛ: `angular-menu/src/app/app.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта app.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. catch, clear, load, login, logout, set, token

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Component, inject, signal, effect } from '@angular/core'; { RouterOutlet } from '@angular/router'; { FormsModule } from '@angular/forms'; { AuthService } from './auth.service'; { MenuService } from './Menu/services/menu.service'

### ФАЙЛ: `angular-menu/src/app/auth.service.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта auth.service.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. disableAutoSelect, initialize, renderButton, set, trim

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { Injectable, signal } from '@angular/core'

### ФАЙЛ: `angular-menu/src/index.html`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Шаблон страницы index.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Thymeleaf: выражения th:text, th:href, th:action, th:each, th:if (если присутствуют). 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `angular-menu/src/main.ts`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта main.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** TypeScript и Angular, см. вызовы ниже. catch

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** { provideHttpClient } from '@angular/common/http'; { bootstrapApplication } from '@angular/platform-browser'; { provideRouter } from '@angular/router'; { App } from './app/app'; { routes } from './app/app.routes'

### ФАЙЛ: `angular-menu/tsconfig.json`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта tsconfig.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация/lock-файл, вызовов нет. 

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

### ФАЙЛ: `src/main/java/restaurant/config/SecurityConfig.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта SecurityConfig.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. Order, anyRequest, authenticated, authorizeHttpRequests, build, contains, cors, createDefaultWithIssuer, csrf, denyAll, disable, isBlank, jwt, oauth2ResourceServer, of, permitAll, registerCorsConfiguration, requestMatchers, securityMatcher, sessionCreationPolicy, sessionManagement, setAllowedHeaders, setAllowedMethods, setAllowedOrigins, setJwtValidator, withDefaults, withJwkSetUri

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.beans.factory.annotation.Value;import org.springframework.context.annotation.*;import org.springframework.security.config.annotation.web.builders.HttpSecurity;import org.springframework.security.config.Customizer;import org.springframework.security.web.SecurityFilterChain; org.springframework.security.oauth2.jwt.*;import org.springframework.security.oauth2.core.*;import org.springframework.web.cors.*;import java.util.List

### ФАЙЛ: `src/main/java/restaurant/controllers/CatalogController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: CatalogController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. addAttribute, by, customers, getContent, max, menu, min, of

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import restaurant.services.CatalogService

### ФАЙЛ: `src/main/java/restaurant/controllers/MenuRestController.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Контроллер команды HTTP: MenuRestController.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. apiMenu, delete, description, price, save

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.web.bind.annotation.*;import org.springframework.http.*;import org.springframework.dao.DataIntegrityViolationException;import restaurant.services.CatalogService;import java.math.BigDecimal;import java.util.List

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

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. BigDecimal, ResponseStatusException, by, compareTo, deleteById, existsById, findAll, findById, flush, id, isBlank, length, map, name, orElseThrow, price, saveAndFlush, scale, signum, stream, toList, toString, trim, update

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.stereotype.Service;import org.springframework.data.domain.*;import restaurant.repositories.*;import restaurant.entity.*;import java.util.List

### ФАЙЛ: `src/main/java/restaurant/services/OrderService.java`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта OrderService.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Java; конкретные вызовы перечислены ниже по исходному коду. anyMatch, confirm, confirmedAt, createdAt, customer, findByConfirmedAtIsNotNull, findByCustomer_Id, findById, forEach, id, invoice, isEmpty, items, lockById, map, menuItem, multiply, name, now, orElse, orElseThrow, paidAt, pay, price, quantity, reduce, save, saveAndFlush, stream, toList, unitPrice, valueOf, values

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional; restaurant.repositories.*;import restaurant.entity.*;import java.util.*;import java.time.LocalDateTime;import java.math.BigDecimal

### ФАЙЛ: `src/main/resources/application.properties`

**КАКИЕ ФУНКЦИИ ВЫПОЛНЯЕТ:** Компонент проекта application.

**КАКИЕ ИСПОЛЬЗУЕТ МЕТОДЫ БИБЛИОТЕКИ:** Конфигурация, вызовов нет. 

**ЗАВИСИМОСТИ И ВЗАИМОДЕЙСТВИЯ С ДРУГИМИ ФАЙЛАМИ:** Используется в качестве ресурса/конфигурации соответствующего модуля; порядок запуска в PLAN.md.

### ФАЙЛ: `src/main/resources/application.yml`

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
