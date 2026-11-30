select employee_name,department, salary from employees
where department in ('IT','Finance') and salary between 50000 and 80000;