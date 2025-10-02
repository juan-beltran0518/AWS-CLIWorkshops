# Aplicación Spring Boot con JPA - Acceso a Datos

## Descripción del Proyecto

Esta es una aplicación desarrollada con **Spring Boot** y **Spring Data JPA** que demuestra el acceso a datos usando una base de datos H2 en memoria. El proyecto incluye operaciones CRUD básicas, consultas personalizadas y acceso tanto por consola web como por terminal.

---

## Arquitectura del Proyecto

```
accessing/
├── src/
│   ├── main/
│   │   ├── java/edu/co/arep/accessing/
│   │   │   ├── AccessingApplication.java      # Aplicación principal
│   │   │   ├── Customer.java                  # Entidad JPA
│   │   │   └── CustomerRepository.java        # Repositorio para CRUD
│   │   └── resources/
│   │       └── application.properties         Configuración de BD
│   └── test/
├── resources/
│   └── images/                               # Screenshots del proyecto
├── target/                                   
├── pom.xml                                  
└── README.md                               
```

---

## Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **Base de datos H2** (en memoria)
- **Maven** (gestión de dependencias)
- **Hibernate** (ORM)

---

## Funcionalidades Implementadas
### **Acceso Múltiple a la Base de Datos**
- **Consola Web H2**: Interfaz gráfica
- **Terminal H2 Shell**: Línea de comandos
- **Logging SQL**: Ver consultas en tiempo real

---

## Instrucciones de Ejecución + Documentación del Proceso AWS 

- **Link PDF**: `https://pruebacorreoescuelaingeduco-my.sharepoint.com/:b:/g/personal/juan_brodriguez_mail_escuelaing_edu_co/EZp-Nq2DMHtBssFS14YKmTABqaeY95kbcGglWudEF0rtCQ?e=2KTS7j`

### **1. Compilar y Ejecutar**
```bash
# Compilar el proyecto
./mvnw clean compile

# Ejecutar la aplicación
./mvnw spring-boot:run

# O generar JAR y ejecutar
./mvnw clean package
java -jar target/accessing-0.0.1-SNAPSHOT.jar
```

### **2. Acceder a la Consola Web H2**
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Usuario**: `sebastian`
- **Contraseña**: (vacía)

![Consola H2 - Login](resources/images/Screenshot10.png)

![Consola H2 - Consultas](resources/images/Screenshot9.png)

### **3. Acceder por Terminal**
```bash
# Conectarse a H2 desde terminal
java -cp ~/.m2/repository/com/h2database/h2/2.3.232/h2-2.3.232.jar org.h2.tools.Shell -url jdbc:h2:mem:testdb -user sebastian

# Comandos SQL útiles
SHOW TABLES;
SELECT * FROM CUSTOMER;
SELECT COUNT(*) FROM CUSTOMER;
```

![Terminal H2 - Conexión](resources/images/2.png)

![Terminal H2 - Consultas](resources/images/Screenshot8.png)

---

## Estructura de la Base de Datos

### **Tabla CUSTOMER**
| Campo      | Tipo         | Descripción        |
|------------|-------------|--------------------|
| ID         | BIGINT (PK) | Identificador único |
| FIRST_NAME | VARCHAR(255)| Nombre del cliente  |
| LAST_NAME  | VARCHAR(255)| Apellido del cliente|

### **Datos de Prueba Incluidos**
- Carlos Rodriguez
- Maria Gonzalez  
- Andres Rodriguez
- Lucia Martinez
- Sebastian Vargas
- Camila Torres
- Diego Morales

![Aplicación - Salida en Consola](resources/images/Screenshot9.png)

---

## Configuración

### **application.properties**
```properties
# Configuración de la aplicación
spring.application.name=accessing-data-jpa

# Base de datos H2 en memoria
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=LEGACY
spring.datasource.username=sebastian
spring.datasource.password=

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update

# Consola H2
spring.h2.console.enabled=true

# Logging SQL
logging.level.org.hibernate.SQL=INFO
```

### **Dependencias Principales (pom.xml)**
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

---

## Screenshots

### **1. Inicializacion en spring initializr**
![H2 Terminal Commands](resources/images/Screenshot118.png)

### **2. Ejecución de la Aplicación**
![Aplicación ejecutándose](resources/images/Screenshot1.png)

### **3. Consola H2 - Página de Login**
![H2 Console Login](resources/images/Screenshot10.png)

### **4. Consola H2 - Vista de Datos**
![H2 Console Data](resources/images/Screenshot8.png)


---

## 🧪 Ejemplos de Consultas SQL

### **Consultas Básicas**
```sql
-- Ver todas las tablas
SHOW TABLES;

-- Ver todos los clientes
SELECT * FROM CUSTOMER;
```

### **Crear Tablas Adicionales**
```sql
CREATE TABLE PRODUCTOS (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    categoria VARCHAR(50),
    precio DECIMAL(10,2),
    stock INTEGER
);

INSERT INTO PRODUCTOS (nombre, categoria, precio, stock) VALUES
('Laptop HP', 'Electrónicos', 2500000.00, 10),
('Café Juan Valdez', 'Alimentos', 15000.00, 100);

SELECT * FROM PRODUCTOS WHERE categoria = 'Electrónicos';
```

---

## Notas Adicionales

- La base de datos es **en memoria**, los datos se pierden al cerrar la aplicación
- Para persistencia, cambiar a base de datos en archivo o externa
- La aplicación debe estar corriendo para acceder a H2


---

## Enlaces Útiles

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Reference](https://spring.io/projects/spring-data-jpa)
- [H2 Database Documentation](http://www.h2database.com/html/main.html)
- [Maven Documentation](https://maven.apache.org/guides/)

---

*Proyecto desarrollado como parte del curso de Arquitecturas Empresariales (AREP)*