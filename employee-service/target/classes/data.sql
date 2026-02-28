
INSERT INTO app_user (id, username, password, role) VALUES
(1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Yrpy', 'ROLE_ADMIN'),
(2, 'user',  '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Yrpy', 'ROLE_USER');
-- Password para ambos: "password123"


INSERT INTO employee (id, first_name, last_name, email, position, department_id) VALUES
(1, 'Ana',    'García',   'ana.garcia@rrhh.com',   'Gerente RRHH',        1),
(2, 'Carlos', 'López',    'carlos.lopez@rrhh.com', 'Desarrollador Sr.',   2),
(3, 'María',  'Martínez', 'maria.m@rrhh.com',      'Analista Financiero', 3),
(4, 'Jorge',  'Sánchez',  'jorge.s@rrhh.com',      'Diseñador UX',        4),
(5, 'Laura',  'Torres',   'laura.t@rrhh.com',      'Desarrollador Jr.',   2);
