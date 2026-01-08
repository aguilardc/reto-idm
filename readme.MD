# Documentación de API - Challenge Técnico (Microservicios Reactivos)

Este proyecto consta de dos microservicios desarrollados con **Spring Boot 3 + WebFlux (Java 17)** implementando Arquitectura Hexagonal y comunicación asíncrona no bloqueante.

## 🔗 Enlaces Rápidos (Swagger UI)

Una vez iniciados los servicios, puedes acceder a la documentación interactiva OpenAPI:

| Microservicio | Puerto | Swagger UI URL |
| :--- | :--- | :--- |
| **Products Service** | `8080` | [http://localhost:8080/webjars/swagger-ui/index.html](http://localhost:8080/webjars/swagger-ui/index.html) |
| **Orders Service** | `8081` | [http://localhost:8081/webjars/swagger-ui/index.html](http://localhost:8081/webjars/swagger-ui/index.html) |

---

## 📦 1. Microservicio de Productos (ms-products)
* **Base URL:** `http://localhost:8080`
* **Responsabilidad:** Gestión del catálogo de productos e inventario.

### 🔹 Listar todos los productos
Obtiene el catálogo completo disponible.

* **Método:** `GET`
* **Ruta:** `/api/products`
* **Respuesta Exitosa (200 OK):**

```json
[
  {
    "id": 1,
    "name": "Laptop Gamer HP",
    "price": 2500.00,
    "stock": 10
  },
  {
    "id": 2,
    "name": "Mouse Logitech",
    "price": 25.50,
    "stock": 50
  }
]
```

### 🔹 Obtener producto por ID
Busca el detalle de un producto específico.


* **Método:** `GET`
* **Ruta:** `/api/products/{id}`
* **Respuesta Exitosa (200 OK):**

```json
{
  "id": 1,
  "name": "Laptop Gamer HP",
  "price": 2500.00,
  "stock": 10
}
```
* **Error (404 Not Found): Si el ID no existe.**

## 🛒 2. Microservicio de Pedidos (ms-orders)

* **Base URL:** `http://localhost:8081`
* **Responsabilidad:** Creación de órdenes de compra. Se comunica internamente con ms-products mediante WebClient para validar stock y precios.

### 🔹 Crear una Orden
Genera una nueva compra. Valida stock en tiempo real.

* **Método:** `POST`
* **Ruta:** `/api/orders`
* **Cuerpo de la Petición (Request Body):**
```json
{
  "productId": 1,
  "quantity": 2
}
```
* **Respuesta Exitosa (201 Created):**
```json
{
  "id": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2,
      "subtotal": 5000.00
    }
  ],
  "total": 5000.00
}
```
* **Error de Negocio (400 Bad Request):**
* * Si el producto no existe.
* * Si la cantidad solicitada es mayor al stock disponible.

```json
{
  "code": 400,
  "message": "Stock insuficiente"
}
```
### 🔹 Listar Historial de Órdenes
Muestra todas las órdenes creadas con sus respectivos ítems.

* **Método:** `GET`
* **Ruta:** `/api/orders`
* **Respuesta Exitosa (200 OK):**
```json
[
  {
    "id": 1,
    "items": [
      {
        "productId": 1,
        "quantity": 2,
        "subtotal": 5000.00
      }
    ],
    "total": 5000.00
  },
  {
    "id": 2,
    "items": [
       {
        "productId": 2,
        "quantity": 1,
        "subtotal": 25.50
      }
    ],
    "total": 25.50
  }
]
```
##  🛠 Tecnologías Utilizadas
* Java 17 (Records, Pattern Matching)
* Spring Boot 3
* Spring WebFlux (Netty Server)
* Spring Data R2DBC (Repositorios Reactivos)
* H2 Database (Memoria)
* WebClient (Cliente HTTP Reactivo)
* OpenAPI (SpringDoc) (Documentación)
* JUnit 5 + Mockito (Testing)