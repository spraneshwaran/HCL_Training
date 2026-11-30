create table Courses(
    course_id int,
    course_name varchar(100),
    duration_months int,
    course_fee decimal(10,2)
);

Insert into courses values
	(101,'Python Programming',6,25000.00),
    (102,'Data Science',8,35000.00),
    (103,'Machine Learning',10,45000.00);