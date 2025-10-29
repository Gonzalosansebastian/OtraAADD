# Descripción del funcionamiento
- Aplicación Java para registrar eventos en un archivo de log en el que puedes codificar el log en UTF-8 o ISO-8859-1 y filtrar los logs por fecha.


## Requisitos
- Java
- Lombok,Springboot
- Codificación UTF-8 o ISO-8859-1
- Ejecutarse desde un IDE

## Ejemplos de Uso
1. Ejecuta la clase `AadApplication`.
2. Selecciona la opción del menú.

### Añadir un evento
1. Seleccionar **Menú → opción 1**
2. Introducir el mensaje del evento
3. El mensaje se añadirá al `app.log` con **fecha y hora**

### Filtrar eventos por fecha
1. Seleccionar **Menú → opción 2**
2. Introducir la fecha en formato **YYYY-MM-DD**
3. Se mostrarán todos los eventos registrados ese día

### Cambiar codificación del archivo
1. Seleccionar **Menú → opción 3**
2. Elegir **UTF-8** o **ISO-8859-1**
3. La codificación del log se actualizará automáticamente

### Salir
1. Seleccionar **Menú → opción 4**
2. La aplicación se cerrará

## Autor
- Gonzalo Dominguez Castro