select department, round(avg(salary),2) as average_salary
from employees
group by department
having avg(salary) > 60000;