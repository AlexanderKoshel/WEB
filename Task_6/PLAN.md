Вариант 10, ресторан. База DAO/JDBC: main 419d2216898b31ae3b53d798041cd1d29010180d, Task_3/part1; schema и seed оттуда.
Java 17, Maven, Jetty 11, Thymeleaf 3.1, MySQL 8.4. Архитектура WAR: Dispatcher -> Command -> DAO -> JDBC -> MySQL -> Thymeleaf.
PowerShell из каталога задания: `$env:DB_PASSWORD="password"; docker compose up -d; mvn clean verify; mvn jetty:run`. Открыть http://localhost:8080/restaurant/app/.
Проверка: список меню и клиентов; оформить заказ из нескольких блюд, история клиента, подтверждение (выставление счета), список подтверждённых, оплата; повторная оплата не меняет данные. Новый сеанс при сохранённых cookies увеличивает счётчик. Проверить ошибку при отключённой БД.
Сборка и живой запуск не проверены в облаке: Maven, JDK-компилятор и Docker недоступны.
Лабораторная 6: таблица users, PBKDF2-HMAC-SHA256 с солью, USER при регистрации, смена ID сессии, logout, CSRF. Для существующего тома: `Get-Content sql/users.sql | docker compose exec -T mysql sh -c 'MYSQL_PWD="$MYSQL_PASSWORD" mysql -u restaurant_app restaurant'`. После регистрации администратора повысить роль только вручную SQL: UPDATE users SET role='ADMIN' WHERE login='admin'; GUEST аналогично. Не принимать роль из формы. Проверка: регистрация, дубликат, неверный пароль, успешный вход, выход.
Часть 1: страницы регистрации, входа, home, 403; фильтры добавляются в части 2.
