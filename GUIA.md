# PeluStore — Guía de uso

Tienda online de productos capilares profesionales. Backend en Spring Boot, frontend en Next.js 16.

---

## Índice

1. [Arrancar la aplicación](#1-arrancar-la-aplicación)
2. [Registro e inicio de sesión](#2-registro-e-inicio-de-sesión)
3. [Panel de administración](#3-panel-de-administración)
   - [Crear una categoría](#31-crear-una-categoría)
   - [Crear un producto](#32-crear-un-producto)
   - [Editar un producto](#33-editar-un-producto)
   - [Eliminar productos y categorías](#34-eliminar-productos-y-categorías)
4. [Flujo de compra (cliente)](#4-flujo-de-compra-cliente)
   - [Explorar el catálogo](#41-explorar-el-catálogo)
   - [Añadir al carrito](#42-añadir-al-carrito)
   - [Checkout](#43-checkout)
   - [Consultar pedidos](#44-consultar-pedidos)
5. [Referencia de campos](#5-referencia-de-campos)
6. [Roles de usuario](#6-roles-de-usuario)

---

## 1. Arrancar la aplicación

### Backend (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run
```

El API queda disponible en `http://localhost:8080`.

### Frontend (Next.js)

```bash
cd frontend
npm install
npm run dev
```

La tienda queda disponible en `http://localhost:3000`.

> También puedes usar Docker Compose desde la raíz del proyecto:
> ```bash
> docker compose up
> ```

---

## 2. Registro e inicio de sesión

### Registrarse como cliente

1. Accede a `http://localhost:3000/register`
2. Rellena: **Nombre**, **Apellido**, **Email** y **Contraseña**
3. Pulsa **Crear cuenta**
4. Serás redirigido al login para iniciar sesión

### Iniciar sesión

1. Accede a `http://localhost:3000/login`
2. Introduce tu **Email** y **Contraseña**
3. Pulsa **Entrar**

> El token de sesión se guarda en `localStorage`. Si cierras el navegador, la sesión persiste hasta que pulses **Salir** en la barra de navegación.

---

## 3. Panel de administración

Solo accesible para usuarios con rol `ADMIN`. La URL es `http://localhost:3000/admin`.

> **Importante:** Las categorías deben crearse antes que los productos, ya que cada producto requiere una categoría asignada.

### 3.1 Crear una categoría

1. Entra al panel de administración → pestaña **Categorías**
2. Pulsa **Nueva categoría**
3. Rellena el formulario:

| Campo | Descripción | Ejemplo |
|---|---|---|
| **Nombre** | Nombre visible de la categoría | `Mascarillas` |
| **Slug** | Se genera automáticamente al escribir el nombre. Identificador único en la URL | `mascarillas` |
| **Descripción** | Texto descriptivo (opcional) | `Tratamientos intensivos` |

4. Pulsa **Crear categoría**

> El slug se genera automáticamente al escribir el nombre. Puedes modificarlo manualmente antes de guardar si lo necesitas.

---

### 3.2 Crear un producto

1. Entra al panel de administración → pestaña **Productos**
2. Pulsa **Nuevo producto**
3. Rellena el formulario:

| Campo | Descripción | Ejemplo |
|---|---|---|
| **Nombre** | Nombre del producto | `Mascarilla Reparadora Keratina` |
| **Slug** | Se genera automáticamente. Usado en la URL del producto | `mascarilla-reparadora-keratina` |
| **Descripción** | Descripción detallada del producto (opcional) | `Tratamiento intensivo para cabello dañado` |
| **Precio (€)** | Precio en euros, acepta decimales | `29.99` |
| **Estado** | `Activo` → visible y comprable. `Inactivo` → oculto del catálogo | `Activo` |
| **Categoría** | Categoría a la que pertenece el producto | `Mascarillas` |
| **URLs de imágenes** | Una o varias URLs de imágenes separadas por coma | `https://ejemplo.com/img1.jpg, https://ejemplo.com/img2.jpg` |

4. Pulsa **Crear producto**

> Si no añades imagen, el producto mostrará un icono genérico en el catálogo.

---

### 3.3 Editar un producto

1. En la pestaña **Productos**, localiza el producto en la tabla
2. Pulsa el icono del **lápiz** (✏️) en la columna de acciones
3. Se abre el mismo formulario con los datos actuales
4. Modifica los campos que necesites
5. Pulsa **Actualizar producto**

> El slug **no se regenera automáticamente** al editar el nombre, para no romper URLs existentes. Si necesitas cambiarlo, modifícalo manualmente.

---

### 3.4 Eliminar productos y categorías

- **Producto:** pulsa el icono de **papelera** (🗑️) en la fila del producto → confirma en el diálogo
- **Categoría:** pulsa la **papelera** en la fila de la categoría → confirma en el diálogo

> No es posible recuperar un elemento eliminado. Si solo quieres ocultarlo temporalmente, cambia el estado del producto a **Inactivo** en lugar de eliminarlo.

---

## 4. Flujo de compra (cliente)

### 4.1 Explorar el catálogo

- **Página principal** (`/`): muestra los 8 primeros productos disponibles
- **Catálogo completo** (`/products`): lista todos los productos con filtro por categoría en el panel lateral izquierdo
- **Ficha de producto** (`/products/[slug]`): detalle con imagen, descripción, precio y selector de cantidad

### 4.2 Añadir al carrito

> Es necesario haber iniciado sesión para poder añadir productos al carrito.

**Desde el catálogo:** pulsa el botón **Añadir** en la tarjeta del producto.

**Desde la ficha de producto:**
1. Selecciona la **cantidad** con los botones `+` / `−` (máximo 10 unidades)
2. Pulsa **Añadir al carrito**

El icono del carrito en la barra de navegación muestra el número de artículos acumulados.

### 4.3 Checkout

1. Accede al carrito (`/cart`) y revisa los artículos
2. Pulsa **Ir a pagar** en el resumen
3. Rellena la dirección de envío:

| Campo | Ejemplo |
|---|---|
| Calle y número | `Calle Mayor 12, 3ºA` |
| Ciudad | `Madrid` |
| Código postal | `28001` |
| País | `España` |

4. Pulsa **Confirmar pedido**
5. Serás redirigido al detalle del pedido creado

> El carrito se vacía automáticamente tras confirmar el pedido.

### 4.4 Consultar pedidos

Accede a **Mis pedidos** (`/orders`) desde la barra de navegación para ver el historial completo con fecha, total y estado de cada pedido.

**Estados posibles de un pedido:**

| Estado | Significado |
|---|---|
| `PENDING` | Pedido recibido, pendiente de pago |
| `PAID` | Pago confirmado |
| `SHIPPED` | Pedido enviado |
| `DELIVERED` | Pedido entregado |
| `CANCELLED` | Pedido cancelado |

---

## 5. Referencia de campos

### Producto

| Campo | Tipo | Obligatorio | Notas |
|---|---|---|---|
| `name` | texto | Sí | Mínimo 2 caracteres |
| `slug` | texto | Sí | Solo letras minúsculas, números y guiones |
| `description` | texto | No | — |
| `price` | decimal | Sí | Debe ser mayor que 0 |
| `currency` | texto | Sí | Por defecto `EUR` |
| `status` | enum | Sí | `ACTIVE` o `INACTIVE` |
| `categoryId` | UUID | Sí | Debe existir previamente |
| `imageUrls` | lista de URLs | No | URLs separadas por coma en el formulario |

### Categoría

| Campo | Tipo | Obligatorio | Notas |
|---|---|---|---|
| `name` | texto | Sí | Mínimo 2 caracteres |
| `slug` | texto | Sí | Solo letras minúsculas, números y guiones |
| `description` | texto | No | — |

### Dirección de envío (checkout)

| Campo | Obligatorio |
|---|---|
| `street` | Sí (mínimo 3 caracteres) |
| `city` | Sí (mínimo 2 caracteres) |
| `postalCode` | Sí (mínimo 4 caracteres) |
| `country` | Sí (mínimo 2 caracteres) |

---

## 6. Roles de usuario

| Rol | Acceso |
|---|---|
| `CUSTOMER` | Registro, login, catálogo, carrito, checkout, historial de pedidos |
| `ADMIN` | Todo lo anterior + panel de administración (`/admin`) con gestión de productos y categorías |

> El registro desde la web siempre crea usuarios con rol `CUSTOMER`. Para crear un administrador sigue los pasos de la sección siguiente.

---

## 7. Crear un usuario administrador

El endpoint `/register` asigna siempre el rol `CUSTOMER`. Para obtener acceso al panel de admin hay que actuar sobre la base de datos.

### Paso 1 — Registrar el usuario

Regístrate normalmente desde `/register` o con curl:

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Angela",
    "lastName": "Ramirez",
    "email": "admin@pelustore.com",
    "password": "Admin1234!"
  }'
```

### Paso 2 — Promover a ADMIN en la base de datos

```bash
psql -U pelustore -d pelustore
```

```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'admin@pelustore.com';
```

### Paso 3 — Iniciar sesión

Accede a `/login` con las mismas credenciales. El enlace **Admin** aparecerá en la barra de navegación y podrás entrar en `http://localhost:3000/admin`.

> **Credenciales de la base de datos por defecto** (definidas en `application.yml`):
> - Host: `localhost:5432`
> - Base de datos: `pelustore`
> - Usuario: `pelustore`
> - Contraseña: `pelustore`
