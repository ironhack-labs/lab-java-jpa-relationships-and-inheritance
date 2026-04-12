-----1
SELECT name,
       RANK() OVER (ORDER BY salary DESC)
FROM employee;

------2
WITH high_salary AS (
    SELECT * FROM employee WHERE salary > 5000
)
SELECT * FROM high_salary;

-------3
SELECT JSON_EXTRACT(data, '$.name')
FROM users;

-------------------Native SQL is preferred when we need better performance, complex queries, and database-specific functionality, while JPQL is better for simple object-based queries.