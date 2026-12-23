create table if not exists course (
    id serial primary key,
    title varchar(255) not null,
    description varchar(255) not null,
    teacher varchar(255) not null
);
