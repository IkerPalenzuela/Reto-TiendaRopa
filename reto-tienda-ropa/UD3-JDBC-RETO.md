# Reto UD3 - Acceso a Datos con JDBC (La Tienda del Pueblo)

Proyecto Java con Maven desarrollado para conectar la base de datos relacional **MySQL** de **La Tienda del Pueblo** mediante **JDBC**. El objetivo es migrar el catálogo original en XML (`productos.xml`) a un modelo relacional normalizado e implementar una aplicación de consola estructurada siguiendo el patrón **DAO** con consultas parametrizadas.

---

## 1. Estructura del Proyecto

El proyecto sigue una arquitectura separada por capas dentro de `reto-tienda-ropa/`:

```text
reto-tienda-ropa/
├── evidencias/                                  # Capturas de ejecución de cada opción del menú
│   ├── 01_listar_productos.png
│   ├── 02_join_categorias.png
│   ├── 03_buscar_id.png
│   ├── 04_buscar_nombre.png
│   ├── 05_productos_categoria.png
│   ├── 06_error_conexion.png
│   └── 07_salir.png
├── src/main/java/es/plaiaundi/reto/jdbc/
│   ├── Main.java                                # Menú interactivo por consola y gestión de entrada/salida
│   ├── dao/
│   │   └── TiendaDAO.java                       # Consultas SQL (PreparedStatement, JOIN, LIKE) y mapeo
│   ├── models/
│   │   ├── Categoria.java                       # Clase entidad para la tabla categorias
│   │   └── Producto.java                        # Clase entidad para la tabla productos
│   └── utils/
│       └── ConexionBD.java                      # Gestión centralizada de la conexión con MySQL
├── src/main/resources/
│   ├── db.properties                            # Credenciales locales (ignorado por Git)
│   └── db.properties.example                    # Plantilla de configuración para el repositorio
├── pom.xml                                      # Configuración de Maven y dependencia mysql-connector-java
├── tienda_ropa.sql                              # Script DDL y DML con las tablas y los 12 productos
└── UD3-JDBC-RETO.md                             # Documentación técnica y evidencias del reto
```

---

## 2. Modelo de Base de Datos (`tienda_ropa`)

La base de datos está compuesta por dos tablas relacionadas mediante integridad referencial (**1:N**):

* **`categorias`**: Almacena las familias de ropa (`id`, `nombre_es`, `nombre_eu`).
* **`productos`**: Almacena los 12 artículos del catálogo (`id`, `codigo`, `nombre_es`, `nombre_eu`, `precio`, `stock`, `categoria_id`), vinculando cada prenda con su categoría mediante la clave foránea `categoria_id` hacia `categorias(id)`.

---

## 3. Requisitos y Configuración del Entorno

* **Lenguaje:** Java 17
* **Gestor de dependencias:** Maven (`mysql-connector-java` versión `8.0.33`)
* **Motor de base de datos:** MySQL 8+

### Pasos para poner en marcha el proyecto

1. **Crear la base de datos:** Abrir `tienda_ropa.sql` en MySQL Workbench y ejecutarlo completo para crear el esquema `tienda_ropa`, las tablas y los registros iniciales.
2. **Configurar credenciales:** Por seguridad, `src/main/resources/db.properties` está excluido en el `.gitignore` para no exponer contraseñas en GitHub. Copia `db.properties.example` como `db.properties` y completa los datos de acceso:

```properties
db.url=jdbc:mysql://localhost:3306/tienda_ropa?sslMode=DISABLED&allowPublicKeyRetrieval=true
db.user=dam
db.password=Dam2026!
```

3. **Ejecutar la aplicación:** Lanzar la clase `es.plaiaundi.reto.jdbc.Main` como *Java Application*.

---

## 4. Consultas SQL Implementadas (`TiendaDAO`)

Todas las operaciones de acceso a datos emplean **`try-with-resources`** para asegurar el cierre automático de `Connection`, `PreparedStatement` y `ResultSet`, y utilizan parámetros posicionales (`?`) para prevenir inyección SQL.

### 4.1. Listado completo de productos (tabla principal)
Recupera todos los registros de la tabla `productos` ordenados por su identificador:
```sql
SELECT id, codigo, nombre_es, nombre_eu, precio, stock, categoria_id 
FROM productos 
ORDER BY id;
```

### 4.2. Listado de productos con su categoría (`INNER JOIN`)
Combina las tablas `productos` y `categorias` mediante su clave foránea para mostrar el nombre de la categoría en español y euskera junto a cada artículo:
```sql
SELECT p.id, p.codigo, p.nombre_es, p.nombre_eu, p.precio, p.stock,
       p.categoria_id, c.nombre_es AS categoria_es, c.nombre_eu AS categoria_eu
FROM productos p 
JOIN categorias c ON c.id = p.categoria_id
ORDER BY c.id, p.id;
```

### 4.3. Búsqueda de producto por identificador (`WHERE p.id = ?`)
Consulta parametrizada por clave primaria que devuelve el producto correspondiente o una lista vacía si el ID no existe:
```sql
SELECT p.id, p.codigo, p.nombre_es, p.nombre_eu, p.precio, p.stock,
       p.categoria_id, c.nombre_es AS categoria_es, c.nombre_eu AS categoria_eu
FROM productos p 
JOIN categorias c ON c.id = p.categoria_id
WHERE p.id = ?;
```

### 4.4. Búsqueda parcial por nombre (`LIKE`)
Filtra los productos cuyo nombre en español o en euskera contenga la cadena introducida por teclado (`%texto%`):
```sql
SELECT p.id, p.codigo, p.nombre_es, p.nombre_eu, p.precio, p.stock,
       p.categoria_id, c.nombre_es AS categoria_es, c.nombre_eu AS categoria_eu
FROM productos p 
JOIN categorias c ON c.id = p.categoria_id
WHERE p.nombre_es LIKE ? OR p.nombre_eu LIKE ? 
ORDER BY p.id;
```

### 4.5. Listado de categorías disponibles
Obtiene todas las categorías registradas para mostrarlas al usuario antes de filtrar por categoría:
```sql
SELECT id, nombre_es, nombre_eu 
FROM categorias 
ORDER BY id;
```

### 4.6. Filtrado de productos por categoría (`JOIN` + `WHERE`)
Devuelve todos los productos pertenecientes al identificador de categoría seleccionado:
```sql
SELECT p.id, p.codigo, p.nombre_es, p.nombre_eu, p.precio, p.stock,
       p.categoria_id, c.nombre_es AS categoria_es, c.nombre_eu AS categoria_eu
FROM productos p 
JOIN categorias c ON c.id = p.categoria_id
WHERE p.categoria_id = ? 
ORDER BY p.id;
```

---

## 5. Evidencias de Ejecución

### Opción 1: Listado de todos los productos
![Listado completo de productos](evidencias/01_listar_productos.png)

### Opción 2: Productos con su categoría (`INNER JOIN`)
![Productos con categoria](evidencias/02_join_categorias.png)

### Opción 3: Búsqueda por ID (con resultado y sin resultados)
![Busqueda por ID](evidencias/03_buscar_id.png)

### Opción 4: Búsqueda parametrizada por nombre (`LIKE`)
![Busqueda por nombre](evidencias/04_buscar_nombre.png)

### Opción 5: Consulta de productos por categoría
![Productos por categoria](evidencias/05_productos_categoria.png)

### Opción 6: Control de error de conexión (`SQLException`)
Captura de excepción controlada al intentar conectar con una contraseña incorrecta, mostrando el `SQLState` y el mensaje sin interrumpir la ejecución del menú:
![Control de error de conexion](evidencias/06_error_conexion.png)

### Opción 0: Salida del programa
![Salida del programa](evidencias/07_salir.png)