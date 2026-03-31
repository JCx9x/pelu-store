# 🧠 Contexto del Proyecto — Ecommerce Peluquería

## 📌 Objetivo del proyecto

Este proyecto consiste en desarrollar un **ecommerce básico pero profesional** para una **peluquería**, donde se venderán productos como:

* Champús
* Mascarillas
* Tintes
* Cepillos
* Secadores
* Otros productos capilares

El objetivo es construir una base **realista, mantenible y extensible**, evitando sobreingeniería.

---

# ⚙️ Stack Tecnológico

El proyecto debe usar obligatoriamente:

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* PostgreSQL
* Maven
* Hibernate Validator
* JUnit 5 + Mockito

---

# 🏗️ Arquitectura

## Enfoque

Se debe utilizar **arquitectura hexagonal (Ports & Adapters)**.

## Estructura base

Separar claramente en:

* `domain`
* `application`
* `infrastructure`

## Reglas clave

* El **dominio no depende de frameworks**
* Los **casos de uso contienen la lógica de negocio**
* Los **adaptadores implementan los puertos**
* Los **controladores solo orquestan (sin lógica de negocio)**
* No exponer entidades JPA directamente

---

# 🚫 Restricciones importantes

No usar:

* Microservicios
* Kafka
* CQRS
* Event Sourcing
* Arquitecturas complejas innecesarias
* DDD extremo artificial

👉 Esto es un **monolito modular limpio**, no un sistema enterprise gigante.

---

# 🧩 Módulos del sistema

El sistema debe dividirse en módulos funcionales:

* `product`
* `category`
* `cart`
* `order`
* `user`
* `auth`
* `inventory`
* `payment`
* `common`

---

# 🧠 Dominio del negocio

## Entidades principales

El sistema debe contemplar al menos:

* Product
* Category
* Cart
* CartItem
* Order
* OrderItem
* User
* Payment
* InventoryItem

## Conceptos clave

* Productos con stock
* Carrito mutable
* Pedido generado desde carrito
* Estados de pedido
* Usuarios con roles
* Pagos desacoplados (preparado para Stripe)

---

# 🔥 Funcionalidades mínimas

## Catálogo

* Listar productos
* Ver detalle de producto
* CRUD de productos (admin)
* Categorías
* Stock
* Precio

## Carrito

* Crear carrito
* Añadir productos
* Eliminar productos
* Modificar cantidades
* Calcular total

## Pedidos

* Crear pedido desde carrito
* Estados:

  * PENDING
  * PAID
  * SHIPPED
  * DELIVERED
  * CANCELLED
* Consultar pedidos
* Ver detalle

## Usuarios

* Registro
* Login
* Roles:

  * CUSTOMER
  * ADMIN

## Inventario

* Validar stock disponible
* Descontar stock en pedido

## Pagos

* Diseñar para integración futura con Stripe
* Implementación inicial mock

---

# 🔐 Seguridad

* Spring Security obligatorio
* JWT recomendado
* Endpoints públicos:

  * login
  * register
  * catálogo
* Endpoints protegidos:

  * carrito
  * pedidos
* Endpoints admin:

  * gestión de productos

---

# 🌐 API REST

## Convenciones

* Prefijo: `/api/v1`
* DTOs separados de entidades
* Validaciones con Hibernate Validator
* Manejo global de errores
* Respuestas HTTP correctas

## Ejemplos

* `/api/v1/products`
* `/api/v1/categories`
* `/api/v1/carts`
* `/api/v1/orders`
* `/api/v1/auth`
* `/api/v1/users`

---

# 🗄️ Base de datos

* PostgreSQL
* Entidades JPA
* Relaciones bien definidas
* Campos recomendados:

  * `createdAt`
  * `updatedAt`
* Preparado para crecimiento

---

# 🧪 Testing

* JUnit 5
* Mockito
* Tests de:

  * casos de uso
  * servicios
  * controladores (básicos)

---

# 🧱 Estilo de código

* Código limpio y legible
* Clases cohesionadas
* Responsabilidades claras
* Evitar:

  * clases gigantes
  * lógica en controladores
  * anemismo excesivo

---

# 🎯 Filosofía del proyecto

Este proyecto debe ser:

* Pragmático
* Mantenible
* Escalable de forma razonable
* Entendible por un desarrollador Java

👉 Priorizar siempre:
**claridad > complejidad**

---

# 📦 Forma de trabajar esperada

El desarrollo debe hacerse por fases:

## Fase 1

* Arquitectura
* Estructura de paquetes

## Fase 2

* Base del proyecto
* Configuración inicial

## Fase 3

* Módulo `product` completo (referencia)

## Fase 4

* Resto de módulos

---

# ⚠️ Reglas clave para el desarrollo

* Indicar siempre en qué paquete va cada clase
* Generar código real, no pseudocódigo
* Evitar explicaciones largas innecesarias
* Tomar decisiones pragmáticas
* Justificar decisiones solo si es relevante

---

# 🚀 Objetivo final

Construir un backend de ecommerce que:

* funcione
* esté bien estructurado
* sea mantenible por un desarrollador Java
* permita crecer sin rehacer todo

---

**Empieza siempre por arquitectura + estructura antes de implementar código.**
