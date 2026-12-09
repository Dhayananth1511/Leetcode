# Write your MySQL query statement below
select * from Cinema where 
-- id%2=1 
Mod(id,2) and description != "boring"
order by rating desc;