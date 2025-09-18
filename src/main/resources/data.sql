-- Insert departments
INSERT INTO department (id, name, budget) VALUES 
(1, 'Engineering', 1000000.00),
(2, 'Sales', 800000.00),
(3, 'Marketing', 700000.00);

-- Insert employees
INSERT INTO employee (id, name, email, department_id, date_of_joining, salary, manager_id) VALUES 
(1, 'John Doe', 'john.doe@example.com', 1, '2020-01-15', 75000.00, NULL),
(2, 'Jane Smith', 'jane.smith@example.com', 1, '2019-03-10', 85000.00, 1),
(3, 'Bob Johnson', 'bob.johnson@example.com', 2, '2021-05-20', 65000.00, 1),
(4, 'Alice Brown', 'alice.brown@example.com', 3, '2018-11-05', 70000.00, 2);

-- Insert projects
INSERT INTO project (id, name, start_date, end_date, department_id) VALUES 
(1, 'CRM Development', '2022-01-01', '2022-12-31', 1),
(2, 'Sales Portal', '2022-03-15', '2022-09-30', 2),
(3, 'Marketing Campaign', '2022-06-01', '2022-11-30', 3);

-- Insert employee projects
INSERT INTO employee_project (id, employee_id, project_id, assigned_date, role) VALUES 
(1, 1, 1, '2022-01-01', 'Developer'),
(2, 2, 1, '2022-01-01', 'Team Lead'),
(3, 3, 2, '2022-03-15', 'Sales Representative'),
(4, 4, 3, '2022-06-01', 'Marketing Specialist'),
(5, 1, 2, '2022-03-15', 'Consultant');

-- Insert performance reviews
INSERT INTO performance_review (id, employee_id, review_date, score, review_comments) VALUES 
(1, 1, '2022-06-15', 4, 'Excellent performance'),
(2, 1, '2021-12-15', 3, 'Good performance'),
(3, 1, '2021-06-15', 5, 'Outstanding performance'),
(4, 2, '2022-06-15', 4, 'Very good performance'),
(5, 2, '2021-12-15', 3, 'Satisfactory performance'),
(6, 3, '2022-06-15', 2, 'Needs improvement'),
(7, 4, '2022-06-15', 5, 'Exceptional performance');