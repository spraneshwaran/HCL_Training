select * from products
where category in ('Electronics', 'Accessories','Computer') and price between 2000 and 50000 and (product_name like 'Smart%' or product_name like 'Pro%');