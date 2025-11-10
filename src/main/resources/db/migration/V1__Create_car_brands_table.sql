CREATE TABLE car_brands (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    hq_location VARCHAR(255),
    chairman VARCHAR(255)
);