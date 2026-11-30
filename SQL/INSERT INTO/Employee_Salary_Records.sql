create table employees(
    employee_id int primary key,
    employee_name varchar(100),
    department varchar(50),
    salary decimal(10,2)
);
insert into employees values
    (301,'Meena Krishnan','HR',42000.00),
    (302,'Rahul Kumar','IT',58000.00),
    (303,'Divya Raj','Finance',51000.00);