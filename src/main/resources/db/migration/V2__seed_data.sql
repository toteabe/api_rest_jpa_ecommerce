INSERT INTO category (id, uuid, name, description)
VALUES
    (1, 'b7d29d5a-8c78-4ed2-9a29-1d7a61a46d34', 'Electronics', 'Dispositivos y accesorios electronicos.'),
    (2, '2b1d4a7a-7a2e-4a8b-9d2d-4f3b2a908c5a', 'Hogar', 'Productos para el hogar y cocina.'),
    (3, 'd8a6f7a1-5fbb-4b0d-8a01-4203a0e4f7d6', 'Deporte', 'Equipamiento y ropa deportiva.'),
    (4, '3a0d6a8e-1b1d-4b62-9f3f-49e7c9c1c12e', 'Libros', 'Lecturas y manuales tecnicos.');

INSERT INTO product (id, uuid, name, descrip, image_url, sku, price, units, category_id)
VALUES
    (1, 'c0a0e4df-9b89-4e6a-8b5e-30b65eb0de4b', 'Auriculares Bluetooth', 'Auriculares inalambricos con cancelacion de ruido.', 'https://example.com/images/auriculares.jpg', 'AUR-BT-001', 59.90, 50, 1),
    (2, '9d1f9f6d-6f7a-4e1f-9c50-6a8b8c2b6f8a', 'Teclado Mecanico', 'Teclado con switches tactiles y retroiluminacion.', 'https://example.com/images/teclado.jpg', 'TEC-MEC-002', 89.00, 25, 1),
    (3, 'b8d0b3c7-1b3b-4d1a-8a0c-0b3d2b2e4f31', 'Lampara de Mesa', 'Lampara LED regulable para escritorio.', 'https://example.com/images/lampara.jpg', 'LAM-MES-003', 24.50, 80, 2),
    (4, 'f6c1f0e1-54f0-4c90-9a3a-9d1a3e6f6f19', 'Cafetera Espresso', 'Cafetera compacta para espresso y cappuccino.', 'https://example.com/images/cafetera.jpg', 'CAF-ESP-004', 149.99, 15, 2),
    (5, '3d2e4f9b-0e2b-4d3a-9b20-7c6b5a4d2c10', 'Balon de Futbol', 'Balon oficial talla 5 para entrenamiento.', 'https://example.com/images/balon.jpg', 'BAL-FUT-005', 22.90, 120, 3),
    (6, '4f6a9d7b-2a9d-4c4a-8f1b-2c3d4e5f6a70', 'Mancuernas 5kg', 'Par de mancuernas recubiertas de neopreno.', 'https://example.com/images/mancuernas.jpg', 'MAN-5KG-006', 18.00, 60, 3),
    (7, '1d2c3b4a-5e6f-4a8b-9c0d-1e2f3a4b5c6d', 'Guia de Java', 'Libro introductorio a Java con ejemplos practicos.', 'https://example.com/images/java.jpg', 'LIB-JAV-007', 34.95, 40, 4),
    (8, '7f6e5d4c-3b2a-4f8e-9d0c-1b2a3c4d5e6f', 'Patrones de Diseno', 'Libro sobre patrones de diseno en software.', 'https://example.com/images/patrones.jpg', 'LIB-PAT-008', 42.00, 30, 4),
    (9, '0a1b2c3d-4e5f-4a6b-8c7d-8e9f0a1b2c3d', 'Mouse Ergonomico', 'Mouse vertical para uso prolongado.', 'https://example.com/images/mouse.jpg', 'MOU-ERG-009', 27.50, 70, 1),
    (10, '9e8d7c6b-5a4f-4e3d-8c2b-1a0f9e8d7c6b', 'Sarten Antiadherente', 'Sarten de 28cm con recubrimiento antiadherente.', 'https://example.com/images/sarten.jpg', 'SAR-ANT-010', 31.20, 55, 2);

INSERT INTO app_user (id, uuid, email, username, password, birth_date)
VALUES
    (1, 'f1d2c3b4-a5b6-4c7d-8e9f-0a1b2c3d4e5f', 'ana@example.com', 'ana', 'secret123', '1993-04-12'),
    (2, 'a2b3c4d5-e6f7-4a8b-9c0d-1e2f3a4b5c6d', 'luis@example.com', 'luis', 'secret123', '1988-11-02'),
    (3, 'b3c4d5e6-f7a8-4b9c-0d1e-2f3a4b5c6d7e', 'maria@example.com', 'maria', 'secret123', '1998-06-25'),
    (4, 'c4d5e6f7-a8b9-4c0d-1e2f-3a4b5c6d7e8f', 'pablo@example.com', 'pablo', 'secret123', '1990-01-17'),
    (5, 'd5e6f7a8-b9c0-4d1e-2f3a-4b5c6d7e8f9a', 'sofia@example.com', 'sofia', 'secret123', '1995-09-08');

INSERT INTO cart_item (id, uuid, quantity, created_date, modified_date, user_id, product_id)
VALUES
    (1, 'e6f7a8b9-c0d1-4e2f-3a4b-5c6d7e8f9a0b', 1, '2025-01-10 10:15:00', '2025-01-10 10:15:00', 1, 1),
    (2, 'f7a8b9c0-d1e2-4f3a-4b5c-6d7e8f9a0b1c', 2, '2025-01-11 12:30:00', '2025-01-11 12:30:00', 2, 5),
    (3, 'a8b9c0d1-e2f3-4a5b-6c7d-8e9f0a1b2c3d', 1, '2025-01-12 09:20:00', '2025-01-12 09:20:00', 3, 7),
    (4, 'b9c0d1e2-f3a4-4b5c-6d7e-8f9a0b1c2d3e', 3, '2025-01-13 18:05:00', '2025-01-13 18:05:00', 4, 3),
    (5, 'c0d1e2f3-a4b5-4c6d-7e8f-9a0b1c2d3e4f', 1, '2025-01-14 16:45:00', '2025-01-14 16:45:00', 5, 9),
    (6, 'd1e2f3a4-b5c6-4d7e-8f9a-0b1c2d3e4f5a', 2, '2025-01-15 14:10:00', '2025-01-15 14:10:00', 1, 4);

SELECT setval('category_id_seq', (SELECT MAX(id) FROM category));
SELECT setval('product_id_seq', (SELECT MAX(id) FROM product));
SELECT setval('app_user_id_seq', (SELECT MAX(id) FROM app_user));
SELECT setval('cart_item_id_seq', (SELECT MAX(id) FROM cart_item));
