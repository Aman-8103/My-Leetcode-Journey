# Write your MySQL query statement below
SELECT NAME
FROM Customer
WHERE REFEREE_ID IS NULL OR REFEREE_ID != 2;