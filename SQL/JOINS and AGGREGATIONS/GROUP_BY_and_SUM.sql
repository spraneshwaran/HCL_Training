select product_name, round(sum(amount),2) as total_amount
from sales
group by product_name;