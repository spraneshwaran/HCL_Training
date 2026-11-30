select e.employee_name,d.department_name 
from employees e join departments d
on e.department_id = d.department_id;