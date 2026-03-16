create database exam;
       use exam;
           create table student(
               id int primary key not null ,
               name varchar(20) not null,
               major varchar(20) not null,
               date date
           );
insert into student values (1,'张三','计算机科学与技术','2001-10-10');
insert into student values (2,'李四','软件工程','2002-1-5');
select *from student;