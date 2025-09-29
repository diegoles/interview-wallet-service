-- Drop the table if it exists
DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS movements;

create table accounts (
    balance numeric(38,2),
    status boolean,
    client_name varchar(255),
    id varchar(255) not null,
    number varchar(255) not null unique,
    type varchar(255),
    primary key (id)
);

create table movements (
    balance numeric(38,2),
    status boolean,
    movement_value numeric(38,2),
    date timestamp(6),
    id varchar(255) not null,
    account_number varchar(255) not null,
    movement varchar(255),
    type varchar(255),
    primary key (id)
);

-- Insert data 
INSERT INTO accounts (id, balance, status, client_name, number, type) VALUES
  ('c71f5d8e-8d4e-4d9b-b9cf-4e50a4b6d7d5', 2475.00, TRUE, 'Edgar Diaz', '478758', 'Ahorros'),
  ('dc4e2d91-8f5a-4e6d-b2cf-74a2f9bcb3e5', 200.00, TRUE, 'Erika Diaz', '225487', 'Corriente'),
  ('d8a6a6e8-9b2e-4e5f-b3cf-1a7d5d5c8e4b', 0.00, TRUE, 'Arturo Diaz', '495878', 'Ahorros'),
  ('e3b9e2e9-7f3d-4d2f-b2cf-4a9d2f6e8c5a', 1640.00, TRUE, 'Erika Diaz', '496825', 'Ahorros'),
  ('f1e2d3c4-9a2d-4d3f-b3cf-5a8d1d7e9c6b', 2000.00, TRUE, 'Edgar Diaz', '585545', 'Corriente');


-- Insert data with
--INSERT INTO movements (id, balance, status, movement_value, date, account_number, movement, type) VALUES
--  ('dfe2c86b-12f0-4d14-8d1b-d1d8a2b2a645', 2000.00, TRUE, -575.00, CURRENT_TIMESTAMP, '478758', 'Retiro de 575', 'Ahorros'),
--  ('d9f9a6b9-3cb8-4bbd-987b-1b1a3c2d9d37', 100.00, TRUE, 600.00, CURRENT_TIMESTAMP, '225487', 'Deposito de 600', 'Corriente'),
--  ('e3f3a7b3-4dbc-4b8d-9e8c-2c8b3d9e8d47', 0.00, TRUE, 150.00, CURRENT_TIMESTAMP, '495878', 'Deposito de 150', 'Ahorros'),
--  ('b1e1a2c2-2c1a-4d1d-9b2a-3c8d1e2d8b3b', 540.00, TRUE, -540.00, CURRENT_TIMESTAMP, '496825', 'Retiro de 540', 'Ahorros');

-- Inserciones para Enero 2025
INSERT INTO movements (id, balance, status, movement_value, date, account_number, movement, type) VALUES
('d9bda42b-8c02-4c60-9d5e-cf5a7e3a8d7d', 1425.00, TRUE, -575.00, '2025-01-15 10:30:00', '478758', 'Retiro de 575', 'Ahorros'),
('d0639bfa-fb16-4e58-9040-1c8a5c1e1c1b', 100.00, TRUE, 600.00, '2025-01-20 11:00:00', '225487', 'Deposito de 600', 'Corriente'),
('6d5ab6d2-c63b-4d09-b6d3-6ae2a18e5e47', 0.00, TRUE, 150.00, '2025-01-25 12:15:00', '495878', 'Deposito de 150', 'Ahorros'),
('b3c6d1b2-2a7b-4e8a-bb39-d6d5c8c1f0a1', 540.00, TRUE, -540.00, '2025-01-30 14:00:00', '496825', 'Retiro de 540', 'Ahorros'),

-- Inserciones para Febrero 2025
('3d9f233b-27b5-4878-8e6b-5b58e8e4e541', 850.00, TRUE, -200.00, '2025-02-05 09:45:00', '478758', 'Retiro de 200', 'Ahorros'),
('01fae9c2-e635-4c48-bb9a-4d53f71267c7', 700.00, TRUE, 300.00, '2025-02-12 10:30:00', '225487', 'Deposito de 300', 'Corriente'),
('f45c66e4-b6b5-4d6f-bd74-b0c72c8400de', 150.00, TRUE, -100.00, '2025-02-18 15:30:00', '495878', 'Retiro de 100', 'Ahorros'),
('d8c4b5a9-dae4-49f4-bf7e-2b8b5d4e5c77', 200.00, TRUE, 200.00, '2025-02-25 12:00:00', '496825', 'Deposito de 200', 'Ahorros'),

-- Inserciones para Marzo 2025
('c0b8e18b-72c4-4d45-bd7b-5e4e7a4b9b8a', 650.00, TRUE, -150.00, '2025-03-02 08:15:00', '478758', 'Retiro de 150', 'Ahorros'),
('7e5b76ab-1584-4f0d-b8db-32d6cce6e6eb', 1000.00, TRUE, 200.00, '2025-03-10 11:45:00', '225487', 'Deposito de 200', 'Corriente'),
('84dbf365-95d5-45d7-90b3-f1a6e4b7c5c8', 50.00, TRUE, -50.00, '2025-03-15 14:30:00', '495878', 'Retiro de 50', 'Ahorros'),
('f35d32c1-7e8d-4d41-961f-b68b26a5f3b2', 200.00, TRUE, 150.00, '2025-03-20 13:00:00', '496825', 'Deposito de 150', 'Ahorros'),

-- Inserciones para Abril 2025
('ea70c36f-81a2-4f27-a60b-e9b865c4522c', 500.00, TRUE, -300.00, '2025-04-01 09:30:00', '478758', 'Retiro de 300', 'Ahorros'),
('9f8c3e4f-c45d-4a6c-85a6-3b3b7321e7b8', 1200.00, TRUE, 400.00, '2025-04-10 10:00:00', '225487', 'Deposito de 400', 'Corriente'),
('1b6c5d8a-4d7a-4e1c-87f3-92d02d4c930a', 100.00, TRUE, -50.00, '2025-04-15 15:45:00', '495878', 'Retiro de 50', 'Ahorros'),
('f8c82729-d9c7-4a2c-94a2-1c4cb3c0b0ef', 250.00, TRUE, 100.00, '2025-04-25 13:30:00', '496825', 'Deposito de 100', 'Ahorros'),

-- Inserciones para Mayo 2025
('d3a68d6e-74f8-4a61-a34c-7b2f66b4d0dc', 250.00, TRUE, -250.00, '2025-05-05 10:00:00', '478758', 'Retiro de 250', 'Ahorros'),
('d18a7b6d-5cbf-4a40-b23a-0d1d5d4b4b3d', 1400.00, TRUE, 300.00, '2025-05-12 11:15:00', '225487', 'Deposito de 300', 'Corriente'),
('d8e0b1f6-cf07-41de-a62b-9f6a8b2b92e1', 125.00, TRUE, 75.00, '2025-05-18 14:00:00', '495878', 'Deposito de 75', 'Ahorros'),
('3d0bda8c-bb0c-4a1e-bbe1-1e5c55d9d7b8', 300.00, TRUE, -50.00, '2025-05-25 12:00:00', '496825', 'Retiro de 50', 'Ahorros'),

-- Inserciones para Junio 2025
('2e5b9f9a-1e56-49f2-b4ed-7a0f37b1de30', 525.00, TRUE, 100.00, '2025-06-01 09:15:00', '478758', 'Deposito de 100', 'Ahorros'),
('5d98b6c4-4c8b-4b1e-bae6-2f4cf5e9a5d3', 1700.00, TRUE, -400.00, '2025-06-10 10:45:00', '225487', 'Retiro de 400', 'Corriente'),
('2f9b4e43-6d4b-40f4-bb8b-92b41714e3a1', 175.00, TRUE, -25.00, '2025-06-15 14:00:00', '495878', 'Retiro de 25', 'Ahorros'),
('8d62a2e1-bd73-4d2d-a645-3b7c2f3d27a9', 300.00, TRUE, 50.00, '2025-06-20 14:30:00', '496825', 'Deposito de 50', 'Ahorros'),

-- Inserciones para Julio 2025
('1e4a2b3c-5e74-4b6a-8a7d-fc8f6d9d6e4f', 625.00, TRUE, -100.00, '2025-07-01 08:30:00', '478758', 'Retiro de 100', 'Ahorros'),
('7f5d9c8a-91c2-4b2e-85fc-3f5e4d67e9f8', 1300.00, TRUE, 200.00, '2025-07-05 09:45:00', '225487', 'Deposito de 200', 'Corriente'),
('d56a9b6c-b38d-4f98-a9d2-5d2c5c2b4a8b', 175.00, TRUE, -25.00, '2025-07-10 11:00:00', '495878', 'Retiro de 25', 'Ahorros'),
('cf8b6d5c-e3b4-4f1e-9b8f-cf4b9e5c6f78', 300.00, TRUE, 50.00, '2025-07-15 13:15:00', '496825', 'Deposito de 50', 'Ahorros'),

-- Más registros
('b5e25b7d-13a2-4e3f-8cbb-f65d5f8b6d2e', 725.00, TRUE, -250.00, '2025-01-05 10:00:00', '478758', 'Retiro de 250', 'Ahorros'),
('8d5b4c9e-df9b-4a2c-b4ef-2d7b3b6e9f2c', 800.00, TRUE, 400.00, '2025-02-15 11:15:00', '225487', 'Deposito de 400', 'Corriente'),
('5f9e8b0a-4b6a-4b5f-8e3d-7a9c7d2e8f6e', 50.00, TRUE, -50.00, '2025-03-05 14:00:00', '495878', 'Retiro de 50', 'Ahorros'),
('b3f7d9b2-c0b7-4a5f-9b8a-1e7d8e4c9f5c', 400.00, TRUE, 150.00, '2025-04-05 12:00:00', '496825', 'Deposito de 150', 'Ahorros'),
('4e5b6c7d-8a9c-4d8f-9c9b-6d8e7e3f8b8a', 650.00, TRUE, -200.00, '2025-05-05 10:30:00', '478758', 'Retiro de 200', 'Ahorros'),
('2c4b6e9d-d2e7-4d3f-9b6f-8a7d5c9e7f8c', 1200.00, TRUE, 300.00, '2025-06-05 09:30:00', '225487', 'Deposito de 300', 'Corriente'),
('8d6f8b2d-6e9c-4f1b-b5d6-cb6a9e3f7b7c', 100.00, TRUE, 50.00, '2025-07-05 14:00:00', '495878', 'Deposito de 50', 'Ahorros'),
('b8e3c7d5-5a9f-4a8b-b2c7-d4e5b6c8d9f4', 450.00, TRUE, -150.00, '2025-01-10 11:00:00', '496825', 'Retiro de 150', 'Ahorros'),
('7e6b9c8d-c4f7-4d8f-9e2b-6b5a7e3d9f6e', 550.00, TRUE, 100.00, '2025-02-20 13:00:00', '478758', 'Deposito de 100', 'Ahorros'),
('9f5c8d2e-9d8b-4a1b-bb2c-6c7e4d9e5f8a', 1400.00, TRUE, -300.00, '2025-03-15 14:30:00', '225487', 'Retiro de 300', 'Corriente'),
('7b5d8c2a-8a7e-4d6c-b6e9-3c5b6d8e9f9a', 200.00, TRUE, 150.00, '2025-04-25 10:00:00', '495878', 'Deposito de 150', 'Ahorros');
