INSERT INTO t_permission (t_name)
VALUES
    ('ROLE_ADMIN'),
    ('ROLE_USER');

INSERT INTO journalists (first_name, last_name) VALUES
                                                    ('Malika', 'Adeeva'),
                                                    ('Zhaniya', 'Abuova');


INSERT INTO posts (title, content, journalist_id) VALUES
                                                      ('Первая новость дня', 'Сегодня произошло важное событие в мире технологий...', 1),
                                                      ('Интервью с экспертом', 'Мы поговорили с ведущим специалистом в области ИИ...', 1),
                                                      ('Спорт: итоги матча', 'Наша команда одержала уверенную победу со счётом 3:1', 2);