# API Reactiva de Franquicias (`franquicias`)

API REST reactiva construida con **Spring Boot (WebFlux)**, **Spring Data R2DBC** y **MySQL 8** bajo principios de **Arquitectura Limpia**, diseñada para gestionar franquicias, sucursales y el inventario (stock) de sus productos.

---

## Tabla de Contenidos

1. [Arquitectura y Tecnologías](#arquitectura-y-tecnologías)
2. [Requisitos Previos](#requisitos-previos)
3. [Ejecución Rápida con Docker](#ejecución-rápida-con-docker)
4. [Solución de Conflictos de Puertos](#solución-de-conflictos-de-puertos)
5. [Endpoints Principales y Ejemplos de Prueba](#endpoints-principales-y-ejemplos-de-prueba)
6. [Estructura del Proyecto](#estructura-del-proyecto)

---

## Arquitectura y Tecnologías

* **Lenguaje y Runtime:** Java 17
* **Framework Web:** Spring Boot 3.3.5 (Spring WebFlux — programación reactiva no bloqueante)
* **Persistencia Reactiva:** Spring Data R2DBC + driver reactivo para MySQL
* **Base de Datos:** MySQL 8.0
* **Contenedores:** Docker y Docker Compose (build multi-etapa incluido en `Dockerfile`)
* **Diseño:** Separación de responsabilidades en tres capas principales:
  * `domain`: Modelos de negocio (`Franquicia`, `Sucursal`, `Producto`) y contratos/interfaces de repositorio.
  * `application`: Casos de uso y reglas de negocio (`FranquiciaService`).
  * `infrastructure`: Controladores REST reactivos, entidades R2DBC y adaptadores hacia MySQL.

---

## Requisitos Previos

Para levantar el proyecto completo sin necesidad de instalar Java 17, Maven o MySQL de forma manual en el sistema operativo:

* **Docker** y **Docker Compose** (Docker Desktop en Windows/macOS o Docker Engine en Linux) en ejecución.
* Herramienta para consumir la API: **Postman**, **Thunder Client**, `curl` o **PowerShell**.

---

## Ejecución Rápida con Docker

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/Jisus1411/franquicias.git
   cd franquicias
   ```

2. **Construir y levantar los contenedores (MySQL 8 + API):**
   ```bash
   docker compose up -d --build
   ```
   > *Nota:* El `Dockerfile` compila el proyecto internamente usando Java 17 y Maven, mientras que el contenedor `franquicias-mysql` inicializa automáticamente la base de datos y las tablas definidas en `schema.sql`.

3. **Verificar que los servicios estén activos:**
   ```bash
   docker compose ps
   ```
   Ambos contenedores (`franquicias-mysql` y la API) deben aparecer en estado `Up` / `Running`. La API quedará disponible en `http://localhost:8080`.

4. **Detener los servicios (cuando termines de probar):**
   ```bash
   docker compose down
   ```
   *(Si deseas borrar también los volúmenes de datos de MySQL para reiniciar desde cero, usa `docker compose down -v`).*

---

## Solución de Conflictos de Puertos

Por defecto, la aplicación expone el puerto **`8080`** para la API y mapea el puerto externo de MySQL hacia el puerto interno **`3306`** del contenedor (actualmente configurado en `3307:3306` en `docker-compose.yml` para evitar choques con instalaciones locales de MySQL en el puerto `3306`).

Si al ejecutar `docker compose up -d --build` aparece un error indicando que un puerto ya está en uso (`ports are not available` / `address already in use`):

### 1. Identificar qué proceso ocupa el puerto

* **En Windows (PowerShell o CMD):**
  ```powershell
  netstat -ano | findstr :3306
  netstat -ano | findstr :8080
  ```
* **En Linux o macOS:**
  ```bash
  ss -tulpn | grep -E '3306|8080'
  # o también:
  lsof -i :3306
  ```

### 2. Cambiar el puerto mapeado en `docker-compose.yml`

1. Abre el archivo `docker-compose.yml` en la raíz del proyecto.
2. En la sección `ports` del servicio que presenta el conflicto, cambia **únicamente el primer número** (el puerto externo de tu máquina) por uno libre:
   ```yaml
   # Ejemplo para MySQL (puerto_local:puerto_contenedor)
   ports:
     - "3308:3306"
   ```
3. Guarda el archivo y vuelve a levantar los contenedores:
   ```bash
   docker compose up -d --build
   ```

> **Importante:** Dentro de la red interna de Docker, la API sigue comunicándose con MySQL por el puerto `3306` automáticamente. Solo necesitarías cambiar el puerto de base de datos en `src/main/resources/application.yml` si decides ejecutar la aplicación Java por fuera de Docker conectada al contenedor MySQL.

---

## Endpoints Principales y Ejemplos de Prueba

Todas las peticiones `POST` y `PUT` utilizan la cabecera `Content-Type: application/json`.

### 1. Crear una Franquicia
* **Método y Ruta:** `POST /api/franquicias`
* **Body (JSON):**
  ```json
  {
    "nombre": "Franquicia Central"
  }
  ```

### 2. Listar Franquicias
* **Método y Ruta:** `GET /api/franquicias`

### 3. Agregar una Sucursal a una Franquicia
* **Método y Ruta:** `POST /api/franquicias/{franquiciaId}/sucursales`
* **Ejemplo URL:** `http://localhost:8080/api/franquicias/1/sucursales`
* **Body (JSON):**
  ```json
  {
    "nombre": "Sucursal Centro"
  }
  ```

### 4. Agregar un Producto con Stock a una Sucursal
* **Método y Ruta:** `POST /api/sucursales/{sucursalId}/productos` *(o `/api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos` según la ruta activa en el controlador)*
* **Body (JSON):**
  ```json
  {
    "nombre": "Mouse Inalambrico",
    "stock": 50
  }
  ```

### 5. Consultar el Producto con Mayor Stock por Sucursal
* **Método y Ruta:** `GET /api/franquicias/{franquiciaId}/productos/mayor-stock`
* **Ejemplo URL:** `http://localhost:8080/api/franquicias/1/productos/mayor-stock`
* **Comportamiento esperado:**
  * Devuelve por cada sucursal de la franquicia el producto con mayor cantidad en stock.
  * Si la franquicia no cuenta con existencias disponibles, retorna el mensaje de estado correspondiente (`"existencias agotadas"` / `"unidades agotadas"`).

---

## Estructura del Proyecto

```text
franquicias/
├── src/
│   └── main/
│       ├── java/com/.../franquicias/
│       │   ├── domain/          # Modelos puros de negocio e interfaces de repositorio
│       │   ├── application/     # Servicios y casos de uso reactivos (FranquiciaService)
│       │   └── infrastructure/  # Controladores WebFlux, entidades R2DBC y adaptadores
│       └── resources/
│           ├── application.yml  # Configuración de servidor y conexión R2DBC
│           └── schema.sql       # Script DDL de inicialización de tablas en MySQL
├── Dockerfile                   # Construcción multi-etapa con JDK 17 y JRE 17
├── docker-compose.yml           # Orquestación de MySQL 8 y API WebFlux
└── pom.xml                      # Dependencias Maven (WebFlux, R2DBC, MySQL, Lombok)
```
