package es.plaiaundi.reto.orm.services;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import es.plaiaundi.reto.orm.models.Categoria;
import es.plaiaundi.reto.orm.models.Producto;
import es.plaiaundi.reto.orm.repositories.TiendaRepository;
import es.plaiaundi.reto.orm.utils.HibernateUtil;

// Capa de logica de negocio, validaciones y operaciones transaccionales
public class TiendaService {

    private TiendaRepository repositorio = new TiendaRepository();

    public int crearProducto(String codigo, String nombreEs, String nombreEu, BigDecimal precio, int stock, int categoriaId) {
        comprobarDatos(codigo, nombreEs, precio, stock);

        // Comprobamos que la categoria exista antes de guardar el producto
        Categoria categoria = repositorio.buscarCategoriaPorId(categoriaId);
        if (categoria == null) {
            throw new IllegalArgumentException("No existe la categoria con ID " + categoriaId);
        }

        Producto producto = new Producto(codigo, nombreEs, nombreEu, precio, stock, categoria);
        return repositorio.insertarProducto(producto);
    }

    public List<Producto> listarProductos() {
        return repositorio.listarProductos();
    }

    public Producto buscarPorId(int id) {
        return repositorio.buscarProductoPorId(id);
    }

    public boolean modificarProducto(int id, BigDecimal nuevoPrecio, int nuevoStock) {
        if (nuevoPrecio == null || nuevoPrecio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio tiene que ser mayor que 0.");
        }
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        return repositorio.actualizarProducto(id, nuevoPrecio, nuevoStock);
    }

    public boolean eliminarProducto(int id) {
        return repositorio.eliminarProducto(id);
    }

    public long totalProductos() {
        return repositorio.contarProductos();
    }

    public List<Categoria> listarCategorias() {
        return repositorio.listarCategorias();
    }

    public List<Producto> productosPorCategoria(int categoriaId) {
        if (repositorio.buscarCategoriaPorId(categoriaId) == null) {
            throw new IllegalArgumentException("No existe la categoria con ID " + categoriaId);
        }
        return repositorio.buscarProductosPorCategoria(categoriaId);
    }

    public List<Producto> buscarPorNombre(String texto) {
        return repositorio.buscarProductosPorNombre(texto);
    }

    // Operacion transaccional: guarda una categoria nueva y todos sus productos en una sola transaccion.
    // Si algun producto falla la validacion o da error en BD, se hace rollback y no se guarda nada.
    public void crearCategoriaConProductos(Categoria categoria, List<Producto> productos) {
        if (categoria.getNombreEs() == null || categoria.getNombreEs().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoria es obligatorio.");
        }

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaccion = session.beginTransaction();
        try {
            session.persist(categoria);

            for (Producto p : productos) {
                comprobarDatos(p.getCodigo(), p.getNombreEs(), p.getPrecio(), p.getStock());
                p.setCategoria(categoria);
                session.persist(p);
            }

            transaccion.commit();
        } catch (RuntimeException e) {
            if (transaccion.isActive()) {
            	transaccion.rollback();
            }
            throw new RuntimeException("Transaccion cancelada (rollback): " + e.getMessage());
        } finally {
            session.close();
        }
    }

    // Reglas basicas de validacion para los productos
    private void comprobarDatos(String codigo, String nombreEs, BigDecimal precio, int stock) {
        if (codigo == null || codigo.isEmpty() || nombreEs == null || nombreEs.isEmpty()) {
            throw new IllegalArgumentException("El codigo y el nombre son obligatorios.");
        }
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio tiene que ser mayor que 0.");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }
}