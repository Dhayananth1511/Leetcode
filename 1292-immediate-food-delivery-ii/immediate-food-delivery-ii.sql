# Write your MySQL query statement below
select round(sum(min(order_date) =min(customer_pref_delivery_date))over()*100/count(*)over(),2) as immediate_percentage
from Delivery
group by customer_id 
limit 1;