drop database testdb;
create database testdb;
use testdb;
create table admin(
                      id int primary key auto_increment,
                      username char(8) not null ,
                      password char(8) not null
);
insert into admin(username,password) values ('aaa','111');
insert into admin(username,password) values ('bbb','222');
insert into admin(username,password) values ('ccc','333');
select * from admin;
create table student(
                        stuid int not null ,
                        name char(8) not null ,
                        sex int ,
                        major char(8)
);
insert into student values ('1001','张三',1,"软件工程");
insert into student(stuid,name) values ('1002','李四');
select * from student;
select stuid,name,sex from student;
select stuid,sex from student where stuid = '1001';
delete from student;
delete from student where stuid='1002';

-- 创建admin表
create table admin(
                      id int primary key auto_increment,
                      username char(8) not null,
                      password char(8) not null
);

-- 插入3条管理员数据（增）
insert into admin(username,password) values ('aaa','111');
insert into admin(username,password) values ('bbb','222');
insert into admin(username,password) values ('ccc','333');

-- 查询admin表所有数据（查）
select * from admin;


-- 创建student表
create table student(
                        stuid int not null,
                        name char(8) not null,
                        sex int,
                        major char(8)
);

-- 插入学生数据（增）
insert into student values ('1001','张三',1,'软件工程');
insert into student(stuid,name) values ('1002','李四');

-- 查询student表所有数据（查）
select * from student;

-- 查询student表部分列（查）
select stuid,name,sex from student;

-- 条件查询student表（查）
select stuid,sex from student where stuid = '1001';

-- 删除student表所有数据（删）
delete from student;

-- 删除指定stuid的学生数据（删）
delete from student where stuid='1002';
update student set sex = 0 where stuid = '1001';
update student set stuid = '1003',name = '刘亚男',sex = 0,major = '大数据' where stuid = '1002';