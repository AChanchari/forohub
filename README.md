# 📚 Forohub API

**Forohub** es una API REST desarrollada con **Java + Spring Boot** que permite la gestión de cursos, usuarios, temas y respuestas, todo con validaciones y autenticación JWT.

El sistema permite:
- Registro y autenticación de usuarios mediante JWT
- Gestión completa de cursos
- Manejo de temas (topics) y respuestas
- Validaciones personalizadas para datos duplicados o inválidos
- Organización modular basada en capas (controller, entity, DTO, repository, validations, etc.)

Estructura del proyecto:

src/
- main/
    - java/
        - com.stackjab.forohub/
            - controller
            - entity
                - dto
                - repository
                - validations
            - security
                - config
                - jwt
            - utils
            - ForohubApplication.java
    - resources/
        - static
        - templates
        - application.properties
- test/


Tecnologías usadas:
- Java 17+
- Spring Boot
- Spring Data JPA
- Spring Security + JWT
- MySQL
- Maven
- Insomnia (para pruebas de endpoints)

Para instalar y ejecutar el proyecto:
1. Clona el repositorio con  
   git clone https://github.com/tu-usuario/forohub.git  
   cd forohub

2. Configura la base de datos en el archivo `application.properties`:  
   spring.datasource.url=jdbc:mysql://localhost:3306/forohub_db  
   spring.datasource.username=tu_usuario  
   spring.datasource.password=tu_contraseña  
   spring.jpa.hibernate.ddl-auto=update

3. Ejecuta el proyecto:  
   ./mvnw spring-boot:run

4. Accede a los endpoints utilizando herramientas como Insomnia o Postman.

Autenticación:  
El proyecto utiliza JWT para autenticar a los usuarios. Endpoints principales:  
POST /auth/register → Registro de usuario  
POST /auth/login → Obtención de token JWT  
Todos los endpoints protegidos requieren el token JWT en el header Authorization.

Endpoints principales destacados:  
GET /courses → Listar cursos  
POST /courses → Crear nuevo curso  
PUT /courses/{id} → Actualizar curso  
DELETE /courses/{id} → Eliminar curso  
GET /topics → Listar temas  
POST /topics → Crear tema  
GET /responses → Ver respuestas  
POST /responses → Agregar respuesta

Validaciones personalizadas:  
El sistema cuenta con múltiples validaciones específicas como:
- Usuarios duplicados
- Validación de actualización de usuarios
- Verificación de respuestas creadas o actualizadas
- Validación de cursos y tópicos creados por el usuario  
  Estas se encuentran en los paquetes `validations.create` y `validations.update`.
