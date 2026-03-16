drop database student;
create database student;
use student;
create table studentlog(
                           stuid char(8),
                           password char(20)
);

create table studentinfo(
                            stuid char(8),
                            name char(8),
                            class char(6),
                            sex int,
                            major char(12)
);

insert into studentlog values ('1001','111');
insert into studentlog values ('1002','222');

select * from studentlog;

insert into studentinfo values ('1001','张三','240311',1,'软件工程');
insert into studentinfo values ('1002','李四','240321',0,'计算机科学与技术');

select * from studentinfo;
