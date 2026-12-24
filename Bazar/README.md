# Bazar API

[Guía de instalación y pruebas](../README.md) · [English](../README.md#english)

I built this API to review daily sales and find products with fewer than five units in stock.


## Descripción

API REST desarrollada con Spring Boot y Java 25 para la gestión de un bazar. En este proyecto aplico conocimientos adquiridos en la universidad, así como en cursos realizados por mi cuenta.

Esta API permite administrar:

- **Productos**
- **Clientes**
- **Ventas**

Además, incluye consultas específicas como:

- productos con bajo stock
- productos de una venta
- resumen de ventas por día
- venta de mayor monto

---

## Stack

- **Java**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Lombok**
- **Postman** (testing de endpoints)

---

## Endpoints

> Base URL: `http://localhost:8080`
> 

### Productos

- `POST /bazar/productos/crear` → Crear producto
- `GET /bazar/productos` → Listar productos
- `GET /bazar/productos/{id}` → Buscar producto por ID
- `PUT /bazar/productos/editar/{id}` → Editar producto
- `DELETE /bazar/productos/eliminar/{id}` → Eliminar producto
- `GET /bazar/productos/falta_stock` → Productos con stock menor a 5

### Clientes

- `POST /bazar/clientes/crear` → Crear cliente
- `GET /bazar/clientes` → Listar clientes
- `GET /bazar/clientes/{id}` → Buscar cliente por ID
- `PUT /bazar/clientes/editar/{id}` → Editar cliente
- `DELETE /bazar/clientes/eliminar/{id}` → Eliminar cliente

### Ventas

- `POST /bazar/ventas/crear` → Crear venta
- `GET /bazar/ventas` → Listar ventas
- `GET /bazar/ventas/{id}` → Buscar venta por ID
- `PUT /bazar/ventas/editar/{id}` → Editar venta
- `DELETE /bazar/ventas/eliminar/{id}` → Eliminar venta
- `GET /bazar/ventas/productos/{codigo_venta}` → Listar productos de una venta
- `GET /bazar/ventas/fecha/{fecha}` → Resumen de ventas por día (formato `yyyy-MM-dd`)
- `GET /bazar/ventas/mayor_venta` → Datos de la venta con mayor monto

> Si en tu código algunos paths usan `/api/...` en lugar de `/bazar/...`, ajustá esta sección para que coincida con tu implementación final.
> 

---

## Cómo correrlo

Ejecutá Maven desde la carpeta Bazar. También podés usar [Docker Compose](../README.md) desde la raíz.

### 1) Requisitos

- Java 25
- MySQL corriendo localmente
- Maven (o correr desde IntelliJ)

### 2) Crear base de datos y usuario en MySQL

```sql
CREATE DATABASE IF NOT EXISTS bazar;

CREATE USER IF NOT EXISTS 'bazar_user'@'localhost' IDENTIFIED BY 'prueba';
GRANT ALL PRIVILEGES ON bazar.* TO 'bazar_user'@'localhost';

FLUSH PRIVILEGES;
```

### 3) Configurar `application.properties`

```
spring.application.name=Bazar
spring.jpa.hibernate.ddl-auto=update

spring.datasource.url=jdbc:mysql://localhost:3306/bazar?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=bazar_user
spring.datasource.password=prueba
```

### 4) Ejecutar la aplicación

Desde IntelliJ (Run) o con Maven:

```
mvn spring-boot:run
```

La API quedará disponible en:

`http://localhost:8080`

---

## Colección de Postman

El proyecto incluye una colección de Postman para probar los endpoints. La misma se encuentra dentro de la carpeta titulada “Postman”.

---

## Autor

**Matías Caubet**
