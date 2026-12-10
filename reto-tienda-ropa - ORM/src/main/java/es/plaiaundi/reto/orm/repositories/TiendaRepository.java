package es.plaiaundi.reto.orm.repositories;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import es.plaiaundi.reto.orm.models.Categoria;
import es.plaiaundi.reto.orm.models.Producto;
import es.plaiaundi.reto.orm.utils.HibernateUtil;

public class TiendaRepository {

    // CREATE: guarda un producto nuevo y devuelve el ID generado por MySQL
    public int insertarProducto(Producto producto) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaccion = session.beginTransaction();
        try {
            session.persist(producto);
            transaccion.commit();
            return producto.getId();
        } catch (RuntimeException e) {
            if (transaccion.isActive()) {
            	transaccion.rollback();
            }
            throw e;
        } finally {
            session.close();
        }
    }

    // READ: busca un producto por su clave primaria (devuelve null si no existe)
    public Producto buscarProductoPorId(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Producto.class, id);
        } finally {
            session.close();
        }
    }

    // READ: recupera todos los productos usando HQL (se usa el nombre de la clase Producto)
    public List<Producto> listarProductos() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Producto order by id", Producto.class).getResultList();
        } finally {
            session.close();
        }
    }

    // UPDATE: al modificar los atributos dentro de la sesion, Hibernate hace el UPDATE al hacer commit
    public boolean actualizarProducto(int id, BigDecimal nuevoPrecio, int nuevoStock) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaccion = session.beginTransaction();
        try {
            Producto producto = session.get(Producto.class, id);
            if (producto == null) {
            	transaccion.rollback();
                return false;
            }
            producto.setPrecio(nuevoPrecio);
            producto.setStock(nuevoStock);
            transaccion.commit();
            return true;
        } catch (RuntimeException e) {
            if (transaccion.isActive()) {
            	transaccion.rollback();
            }
            throw e;
        } finally {
            session.close();
        }
    }

    // DELETE: busca el objeto y lo borra con session.remove
    public boolean eliminarProducto(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaccion = session.beginTransaction();
        try {
            Producto producto = session.get(Producto.class, id);
            if (producto == null) {
            	transaccion.rollback();
                return false;
            }
            session.remove(producto);
            transaccion.commit();
            return true;
        } catch (RuntimeException e) {
            if (transaccion.isActive()) {
            	transaccion.rollback();
            }
            throw e;
        } finally {
            session.close();
        }
    }

    // COUNT: devuelve el numero total de registros de Producto
    public long contarProductos() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("select count(p) from Producto p", Long.class).getSingleResult();
        } finally {
            session.close();
        }
    }

    // Lista todas las categorias ordenadas por ID
    public List<Categoria> listarCategorias() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Categoria order by id", Categoria.class).getResultList();
        } finally {
            session.close();
        }
    }

    // Busca una categoria por ID
    public Categoria buscarCategoriaPorId(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Categoria.class, id);
        } finally {
            session.close();
        }
    }

    // Consulta HQL navegando por la relacion categoria.id con parametro nombrado
    public List<Producto> buscarProductosPorCategoria(int categoriaId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Producto where categoria.id = :catId order by id", Producto.class)
                    .setParameter("catId", categoriaId)
                    .getResultList();
        } finally {
            session.close();
        }
    }

    // Busqueda parcial por nombre en espanol o euskera
    public List<Producto> buscarProductosPorNombre(String texto) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Producto where nombreEs like :texto or nombreEu like :texto order by id", Producto.class)
                    .setParameter("texto", "%" + texto + "%")
                    .getResultList();
        } finally {
            session.close();
        }
    }
}