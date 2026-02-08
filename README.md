# Gestión Académica con Spring Boot

## 1. Descripción del Proyecto y Objetivo

### 1.1 Descripción

Este proyecto es una aplicación **Spring Boot** para la gestión académica que permite administrar **estudiantes**, **módulos educativos** y **matrículas**. La aplicación utiliza una **arquitectura en capas**, compuesta por:

* Entidades JPA
* Repositorios con Spring Data JPA
* Servicios transaccionales

Todo ello orientado a una gestión clara, mantenible y escalable del acceso a datos.

### 1.2 Objetivo Principal

El objetivo principal del proyecto es **migrar de un enfoque JDBC manual** a una solución moderna basada en **JPA/Hibernate con Spring Data JPA**, aprovechando:

* El mapeo objeto-relacional (ORM)
* La gestión automática de transacciones
* El pool de conexiones **HikariCP**

---

## 2. Cambio de Enfoque: JDBC Manual → JPA/Hibernate con HikariCP

### 2.1 Enfoque Anterior (JDBC Manual)

El enfoque tradicional basado en JDBC presentaba las siguientes características:

* Gestión manual de conexiones a la base de datos
* Consultas SQL escritas manualmente con `PreparedStatement`
* Mapeo manual de `ResultSet` a objetos Java
* Ausencia de soporte nativo para relaciones entre entidades
* Gestión explícita de transacciones

Este enfoque incrementa la complejidad del código y dificulta su mantenimiento.

### 2.2 Nuevo Enfoque (JPA/Hibernate + HikariCP)

El nuevo enfoque introduce una capa de abstracción que simplifica el desarrollo:

* **ORM automático**: Mapeo declarativo de entidades Java a tablas de base de datos
* **Spring Data JPA**: Repositorios con métodos CRUD automáticos
* **HikariCP**: Pool de conexiones eficiente y de alto rendimiento
* **@Transactional**: Gestión automática de transacciones
* **Relaciones JPA**: Asociación entre entidades mediante anotaciones

---

## 3. Resumen del Flujo de la Aplicación

### 3.1 Generación Automática de Tablas

La estructura de la base de datos se genera automáticamente a partir de las entidades JPA.

```yaml
# application.yml
spring:
  jpa:
    hibernate:
      ddl-auto: create-drop
```

* Las tablas se crean al iniciar la aplicación
* Se eliminan automáticamente al detenerla

---

### 3.2 Inserción de Datos y Consultas

Ejemplo de creación de un estudiante mediante un servicio transaccional:

```java
@Transactional
public Student createStudent(Student student) {
    return studentRepository.save(student);
}
```

Ejemplo de consulta automática usando Spring Data JPA:

```java
Optional<Student> findByNif(String nif);
```

No es necesario escribir SQL manualmente, ya que Spring genera las consultas.

---

### 3.3 Ejecución de Transacciones

Las operaciones complejas se ejecutan dentro de una única transacción:

```java
@Transactional
public Enrollment enrollStudentInModule(Long studentId, Long moduleId) {
    Student student = studentRepository.findById(studentId).orElseThrow();
    Module module = moduleRepository.findById(moduleId).orElseThrow();

    Enrollment enrollment = new Enrollment();
    enrollment.setStudent(student);
    enrollment.setModule(module);

    return enrollmentRepository.save(enrollment);
}
```

Si ocurre un error, la transacción se revierte automáticamente.

---

## 4. Estructura del Proyecto

El proyecto sigue una estructura clara y organizada:

```
com.gdomcasb.aad
│
├── model        # Entidades JPA
├── repository   # Repositorios Spring Data JPA
├── service      # Servicios de negocio (@Transactional)
├── AadApplication.java
└── resources
    └── application.yml
```

Esta organización facilita el mantenimiento y la escalabilidad del proyecto.

---

## 5. Reflexión Final sobre Ventajas del Nuevo Enfoque

### 5.1 Ventajas de JPA/Hibernate

El uso de JPA/Hibernate aporta mejoras significativas frente al acceso manual con JDBC:

* **Reducción de código boilerplate**: Aproximadamente un 70% menos de código comparado con JDBC manual
* **Type safety**: La compilación valida los tipos de datos y reduce errores en tiempo de ejecución
* **Relaciones automáticas**: Anotaciones como `@OneToMany` y `@ManyToOne` gestionan los *joins* de forma transparente
* **Caché de primer nivel**: Mejora el rendimiento en operaciones repetitivas dentro del mismo contexto de persistencia

---

### 5.2 Ventajas de Spring Data JPA

Spring Data JPA simplifica enormemente la capa de acceso a datos:

* **Repositorios automáticos**: Métodos CRUD disponibles sin necesidad de implementación manual
* **Query Methods**: Consultas derivadas directamente del nombre del método
* **Paginación y ordenación**: Soporte nativo mediante `Pageable` y `Sort`
* **Auditoría automática**: Anotaciones como `@CreatedDate` y `@LastModifiedDate`

---

### 5.3 Ventajas de HikariCP

HikariCP proporciona una gestión eficiente de las conexiones a base de datos:

* **Alto rendimiento**: Pool de conexiones ligero y altamente optimizado
* **Monitoreo**: Métricas integradas para supervisar el uso de conexiones
* **Configuración flexible**: Control de *timeouts*, tamaño del pool y políticas de conexión

---

### 5.4 Ventajas de la Arquitectura Completa

La combinación de Spring Boot, JPA y Spring Data JPA da lugar a una arquitectura robusta:

* **Separación de responsabilidades**: Diferenciación clara entre Modelo, Repositorio y Servicio
* **Testing facilitado**: Posibilidad de *mockear* repositorios en pruebas unitarias
* **Mantenibilidad**: Los cambios en el esquema afectan principalmente a las entidades
* **Portabilidad**: Facilidad para cambiar de motor de base de datos

---

## Conclusión

La migración a **Spring Data JPA con Hibernate y HikariCP** simplifica notablemente el desarrollo, reduce el código repetitivo y mejora la robustez del acceso a datos, proporcionando una base sólida para aplicaciones empresariales modernas.
