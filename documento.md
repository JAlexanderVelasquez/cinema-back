# Cinema Backend - Prueba Técnica Senior

## Descripción General
Esta es una solución de backend para un sistema de compra de entradas de cine, desarrollada con **Spring Boot 3** y **Java 17**. La aplicación sigue una arquitectura desacoplada y orientada a servicios, cumpliendo con los requisitos de escalabilidad, mantenibilidad y robustez solicitados.

## Arquitectura
La solución implementa una **Arquitectura en Capas**:

- **API Layer (Controllers):** Expone endpoints REST, maneja DTOs y validaciones de entrada.
- **Domain Layer (Services):** Contiene la lógica de negocio, reglas de validación y procesos transaccionales.
- **Data Layer (Repositories):** Interface con la base de datos H2 utilizando Spring Data JPA.
- **Exception Layer:** Manejo global de errores para respuestas consistentes.

### Diagrama Entidad-Relación (MER)
```mermaid
erDiagram
    CUSTOMER ||--o{ PURCHASE : makes
    PURCHASE ||--|{ TICKET : contains
    MOVIE ||--o{ TICKET : assigned_to

    CUSTOMER {
        long id PK
        string email UK
        string phone
        string firstName
        string lastName
        string password
        boolean active
    }

    MOVIE {
        long id PK
        string title
        string description
        string imageUrl
        string rating
        boolean active
    }

    PURCHASE {
        long id PK
        long customer_id FK
        datetime purchaseDate
        double totalAmount
        string paymentStatus
    }

    TICKET {
        long id PK
        long purchase_id FK
        long movie_id FK
        integer quantity
    }
```

## Funcionalidades Desarrolladas
1. **Administración de Películas:** CRUD completo e inhabilitación lógica.
2. **Gestión de Imágenes:** Mock de servicio Cloud (StorageService) para carga de imágenes.
3. **Registro de Clientes:** Almacenamiento seguro de contraseñas con BCrypt.
4. **Compra de Entradas:** Proceso transaccional que incluye selección de tickets, cálculo de total y simulación de pago.
5. **Confirmación:** Servicio de Email (Mock con Logs) para confirmar compras.

## Decisiones Técnicas y Justificación
- **Java 17 & Spring Boot 3:** Uso de versiones LTS para estabilidad y acceso a características modernas como Records (aunque se usó Lombok para mayor flexibilidad en este MVP).
- **MapStruct:** Selección por rendimiento (generación de código en tiempo de compilación) frente a Reflection.
- **BCrypt:** Estándar de la industria para hashing de contraseñas.
- **H2 Database:** Base de datos en memoria para facilitar la ejecución local sin dependencias externas.
- **Mocks (Storage/Mail):** Permiten demostrar la lógica de integración sin requerir credenciales reales de AWS/SMTP.

## Instrucciones de Ejecución
1. Navegar a la carpeta `backend`.
2. Ejecutar `./mvnw spring-boot:run` (o `mvn spring-boot:run` si Maven está instalado globalmente).
3. El API estará disponible en `http://localhost:8080`.
4. La consola de H2 se encuentra en `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:cinemadb`).

## Suposiciones Realizadas
- El precio de las entradas es fijo para el MVP ($10,000 COP).
- La seguridad está configurada en modo `permitAll()` para facilitar las pruebas del API, pero con `BCryptPasswordEncoder` configurado para producción.
- El almacenamiento de imágenes retorna URLs simuladas.
