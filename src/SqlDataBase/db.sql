create database dbstudent;
use dbstudent;
create table student(
    id int primary key auto_increment,
    name varchar(20),
    age int not null
    );
insert into student(name,age) values ('张三',19),('李四',20),('王四',22),('汪诗诗',21);
select * from student;
use dbstudent;

truncate table student;

insert into student(name,age) values ('张三',19),
                                     ('李四',20),
                                     ('王四',22),
                                     ('汪诗诗',21);
create table user(

)