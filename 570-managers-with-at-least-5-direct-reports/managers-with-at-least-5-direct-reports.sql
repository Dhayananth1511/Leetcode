-- SELECT name 
-- FROM Employee 
-- WHERE id IN (
--     SELECT managerId 
--     FROM Employee 
--     GROUP BY managerId 
--     HAVING COUNT(id) >= 5
-- );

select e2.name
from Employee e1 join employee e2
on e1.managerId = e2.id
group by e1.managerId
having count(e1.managerId)>=5;
