create table course
(
    id bigint not null,
    name varchar(255),
    author varchar(255),
    primary key (id)
);


insert into course (id, name, author) values (1, 'Java', 'Ranga');
insert into course (id, name, author) values (2, 'Spring', 'Ranga');
insert into course (id, name, author) values (3, 'Spring Boot', 'Ranga');
insert into course (id, name, author) values (4, 'Maven', 'Ranga');
insert into course (id, name, author) values (5, 'Docker', 'Ranga');