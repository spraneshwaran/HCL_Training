select d.department_name,round(sum(s.amount),2) as total_sales
from departments d join employees e 
    on e.department_id = d.department_id 
join sales s
    on e.employee_id =s.employee_id
group by d.department_name,d.department_id
having sum(s.amount) > 50000;