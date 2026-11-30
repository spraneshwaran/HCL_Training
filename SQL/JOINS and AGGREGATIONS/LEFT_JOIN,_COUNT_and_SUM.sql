select c.customer_name,count(o.order_id) as order_count,round(coalesce(sum(o.amount),0),2) as total_spent
from customers c left join orders o
on c.customer_id=o.customer_id
group by c.customer_id,c.customer_name;