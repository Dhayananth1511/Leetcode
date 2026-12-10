# Write your MySQL query statement below

-- SELECT (
--     SELECT DISTINCT salary 
--     FROM Employee 
--     ORDER BY salary DESC 
--     LIMIT 1 OFFSET 1
-- ) AS SecondHighestSalary

select max(salary) as SecondHighestSalary
from employee 
where salary < (select max(Distinct salary) from employee);
