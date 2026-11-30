select c.customer_id, c.customer_name, o.order_id, o.amount
from customers c left join orders o
on c.customer_id = o.customer_id
union
select c.customer_id, c.customer_name, o.order_id, o.amount
from customers c right join orders o
on c.customer_id = o.customer_id;