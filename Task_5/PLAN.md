Вариант 10, ресторан. База DAO/JDBC: main 419d2216898b31ae3b53d798041cd1d29010180d, Task_3/part1; schema и seed оттуда.
Java 17, Maven, Jetty 11, Thymeleaf 3.1, MySQL 8.4. Архитектура WAR: Dispatcher -> Command -> DAO -> JDBC -> MySQL -> Thymeleaf.
PowerShell из каталога задания: `$env:DB_PASSWORD="password"; docker compose up -d; mvn clean verify; mvn jetty:run`. Открыть http://localhost:8080/restaurant/app/.
Проверка: список меню и клиентов; оформить заказ из нескольких блюд, история клиента, подтверждение (выставление счета), список подтверждённых, оплата; повторная оплата не меняет данные. Новый сеанс при сохранённых cookies увеличивает счётчик. Проверить ошибку при отключённой БД.
Сборка и живой запуск не проверены в облаке: Maven, JDK-компилятор и Docker недоступны.
Часть 2: главная страница, CSS, SLF4J/Logback, обработка ошибок.
