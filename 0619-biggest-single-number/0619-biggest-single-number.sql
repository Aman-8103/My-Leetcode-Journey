# Write your MySQL query statement below
WITH singles AS (
    SELECT NUM
    FROM MyNumbers
    GROUP BY NUM
    HAVING COUNT(NUM) = 1
)
SELECT MAX(num) AS num
FROM singles;