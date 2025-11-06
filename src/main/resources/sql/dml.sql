INSERT INTO alumno (id_alumno, nombre, email)
VALUES (1, 'Laura Pérez', 'laura@centroeducativo.es'),
       (2, 'Carlos Ruiz', 'carlos@centroeducativo.es'),
       (3, 'Ana Torres', 'ana@centroeducativo.es');
INSERT INTO modulo (id_modulo, nombre, horas)
VALUES (1, 'Programación', 120),
       (2, 'Bases de Datos', 100),
       (3, 'Entornos de Desarrollo', 90);
INSERT INTO matricula (id_alumno, id_modulo, fecha)
VALUES (1, 1, '2025-10-01'),
       (1, 2, '2025-10-02'),
       (2, 3, '2025-10-03'),
       (3, 1, '2025-10-04');