# Reto UD4 - Persistencia y operaciones CRUD mediante ORM (La Tienda del Pueblo)

Proyecto Java con Maven desarrollado para incorporar **Hibernate ORM** sobre la base de datos relacional **MySQL** (`tienda_ropa`), sustituyendo las sentencias SQL manuales de JDBC por el mapeo objeto-relacional, consultas HQL y control de transacciones.

---

## 1. Estructura del Proyecto

```text
reto-tienda-ropa-orm/
├── evidencias/
│   ├── 01_listar_productos.png
│   ├── 02_buscar_id.png
│   ├── 03_crear_producto.png
│   ├── 04_modificar_producto.png
│   ├── 05_eliminar_producto.png
│   ├── 06_contar_productos.png
│   ├── 07_productos_categoria.png
│   ├── 08.1_buscar_nombre.png
│   ├── 08.2_buscar_nombre.png
│   ├── 09_transaccion_correcta.png
│   ├── 10_transaccion_rollback.png
│   └── 11_salir.png
├── src/main/java/es/plaiaundi/reto/orm/
│   ├── Main.java
│   ├── models/
│   │   ├── Categoria.java
│   │   └── Producto.java
│   ├── repositories/
│   │   └── TiendaRepository.java
│   ├── services/
│   │   └── TiendaService.java
│   └── utils/
│       └── HibernateUtil.java
├── src/main/resources/
│   └── hibernate.cfg.xml
├── pom.xml
├── tienda_ropa.sql
└── UD4-ORM-RETO.md
```

---

## 2. Entidades Seleccionadas y Mapeo ORM

Se han seleccionado las dos entidades principales relacionadas del modelo de datos (`1:N`), mapeadas mediante anotaciones de `javax.persistence` y registradas en `hibernate.cfg.xml` con `hibernate.hbm2ddl.auto=validate` para trabajar sobre el esquema existente sin alterar los registros previos:

* **`Categoria` (`categorias`)**:
  * `@Id` y `@GeneratedValue(strategy = GenerationType.IDENTITY)` en el atributo `id`.
  * `@Column` para asociar `nombreEs` con `nombre_es` y `nombreEu` con `nombre_eu`.
  * `@OneToMany(mappedBy = "categoria")` sobre la lista `productos` para representar el lado `1` de la relación.

* **`Producto` (`productos`)**:
  * `@Id` y `@GeneratedValue(strategy = GenerationType.IDENTITY)` en el atributo `id`.
  * Mapeo directo de `codigo`, `precio` (`BigDecimal`) y `stock`, y anotación `@Column` para `nombre_es` y `nombre_eu`.
  * `@ManyToOne` junto con `@JoinColumn(name = "categoria_id")` sobre el atributo `categoria` para enlazar la clave foránea con `categorias(id)`.

---

## 3. Funcionalidades Desarrolladas

La aplicación mantiene la separación de responsabilidades en tres capas (`Main` $\rightarrow$ `TiendaService` $\rightarrow$ `TiendaRepository`):

* **Operaciones CRUD sobre `Producto` (`TiendaRepository`)**:
  * **Create:** `session.persist(producto)` almacenando el nuevo registro y recuperando su `id` autogenerado.
  * **Read:** `session.get(Producto.class, id)` para búsqueda por clave primaria y consulta HQL `"from Producto order by id"` para el listado completo.
  * **Update:** carga de la entidad en sesión y modificación de `precio` y `stock` mediante sus setters para que Hibernate sincronice los cambios al confirmar la transacción.
  * **Delete:** recuperación por ID y eliminación con `session.remove(producto)`.
  * **Count:** consulta HQL `"select count(p) from Producto p"` para obtener el total de artículos.

* **Consultas relacionadas y reglas de negocio (`TiendaService` y `TiendaRepository`)**:
  * Filtrado de productos asociados a una categoría concreta mediante HQL (`"from Producto where categoria.id = :catId order by id"`).
  * Búsqueda parcial por nombre en español o euskera usando parámetros nombrados (`like :texto`).
  * Validación previa en el servicio para impedir precios menores o iguales a `0`, stock negativo o categorías inexistentes.

---

## 4. Operación Transaccional

En `TiendaService.crearCategoriaConProductos(...)` se ha implementado una operación atómica que abre una sesión y una transacción (`session.beginTransaction()`) para registrar una nueva `Categoria` junto con una lista de nuevos `Producto` asociados:

* **Caso correcto (`commit`):** Cuando todos los productos cumplen las validaciones de negocio, se confirma la transacción (`tx.commit()`) y quedan persistidos tanto la categoría como sus artículos.
* **Caso con error (`rollback`):** Si uno de los productos de la lista incumple las reglas (por ejemplo, precio negativo), se captura la excepción y se ejecuta `tx.rollback()`, revirtiendo también la inserción de la categoría y de los productos anteriores para no dejar datos parciales en MySQL.

---

## 5. Problemas Encontrados y Soluciones

* **Validación de tipo en columna `precio` (`SchemaManagementException`):** Al activar `hibernate.hbm2ddl.auto=validate`, Hibernate detectó una discrepancia entre `double` en Java y `DECIMAL(10,2)` en MySQL; se resolvió cambiando el atributo `precio` a `java.math.BigDecimal`.
* **Compatibilidad de paquetes JPA/Hibernate:** Se configuró `hibernate-core` en su versión `5.6.15.Final` para mantener la compatibilidad con las anotaciones `javax.persistence` y el dialecto `MySQL8Dialect`.
* **Preservación de datos iniciales en MySQL:** Al reutilizar la base de datos `tienda_ropa` del laboratorio JDBC, se estableció `hibernate.hbm2ddl.auto` en modo `validate` en lugar de `create` para evitar el borrado automático de las tablas existentes.

---

## 6. Evidencias de Ejecución

### 1. Listado completo de productos (Read)
![Listado completo de productos](evidencias/01_listar_productos.png)

### 2. Búsqueda de producto por ID (Read)
![Busqueda por ID](evidencias/02_buscar_id.png)

### 3. Creación de nuevo producto (Create)
![Crear producto](evidencias/03_crear_producto.png)

### 4. Modificación de precio y stock (Update)
![Modificar producto](evidencias/04_modificar_producto.png)

### 5. Eliminación de producto (Delete)
![Eliminar producto](evidencias/05_eliminar_producto.png)

### 6. Conteo total de productos (Count)
![Contar productos](evidencias/06_contar_productos.png)

### 7. Consulta de productos por categoría (Relación 1:N)
![Productos por categoria](evidencias/07_productos_categoria.png)

### 8. Búsqueda parcial por nombre (HQL con parámetros)
![Busqueda por nombre - consulta](evidencias/08.1_buscar_nombre.png)
![Busqueda por nombre - resultados](evidencias/08.2_buscar_nombre.png)

### 9. Transacción correcta (Commit)
![Transaccion correcta](evidencias/09_transaccion_correcta.png)

### 10. Transacción fallida con reversión (Rollback)
![Transaccion con rollback](evidencias/10_transaccion_rollback.png)

### 11. Salida de la aplicación
![Salida del programa](evidencias/11_salir.png)