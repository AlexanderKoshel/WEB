-- Repair only demo names previously imported as latin1.
SET NAMES utf8mb4;
START TRANSACTION;

UPDATE customers AS customer
JOIN (
    SELECT 1 AS id, 'Анна Иванова' AS correct_name
    UNION ALL SELECT 2, 'Максим Ковалёв'
) AS demo ON demo.id = customer.id
SET customer.name = demo.correct_name
WHERE CAST(customer.name AS BINARY) =
      CAST(CONVERT(CONVERT(CAST(demo.correct_name AS BINARY) USING latin1) USING utf8mb4) AS BINARY);

UPDATE menu_items AS dish
JOIN (
    SELECT 1 AS id, 'Грибной суп' AS correct_name
    UNION ALL SELECT 2, 'Драники со сметаной'
    UNION ALL SELECT 3, 'Яблочный пирог'
) AS demo ON demo.id = dish.id
SET dish.name = demo.correct_name
WHERE CAST(dish.name AS BINARY) =
      CAST(CONVERT(CONVERT(CAST(demo.correct_name AS BINARY) USING latin1) USING utf8mb4) AS BINARY);

COMMIT;
