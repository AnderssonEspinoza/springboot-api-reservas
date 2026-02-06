# ☕ API REST de Reservas - Cafetería

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-brightgreen?style=for-the-badge&logo=spring)
![MySQL](https://img.shields.io/badge/MySQL-8-blue?style=for-the-badge&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-3.8+-red?style=for-the-badge&logo=apache-maven)

**API REST desarrollada con Spring Boot para la gestión de reservas en una cafetería**

[Características](#-características) • [Tecnologías](#-tecnologías) • [Instalación](#-instalación) • [Documentación](#-documentación-api)

</div>

---

## 📋 Descripción

Sistema de gestión de reservas para cafeterías que permite a los clientes crear y consultar sus reservas, mientras que los administradores pueden gestionar todas las reservas del establecimiento.

Este proyecto demuestra **buenas prácticas en desarrollo backend**, incluyendo:

- ✅ Arquitectura en capas clara y mantenible
- ✅ Validaciones robustas de datos
- ✅ Manejo centralizado de errores
- ✅ Documentación automática con Swagger
- ✅ Pruebas con Postman

---

## 🚀 Tecnologías

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17 | Lenguaje principal |
| **Spring Boot** | 4 | Framework backend |
| **Spring Data JPA** | - | Persistencia de datos |
| **Hibernate** | - | ORM |
| **MySQL** | 8. | Base de datos |
| **Maven** | 3.8+ | Gestión de dependencias |
| **Swagger/OpenAPI** | 2.7 | Documentación API |
| **Postman** | - | Testing de endpoints |

---

## 🏗️ Arquitectura del Proyecto

El proyecto sigue el patrón **arquitectura en capas**:
```
com.api.apireservas
│
├── 📂 controller/       → Endpoints REST
├── 📂 service/          → Lógica de negocio
├── 📂 repository/       → Acceso a datos (JPA)
├── 📂 model/            → Entidades JPA
├── 📂 dto/              → Data Transfer Objects
├── 📂 exception/        → Manejo global de errores
└── 📂 config/           → Configuración (Swagger, etc.)
```

### 🔄 Flujo de una petición
```
Cliente (Postman/Frontend)
         ↓
   Controller
         ↓
     Service
         ↓
   Repository
         ↓
  Base de datos MySQL
```

---

## ✨ Características

### 🎯 Funcionalidades principales

- **Crear reserva**: Los clientes pueden reservar mesas
- **Listar reservas**: Visualizar todas las reservas activas
- **Cancelar reserva**: Gestión de cancelaciones

### 👥 Roles (preparado para implementación)

| Rol | Permisos |
|-----|----------|
| **CLIENTE** | Crear y consultar sus propias reservas |
| **ADMIN** | Gestión completa de todas las reservas |

> 💡 **Nota**: El sistema está preparado para integración futura con Spring Security y JWT

---

## 🗄️ Base de datos

**Motor**: MySQL 8.0  
**ORM**: Hibernate (JPA)

Las tablas se generan automáticamente al iniciar la aplicación mediante:
```properties
spring.jpa.hibernate.ddl-auto=update
```

### Modelo de datos
```sql
-- Tabla generada automáticamente por JPA
CREATE TABLE reservas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_cliente VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    fecha DATE NOT NULL,
    hora TIME NOT NULL,
    estado VARCHAR(50),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
```

---

## 🔗 Documentación API

### Endpoints principales

#### 📝 Crear reserva
```http
POST /reservas
Content-Type: application/json
```

**Request Body**:
```json
{
  "nombreCliente": "Juan Pérez",
  "email": "juan@gmail.com",
  "fecha": "2026-02-10",
  "hora": "18:30"
}
```

**Response**: `201 Created`
```json
{
  "id": 1,
  "nombreCliente": "Juan Pérez",
  "email": "juan@gmail.com",
  "fecha": "2026-02-10",
  "hora": "18:30",
  "estado": "CONFIRMADA"
}
```

---

#### 📋 Listar todas las reservas
```http
GET /reservas
```

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "nombreCliente": "Juan Pérez",
    "email": "juan@gmail.com",
    "fecha": "2026-02-10",
    "hora": "18:30",
    "estado": "CONFIRMADA"
  }
]
```

---

#### ❌ Cancelar reserva
```http
PUT /reservas/{id}/cancelar
```

**Response**: `200 OK`
```json
{
  "id": 1,
  "nombreCliente": "Juan Pérez",
  "estado": "CANCELADA"
}
```

---

## 🧪 Pruebas con Postman

El proyecto incluye una colección completa de Postman con todas las pruebas necesarias.

📁 **Ubicación**: `/postman/API Reservas.postman_collection.json`

### Cómo usar la colección

1. Abrir **Postman**
2. Click en **Import** → **File**
3. Seleccionar el archivo de la colección
4. Configurar la variable `base_url`: `http://localhost:8080`

---

## 📚 Documentación Swagger

La API cuenta con documentación interactiva generada automáticamente.

🔗 **URL**: `http://localhost:8080/swagger-ui.html`

### Funcionalidades de Swagger

- ✅ Visualizar todos los endpoints disponibles
- ✅ Probar requests directamente desde el navegador
- ✅ Ver modelos de datos y responses
- ✅ Explorar esquemas JSON

---

## ⚠️ Manejo de errores

El proyecto implementa un `GlobalExceptionHandler` que proporciona:

- ✅ Captura centralizada de excepciones
- ✅ Mensajes de error claros y descriptivos
- ✅ Respuestas consistentes en formato JSON
- ✅ Evita exposición de errores técnicos de Spring

### Ejemplo de respuesta de error
```json
{
  "timestamp": "2026-02-05T10:30:00",
  "status": 400,
  "errors": {
    "email": "formato inválido",
    "nombreCliente": "no puede estar vacío"
  }
}
```

---

## 🛡️ Validaciones

Se utilizan anotaciones de **Jakarta Validation** para garantizar la integridad de datos:

| Anotación | Propósito |
|-----------|-----------|
| `@NotNull` | Campo obligatorio |
| `@NotBlank` | No vacío ni espacios |
| `@Email` | Formato de email válido |
| `@Size` | Longitud mínima/máxima |
| `@Pattern` | Expresión regular personalizada |

---

## 🔧 Instalación

### Requisitos previos

- ☕ **Java 17** o superior
- 🗄️ **MySQL 8.x**
- 📦 **Maven 3.8+**

### Configuración

1. **Clonar el repositorio**
```bash
git clone https://github.com/tu-usuario/api-reservas-cafeteria.git
cd api-reservas-cafeteria
```

2. **Configurar base de datos**

Crear la base de datos en MySQL:
```sql
CREATE DATABASE api_reservas;
```

3. **Configurar `application.properties`**
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/api_reservas
spring.datasource.username=root
spring.datasource.password=tu_password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Server Configuration
server.port=8080
```

4. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080`

---

## 📈 Roadmap - Mejoras futuras

- [ ] 🔐 Autenticación con **Spring Security + JWT**
- [ ] 👥 Sistema de **roles reales** (ADMIN/CLIENTE)
- [ ] 📄 **Paginación** de resultados
- [ ] 🔍 **Filtros** por fecha, estado, cliente
- [ ] ✅ **Tests unitarios** con JUnit y Mockito
- [ ] 🐳 **Dockerización** del proyecto
- [ ] 📧 Sistema de **notificaciones por email**
- [ ] 📊 **Dashboard** de estadísticas
- [ ] 🌐 **Deploy** en la nube (AWS/Heroku)

---

## 👨‍💻 Autor

**Andersson Espinoza**

Estudiante de Ingeniería de Software  
Enfocado en Backend, APIs REST y Ciberseguridad

[![GitHub](https://img.shields.io/badge/GitHub-Profile-black?style=flat-square&logo=github)](https://github.com/AnderssonEspinoza)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Profile-blue?style=flat-square&logo=linkedin)](https://linkedin.com/in/andesp)

---

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.

---

<div align="center">

**⭐ Si te gustó este proyecto, considera darle una estrella en GitHub ⭐**

Hecho con ❤️ y ☕

</div>