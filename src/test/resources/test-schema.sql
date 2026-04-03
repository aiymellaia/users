DROP TABLE IF EXISTS PEOPLE;
CREATE TABLE PEOPLE (
    id UUID DEFAULT random_uuid() PRIMARY KEY,
    email VARCHAR(255),
    name VARCHAR(255),
    gravatar_url VARCHAR(255), -- Добавь эту строку
    password VARCHAR(255),
    user_role VARCHAR(1000),   -- Оставляем VARCHAR для совместимости с H2
    active BOOLEAN
);