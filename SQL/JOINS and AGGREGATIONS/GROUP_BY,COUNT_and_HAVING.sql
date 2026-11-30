select department, count(*) as number_of_employees
from employees
group by department
having count(*) > 2;