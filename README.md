# Gestión de Matrículas con Spring Boot y PostgreSQL (JDBC)

## 1. Descripción general

Esta práctica consiste en desarrollar un sistema de gestión de matrículas utilizando **Spring Boot (Java 17)**, con base de datos **PostgreSQL** en **Docker**, y acceso mediante **JDBC puro** (sin JPA ni Spring Data).

El proyecto permite:  
- Crear y gestionar **estudiantes**, **módulos** y **matrículas**.  
- Ejecutar **operaciones CRUD** y **transacciones** manuales.  
- Invocar **funciones y procedimientos almacenados** desde Java.  
- Garantizar la **integridad de datos** mediante transacciones (commit/rollback).

Tecnologías empleadas:  
- Java 17  
- Spring Boot 3.x  
- PostgreSQL 15 (Docker)  
- JDBC puro  
- Maven  

---

## 2. Instrucciones de ejecución

### 2.1 Levantar PostgreSQL con Docker

1. Asegurarse de tener **Docker** instalado y funcionando.  
2. Ubicar el archivo `docker-compose.yml` en `src/main/resources/`.  
3. Ejecutar el siguiente comando desde la carpeta del proyecto:  

docker-compose up -d

# Verificar docker
docker ps

#Editar application.yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/aad_db
    username: postgres
    password: 1234
    driver-class-name: org.postgresql.Driver
Ejecuta la aplicacion SpringBoot

##Evidencias de ejecución en clase


## Conclusión personal 

Durante esta práctica se han adquirido conocimientos y habilidades en:

Uso de JDBC puro con Connection, PreparedStatement y ResultSet.

Implementación de CRUD y control manual de transacciones.

Seguridad en consultas mediante parametrización de SQL.

Ejecución y gestión de funciones almacenadas desde Java.

Integración de aplicaciones Java con Docker y PostgreSQL.
