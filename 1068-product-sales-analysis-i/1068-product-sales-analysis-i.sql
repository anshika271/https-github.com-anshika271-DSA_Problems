# Write your MySQL query statement below
select product_name, price, year
from sales as s
inner join product as p
on s.product_id=p.product_id;