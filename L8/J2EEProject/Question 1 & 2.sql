CREATE TABLE student 
(
student_id int primary key,
name varchar(50) not null,
dept_name varchar(50) not null,
year int not null,
semester int not null
);

CREATE TABLE book 
(
book_id int primary key,
title varchar(50) not null,
category varchar(50) not null,
author varchar(50) not null
);

CREATE TABLE issue 
(
student_id int references student(student_id),
book_id int references book(book_id),
issue_date date not null,

return_date date
);

INSERT INTO student VALUES ('1', 'sony', 'CSE', '2018', '1');
INSERT INTO student VALUES ('2', 'tina', 'ME', '2018', '1');
INSERT INTO student VALUES ('3', 'sam', 'EE', '2018', '1');
INSERT INTO student VALUES ('4', 'ellen', 'sCSE', '2018', '1');

INSERT INTO book VALUES ('1', 'Harry_potter', 'Fun', 'J_K_rolling');
INSERT INTO book VALUES ('2', 'DBMS', 'Education', 'Author2');
INSERT INTO book VALUES ('3', 'Intelligent_Investor', 'Education', 'Author2');
INSERT INTO book VALUES ('4', 'Magzin', 'Entertainment', 'Author3');

INSERT INTO issue VALUES ('1', '1', '2018-03-15', '2018-04-17');
INSERT INTO issue VALUES ('1', '2', '2018-03-15', '2018-04-17');
INSERT INTO issue VALUES ('2', '1', '2018-03-15', '2018-04-17');
INSERT INTO issue VALUES ('2', '2', '2018-03-15', '2018-04-17');
INSERT INTO issue VALUES ('3', '2', '2018-03-15', '2018-04-17');
INSERT INTO issue VALUES ('4', '2', '2018-03-15', '2018-04-17');