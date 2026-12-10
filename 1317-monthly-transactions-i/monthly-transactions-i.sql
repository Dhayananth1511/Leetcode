# Write your MySQL query statement below
select date_format(trans_date,'%Y-%m') as month,
country,
count(*) as trans_count,
sum(if(state="declined",0,1)) as approved_count,
sum(amount) as trans_total_amount,
sum(if(state="declined",0,amount)) as approved_total_amount 
from transactions
group by date_format(trans_date,'%Y-%m') ,country
;