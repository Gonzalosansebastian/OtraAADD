# Qué es un conector y su papel en la aplicación.

Es un modulo software que permite la comunicación entre una aplicación y una base de datos, facilitando la ejecución de
consultas y la gestión de datos.

# Cómo has levantado el servicio PostgreSQL.

He utilizado Docker para levantar el servicio PostgreSQL, ejecutando un contenedor con la imagen oficial de PostgreSQL y
configurando

# Qué variables has utilizado y por qué.

las variables de entorno necesarias como POSTGRES_USER, POSTGRES_PASSWORD y POSTGRES_DB para definir el usuario, la
contraseña y la base de datos inicial que se crearán al iniciar el contenedor.

# Cómo probar la conexión

Con docker ps en el terminal o mirandolo en Docker Desktop.

# Ampliación de funcionalidad en la clase PostgresqlDriver.java

He añadido métodos para manejar transacciones, permitiendo iniciar, confirmar y revertir transacciones. También he
implementado
métodos para ejecutar consultas preparadas, lo que mejora la seguridad y el rendimiento al evitar inyecciones SQL y
reutilizar planes de ejecución.

# Resumen del modelo relacional

tabla alumno -> Almacena los datos básicos del estudiante (nombre y email). clave primaria id_alumno. relacion 1:N con
matricula.
tabla modulo -> Contiene los módulos o asignaturas disponibles, con su nombre y número de horas. clave primaria
id_modulo. relacion 1:N con matricula.
tabla matricula -> Une alumnos con módulos matriculados; registra además la fecha. clave primaria id_alumno, id_modulo.
relaciones id_alumno a alumno e id_modulo a modulo.

# Diagrama relacional (texto simple)

ALUMNO (1) ───< (N) MATRICULA (N) >─── (1) MODULO
