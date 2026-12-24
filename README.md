# Tres aplicaciones con Spring Boot

[![Spring Boot](https://github.com/MatiasCaubet/SpringBoot/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/MatiasCaubet/SpringBoot/actions/workflows/ci.yml)
![Java 25](https://img.shields.io/badge/Java-25-374151)
![MySQL 8.4](https://img.shields.io/badge/MySQL-8.4-285572)

[English](#english) · [Bazar](Bazar/) · [Note](Note/) · [Supermercado](supermercado/)

En estos proyectos trabajé sobre tres problemas distintos. En **Bazar** me interesaba poder reconstruir una venta y saber qué productos se estaban por agotar. En **Supermercado** incorporé DTOs y mapeos explícitos para elegir qué datos exponía la API de cada sucursal. En **Note** hice también el frontend en React para combinar dos criterios de búsqueda, la etiqueta y el estado de la nota.

| Proyecto | Qué probar | Diagrama |
| --- | --- | --- |
| [Bazar](Bazar/) | `GET /bazar/productos/falta_stock` lista productos con menos de cinco unidades | [Modelo](Bazar/Bazar%20UML.png) |
| [Note](Note/) | `GET /notas/filtrar?tag=viajes&archivada=false` busca notas activas con esa etiqueta | [Modelo](Note/Notes%20UML.png) |
| [Supermercado](supermercado/) | `GET /api/sucursales` lista las sucursales registradas | [Modelo](supermercado/supermercado%20UML.png) |

## Cómo se procesa una consulta

```mermaid
flowchart LR
  A[Cliente HTTP] --> B[Controller]
  B --> C[Service]
  C --> D[Repository JPA]
  D --> E[(MySQL)]
```

En Supermercado el mapper convierte las entidades a DTOs. Así puedo cambiar el formato de una respuesta sin tocar el modelo de persistencia.

## Probar una API con Docker Compose

Desde la raíz, en Bash o Git Bash, elegí una de las tres rutas. La primera ejecución descarga las dependencias. Cuando Spring termine de arrancar, probá el endpoint desde otra terminal.

```bash
git clone https://github.com/MatiasCaubet/SpringBoot.git
cd SpringBoot
docker compose up
```

| API | Inicio desde la raíz | Consulta desde otra terminal |
| --- | --- | --- |
| Bazar | `docker compose up` | `curl -i http://localhost:8080/bazar/productos` |
| Note | `MODULE=Note/backend docker compose up` | `curl -i http://localhost:8080/notas` |
| Supermercado | `MODULE=supermercado/supermercado docker compose up` | `curl -i http://localhost:8080/api/productos` |

Detené una API con Ctrl+C y ejecutá `docker compose down` antes de cambiar de proyecto. **La base es temporal** y arranca vacía. Compose expone únicamente la API en el puerto local 8080. Para probar el cliente de Note, seguí [los pasos del frontend](Note/).

## Pruebas

Con JDK 25, Maven y MySQL, configurá `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` y `SPRING_DATASOURCE_PASSWORD` para una base de prueba. Desde el directorio que contiene el `pom.xml`, ejecutá `mvn clean verify`.

[GitHub Actions](.github/workflows/ci.yml) ejecuta cada módulo en una base independiente, compila con advertencias habilitadas, corre las pruebas y levanta el JAR para consultar una ruta real y otra inexistente. Los informes de JaCoCo y Surefire están en los artefactos de cada ejecución.

## English

I built three independent REST APIs using Java 25, Spring Boot, JPA and MySQL. **Bazar** tracks sales and low stock. In **Supermercado** I used explicit DTO mappings to keep branch and sales responses independent of persistence. For **Note** I built a React client that combines tag and archive filters.

Clone the repository and run one command from the table above. Wait for Spring to start, then run the matching curl command in a second terminal. Stop with Ctrl+C and run `docker compose down` before switching projects. The database is temporary and starts empty.

To run tests outside Docker, set the three datasource environment variables above for a dedicated MySQL database and run `mvn clean verify` in the module directory with JDK 25. The CI matrix also starts each packaged API and checks HTTP responses. Download its test and coverage reports from the Actions run.
