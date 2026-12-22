create table if not exists course (
    id integer primary key,
    title varchar(255) not null,
    description varchar(255) not null,
    teacher varchar(255) not null
) as values
    (1, 'Математика', 'Матрицы и системы линейных уравнений', 'Гарипов'),
    (2, 'Java', 'Классы и интерфейсы в Java', 'Сидиков'),
    (3, 'Питон', 'Списки и словари в Python', 'Леухин');
