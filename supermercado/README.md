# Supermercado API

[Guía de instalación y pruebas](../README.md) · [English](../README.md#english)

I used explicit DTOs and mappers to keep branch, product and sales responses separate from persistence.


## Introducción

API REST para la gestión básica de una cadena de supermercados.

Desarrollé este proyecto como práctica de backend con Java + Spring Boot, implementando una arquitectura más ordenada con entidades, DTOs, services, repositorios y una clase Mapper para separar el modelo interno de lo que expone la API.

## Descripción

La API permite gestionar:

- **Productos**
- **Sucursales**
- **Ventas**
- **Detalle de ventas** -asociado a cada venta, equivalente a un renglón de factura-.

Incluye operaciones CRUD para las entidades principales y una estructura pensada para practicar relaciones entre tablas, mapeo a DTOs y lógica de negocio en servicios.

## Stack

- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Lombok
- Maven
- MySQL (o base relacional compatible)
- Postman (para pruebas)

## Estructura del proyecto

```bash
supermercado/
├── src/
│   ├── main/
│   │   ├── java/com/supermercado/supermercado/
│   │   │   ├── Controller/
│   │   │   ├── DTO/
│   │   │   ├── Exception/
│   │   │   ├── Mapper/
│   │   │   ├── Model/
│   │   │   ├── Repository/
│   │   │   ├── Service/
│   │   │   └── SupermercadoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
└── UML.png
```

## Requisitos

- Java 25
- Maven 3.9+
- MySQL 8 (local o Docker)
- Configuración de base de datos
- Configurar application.properties con los datos de tu base.

Ejemplo:

```jsx
spring.application.name=supermercado
spring.datasource.url=jdbc:mysql://localhost:3306/supermercado?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=true
```

**Aclaración:** Si ya usas Docker o una base local propia, podés reutilizarla cambiando solo URL, usuario y contraseña.

## Cómo correr el proyecto

Ejecutá Maven desde la carpeta `supermercado/supermercado`. También podés usar [Docker Compose](../README.md) desde la raíz.

1. Levantar MySQL (opcional con Docker)

```jsx
docker run --name mysql-supermercado \\
-e MYSQL_ROOT_PASSWORD=root \\
-e MYSQL_DATABASE=supermercado \\
-p 3306:3306 \\
-d mysql:8
```

2) Ejecutar el backend (Spring Boot)

Desde la carpeta del proyecto:

```jsx
mvn spring-boot:run
```

Backend disponible en:

```jsx

[http://localhost:8080](http://localhost:8080/)
```

## Endpoints principales

**Aclaración:**  Los paths pueden variar según el @RequestMapping que tengas en tus controllers.
En este README están escritos con el formato más común (/api/...).

```jsx
Productos (/api/productos)

POST /api/productos → crear producto
GET /api/productos → listar productos
PUT /api/productos/{id} → actualizar producto
DELETE /api/productos/{id} → eliminar producto

Sucursales (/api/sucursales)

POST /api/sucursales → crear sucursal
GET /api/sucursales → listar sucursales
PUT /api/sucursales/{id} → actualizar sucursal
DELETE /api/sucursales/{id} → eliminar sucursal

Ventas (/api/ventas)

POST /api/ventas → crear venta
GET /api/ventas → listar ventas
PUT /api/ventas/{id} → actualizar venta
DELETE /api/ventas/{id} → eliminar venta
```

## Colección de Postman

El proyecto incluye una colección de Postman con ejemplos de:

```jsx
POST
GET
PUT
DELETE
```

Con datos de ejemplo orientados a un supermercado (productos de alimentos, limpieza, etc.), además de sucursales y ventas.

### Importar colección

- Abrir Postman
- Ir a Import
- Seleccionar el archivo .json de la colección
- Ejecutar las requests con el backend corriendo

## Notas técnicas

- Se usa persistencia relacional con JPA/Hibernate.
- Se trabajó con DTOs para no exponer directamente las entidades.
- Se agregó una clase Mapper para convertir entre modelo y DTO.
- La lógica de negocio está separada en la capa Service.
- Se reutilizó lógica de búsqueda con métodos privados tipo buscarPorId(...) para evitar repetición de código.

El modelo contempla relaciones entre:

Sucursal → Venta

Venta → DetalleVenta

Producto → DetalleVenta

## UML

El proyecto incluye un diagrama UML (UML.png) con la estructura principal de entidades y relaciones.

## Autor

### Matías Caubet
