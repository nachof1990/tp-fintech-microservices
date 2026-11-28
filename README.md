# TP Final - Ecosistema FinTech

Proyecto integrador de la Diplomatura en Desarrollo de Software FinTech:
IA y Microservicios.

Permite registrar, consultar y actualizar clientes, crear productos financieros
asociados a un cliente y consultar esos productos mediante comunicación
entre microservicios.

## Arquitectura

El ecosistema contiene cuatro aplicaciones independientes:

| Aplicación | Responsabilidad | Puerto |
|---|---|---|
| config-server | Entrega configuración desde un repositorio Git remoto | 8888 |
| eureka-server | Registro y descubrimiento de servicios | 8761 |
| product-service | Creación y consulta de productos por cliente | 8082 |
| customer-service | Gestión de clientes y consulta de productos mediante Feign | 8081 |

Customer-service y product-service obtienen su configuración desde Config Server
y se registran en Eureka.

Customer-service utiliza OpenFeign con el nombre lógico `product-service`,
sin configurar una URL fija para comunicarse con el servicio de productos.

Cada servicio de negocio utiliza su propia base H2 en memoria.

## Tecnologías

- Java 21.
- Spring Boot 4.1.3.
- Spring Cloud.
- Spring Cloud Config.
- Eureka Server y Eureka Client.
- OpenFeign.
- Spring Data JPA.
- H2 Database.
- Maven Wrapper.
- Postman.

Las versiones de dependencias están declaradas en el `pom.xml`
de cada aplicación.

## Organización del proyecto

- `config-server/`: servidor de configuración.
- `eureka-server/`: servidor de descubrimiento.
- `product-service/`: servicio de productos.
- `customer-service/`: servicio de clientes.
- `postman/`: colección de peticiones para pruebas manuales.

Los servicios de negocio separan controladores, lógica de negocio,
repositorios, entidades, DTOs y mappers.

Customer-service incluye excepciones propias y un manejador global
para traducirlas a respuestas HTTP.

## Repositorios

Código del ecosistema:

https://github.com/nachof1990/tp-fintech-microservices

Configuración remota:

https://github.com/nachof1990/tp-fintech-config

El repositorio de configuración contiene:

- `application.yml`: propiedades compartidas.
- `customer-service.yml`: configuración específica de clientes.
- `product-service.yml`: configuración específica de productos.

## Requisitos previos

- JDK 21.
- Git.
- Conexión a Internet para descargar dependencias y acceder a la configuración remota.
- Puertos 8888, 8761, 8082 y 8081 disponibles.
- Postman para ejecutar la colección de pruebas.

No es necesario instalar Maven globalmente: cada aplicación incluye Maven Wrapper.

La variable `JAVA_HOME` debe apuntar a la carpeta del JDK 21,
sin incluir `bin`.

## Descargar el proyecto

```powershell
git clone https://github.com/nachof1990/tp-fintech-microservices.git
cd tp-fintech-microservices
```

Config Server lee directamente el repositorio remoto de configuración.
No es necesario clonarlo para ejecutar el ecosistema.

## Orden de arranque

Ejecutar cada aplicación en una terminal diferente, desde su carpeta.
Mantener los cuatro procesos ejecutándose.

### 1. Config Server

```powershell
cd config-server
.\mvnw.cmd spring-boot:run
```

Verificar:

- http://localhost:8888/customer-service/default
- http://localhost:8888/product-service/default

En `propertySources` deben aparecer tanto el archivo específico
del servicio como el archivo compartido.

### 2. Eureka Server

Desde otra terminal en la raíz del repositorio:

```powershell
cd eureka-server
.\mvnw.cmd spring-boot:run
```

Dashboard:

http://localhost:8761

### 3. Product Service

Desde otra terminal en la raíz del repositorio:

```powershell
cd product-service
.\mvnw.cmd spring-boot:run
```

### 4. Customer Service

Desde otra terminal en la raíz del repositorio:

```powershell
cd customer-service
.\mvnw.cmd spring-boot:run
```

Esperar a que `CUSTOMER-SERVICE` y `PRODUCT-SERVICE` aparezcan
en Eureka con estado `UP`.

El descubrimiento puede tardar hasta un minuto después del arranque.

En Linux o macOS, utilizar `./mvnw spring-boot:run`
en lugar de `.\mvnw.cmd spring-boot:run`.

## Endpoints

### Customer Service - puerto 8081

| Método | Ruta | Función |
|---|---|---|
| POST | `/customers` | Registrar cliente |
| GET | `/customers/{id}` | Consultar cliente |
| PUT | `/customers/{id}` | Actualizar todos los campos del cliente |
| GET | `/customers/{customerId}/products` | Consultar productos mediante Feign |

Ejemplo de body para registrar o actualizar un cliente:

```json
{
  "name": "Ignacio Arce",
  "document": "30123456",
  "email": "nacho@example.com",
  "balance": 1000.00
}
```

El alta responde `201 Created` e incluye el identificador generado.
La consulta y actualización responden `200 OK`.

### Product Service - puerto 8082

| Método | Ruta | Función |
|---|---|---|
| POST | `/products` | Crear producto asociado a un customerId |
| GET | `/products/customer/{customerId}` | Consultar productos del cliente |

Ejemplo de body para crear un producto:

```json
{
  "type": "CUENTA",
  "description": "Caja de ahorro en pesos",
  "customerId": 1
}
```

El alta responde `201 Created`. La consulta responde `200 OK`
con una lista, que puede estar vacía.

El alta de productos guarda el `customerId` recibido;
no comprueba su existencia en customer-service.

## Manejo de errores

Customer-service comprueba que el cliente exista antes de consultar
sus productos mediante Feign.

| Situación | Respuesta |
|---|---|
| Cliente inexistente al consultar o actualizar | 404 Not Found |
| Cliente inexistente al consultar sus productos | 404 Not Found |
| Error de Feign al consultar productos | 503 Service Unavailable |
| Cliente existente sin productos | 200 OK con lista vacía |

Ejemplo de error:

```json
{
  "status": 404,
  "message": "Cliente no encontrado con id: 999999"
}
```

## Pruebas con Postman

Importar:

`postman/TP-Final-Fintech.postman_collection.json`

La colección utiliza estas variables:

| Variable | Valor |
|---|---|
| configUrl | http://localhost:8888 |
| productUrl | http://localhost:8082 |
| customerUrl | http://localhost:8081 |
| customerId | ID del cliente creado durante la prueba |

### Secuencia de prueba

1. Consultar las configuraciones remotas.
2. Crear un cliente.
3. Actualizar `customerId` en las variables de la colección con el ID recibido.
4. Consultar el cliente.
5. Actualizarlo y consultar nuevamente para verificar el cambio.
6. Crear un producto utilizando ese mismo `customerId`.
7. Consultar los productos directamente desde product-service.
8. Consultar los productos desde customer-service mediante Feign.
9. Consultar y actualizar un cliente inexistente: se espera 404.
10. Consultar productos de un cliente inexistente: se espera 404.
11. Detener product-service y consultar productos de un cliente existente:
    se espera 503.
12. Reiniciar product-service y volver a cargar sus productos.

## Persistencia y alcance

Las bases H2 son en memoria: sus datos se pierden cuando se detiene
el servicio correspondiente.

Después de reiniciar customer-service, deben volver a crearse los clientes.
Después de reiniciar product-service, deben volver a crearse los productos.

El proyecto implementa el alcance educativo del TP.
No incluye autenticación, JWT, roles ni persistencia en MySQL,
presentados como ampliaciones opcionales en la consigna.
