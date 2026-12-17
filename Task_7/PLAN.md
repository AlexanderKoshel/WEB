Вариант 10, ресторан. Сущности JPA из Task_4, схема и данные Task_3 (main 419d2216898b31ae3b53d798041cd1d29010180d). Spring Boot 3.5, Java 17, Spring Data JPA, Hibernate, Thymeleaf, MySQL.
Контроллер -> сервис -> JpaRepository -> MySQL. Транзакции на сервисе; блокировка заказа при подтверждении/оплате. DTO для просмотра вне транзакции.
PowerShell в Task_7: `$env:DB_PASSWORD="password"; docker compose up -d; mvn clean verify; mvn spring-boot:run`. URL http://localhost:8082/DemoSpring/home. Проверить меню, клиентов, оформление нескольких позиций, подтверждение, оплату, историю.
Ограничение проверки: в облаке нет Maven, javac и Docker, полноценный запуск не выполнен.
Часть 1: Spring MVC, сервисы, JPA-репозитории, Thymeleaf.
