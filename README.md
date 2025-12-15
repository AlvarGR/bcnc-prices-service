# BCNC Prices Service

Aplicación desarrollada como prueba técnica para BCNC, usando:

- Java 17
- Spring Boot 3.4.12
- Maven
- H2 (base de datos en memoria)
- Arquitectura Hexagonal
- REST API

## 1. Estructura del proyecto


```bash
com.bcnc.prices
│
├── PricesApplication.java
├── application/dto → DTOs de salida
├── domain/model → Entidades de dominio
├── domain/port → Interfaces (puertos) del dominio
├── domain/service → Lógica de negocio
├── infrastructure
│ ├── adapter/in → Controllers REST
│ ├── adapter/out → Adaptadores de persistencia
│ ├── persistence/entity → Entidades JPA
│ ├── persistence/repository → Repositorios Spring Data
│ └── config → Inicialización de datos
└── exception → Excepciones personalizadas
```
---

## 2. Funcionalidad

- Endpoint REST:

GET /api/prices?date=YYYY-MM-DDTHH:mm:ss&productId={id}&brandId={id}


- Parámetros de entrada:
  - `date` → Fecha y hora de aplicación del precio
  - `productId` → ID del producto
  - `brandId` → ID de la cadena
- Retorna:
  - `productId`
  - `brandId`
  - `priceList`
  - `startDate`
  - `endDate`
  - `price`

- La aplicación aplica la **prioridad** si hay varias tarifas coincidentes.

---

## 3. Base de datos

- H2 en memoria
- Inicialización automática con los datos de ejemplo
- Consola H2 disponible en: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:pricesdb`
  - Usuario: `sa`
  - Contraseña: `(vacía)`

---

## 4. Ejecutar la aplicación

### Desde Eclipse
1. Importar proyecto Maven
1. Ejecutar `PricesApplication.java` → Run as Spring Boot App

### Desde consola

mvn spring-boot:run


---

##  5. Ejecutar la aplicación



### Desde Eclipse

- Botón derecho sobre src/test/java → Run As → JUnit Test

### Desde consola

 - mvn test

---

## 6. Ejemplo de peticion al endpoint 

	`http://localhost:8080/api/prices?date=2020-06-14T10:00:00&productId=12345&brandId=2`

--- 




