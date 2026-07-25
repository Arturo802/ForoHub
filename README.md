# ForoHub API 💬

API RESTful desarrollada con **Spring Boot** para la gestión integral de un foro de discusión interactivo. 

---

## 🚀 Funcionalidades Principales

* **Autenticación y Seguridad:** Gestión de usuarios y acceso mediante **Spring Security**.
* **Gestión de Tópicos / Publicaciones:** CRUD completo para crear, listar, actualizar y eliminar publicaciones.
* **Persistencia de Datos:** Mapeo objeto-relacional (ORM) eficiente utilizando **Spring Data JPA**.
* **Documentación Interactiva:** Documentación de la API generada con **Swagger / OpenAPI**.

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.x
* **Seguridad:** Spring Security
* **Persistencia:** Spring Data JPA / Hibernate
* **Base de Datos:** MySQL
* **Documentación:** Swagger UI / OpenAPI
* **Gestor de Dependencias:** Maven

---

## ⚙️ Instalación y Configuración

### 1. Requisitos Previos
* Java 17 o superior instalado.
* Instancia local de MySQL corriendo (ej. MySQL Workbench).

### 2. Configuración de la Base de Datos
Antes de ejecutar el proyecto, asegúrate de configurar tu archivo `src/main/resources/application.properties` con tus credenciales locales de MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub_db
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA


3. Clonar e Iniciar el Proyecto
Bash
# Clonar el repositorio
git clone [https://github.com/Arturo802/ForoHub.git](https://github.com/Arturo802/ForoHub.git)

# Entrar al directorio
cd ForoHub

# Ejecutar la aplicación (Linux/macOS)
./mvnw spring-boot:run

# Ejecutar la aplicación (Windows)
mvnw.cmd spring-boot:run

Nota:
La API estará corriendo en http://localhost:8080.

📄 Documentación de la API (Swagger)
Una vez iniciada la aplicación, puedes explorar y probar todos los endpoints desde la interfaz visual de Swagger en:

http://localhost:8080/swagger-ui.html

👤 Autor
Arturo

Técnico Superior en Desarrollo de Aplicaciones Multiplataforma (DAM)


spring.datasource.url=jdbc:mysql://localhost:3306/forohub_db
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA
