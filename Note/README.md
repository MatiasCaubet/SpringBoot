# Notes App

[Guía de instalación y pruebas](../README.md) · [English](../README.md#english)

I built the REST API and React client to filter notes by both tag and archive status.


Aplicación full stack para crear, editar, eliminar y organizar notas. Incluye soporte para archivar y desarchivar notas, además de tags para filtrar contenido.

El proyecto está dividido en:

- Backend: API REST con Java + Spring Boot
- Frontend: SPA con React (Vite)

## **Descripción**

Esta app permite gestionar notas de forma simple:

- Crear notas
- Editar notas
- Eliminar notas
- Archivar / desarchivar notas
- Listar notas activas y archivadas
- Crear tags
- Asociar / quitar tags a una nota
- Filtrar notas por tag

El contenido se guarda en una base de datos relacional (MySQL) mediante JPA/Hibernate.

## Stack

### Backend

- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Lombok

### Frontend

- React
- Vite
- JavaScript
- CSS

## Estructura del proyecto

```bash

├── backend
│   ├── src/
│   ├── pom.xml
│   └── ...
├── frontend
│   ├── src/
│   ├── package.json
│   └── ...
├── README.md
├── UML.png

```

## Requisitos

### Backend

- Java 25
- Maven 3.9+
- MySQL 8 (local o Docker)

### Frontend

- Node.js 18+ (recomendado)
- npm 9+

---

## Configuración de base de datos (Backend)

La app usa variables de entorno para no exponer credenciales.

### Variables de entorno necesarias

- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`

Ejemplo de `application.properties`:

```
spring.application.name=Note
spring.jpa.hibernate.ddl-auto=update
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.open-in-view=true
```

### Ejemplo de `DB_URL`

```
jdbc:mysql://localhost:3306/notes?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
```

---

## Cómo correr el proyecto

Ejecutá Maven desde la carpeta `Note/backend`. También podés usar [Docker Compose](../README.md) desde la raíz.

## 1) Levantar MySQL (opción Docker)

```
docker run--name mysql-notes \
-eMYSQL_ROOT_PASSWORD=root \
-eMYSQL_DATABASE=notes \
-p3306:3306 \
-d mysql:8
```

> Si ya usás un contenedor MySQL propio, podés reutilizarlo.
> 

---

## 2) Backend (Spring Boot)

Ubicate en la carpeta `backend` y definí las variables de entorno.

### Windows (PowerShell)

```
$env:DB_URL="jdbc:mysql://localhost:3306/notes?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
$env:DB_USER="notes_user"
$env:DB_PASSWORD="tu_password"
mvn spring-boot:run
```

### Linux / macOS (bash/zsh)

```
exportDB_URL="jdbc:mysql://localhost:3306/notes?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
exportDB_USER="notes_user"
exportDB_PASSWORD="tu_password"
mvn spring-boot:run
```

Backend disponible en:

- `http://localhost:8080`

---

## 3) Frontend (React + Vite)

Ubicate en la carpeta `frontend`:

```
npm install
npm run dev
```

Frontend disponible en:

- `http://localhost:5173`

---

## Endpoints principales (Backend)

### Notas (`/notas`)

- `POST /notas/crear` → crear nota
- `GET /notas` → listar todas
- `GET /notas?archivada=true` → listar archivadas
- `GET /notas?archivada=false` → listar activas
- `GET /notas/{id}` → buscar por id
- `PUT /notas/{id}` → editar nota
- `DELETE /notas/{id}` → eliminar nota
- `PATCH /notas/{id}/archivar` → archivar nota
- `PATCH /notas/{id}/desarchivar` → desarchivar nota
- `POST /notas/{noteId}/tags/{idTag}` → agregar tag a nota
- `DELETE /notas/{noteId}/tags/{idTag}` → quitar tag de nota
- `GET /notas/filtrar?tag=viajes` → filtrar por tag
- `GET /notas/filtrar?tag=viajes&archivada=false` → filtrar por tag + estado

### Tags (`/tags`)

- `POST /tags/crear` → crear tag
- `GET /tags` → listar tags
- `GET /tags/{id}` → buscar tag por id
- `DELETE /tags/{id}` → eliminar tag

---

## Colección de Postman

El proyecto incluye una colección de Postman con ejemplos de:

- `POST`
- `GET`
- `PUT`
- `PATCH`
- `DELETE`

### Importar colección

1. Abrir Postman
2. `Import`
3. Seleccionar el archivo `.json` de la colección
4. Probar los endpoints con el backend corriendo

---

## Notas técnicas

- Se usa persistencia relacional con JPA/Hibernate.
- La relación entre `Nota` y `Tag` es **Many-to-Many**.
- Para simplificar el desarrollo del front y evitar errores de serialización lazy, se configuró:
    - `spring.jpa.open-in-view=true`

---

## Autor

**Matías Caubet**
