package es.plaiaundi.reto.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.plaiaundi.reto.jdbc.models.Categoria;
import es.plaiaundi.reto.jdbc.models.Producto;
import es.plaiaundi.reto.jdbc.utils.ConexionBD;

public class TiendaDAO {
	private static final String SQL_PRODUCTOS_BASE =
			"SELECT p.id, p.codigo, p.nombre_es, p.nombre_eu, p.precio, p.stock, "
			+ " p.categoria_id, c.nombre_es AS categoria_es, c.nombre_eu AS categoria_eu "
			+ "FROM productos p JOIN categorias c ON c.id = p.categoria_id ";
	
	// 1. Listar todas las categorias
	public List<Categoria> listarCategorias() throws SQLException {
		List<Categoria> categorias = new ArrayList<>();
		String sql = "SELECT id, nombre_es, nombre_eu FROM categorias ORDER BY id";
		
		try (Connection conexion = ConexionBD.getConexion();
			 PreparedStatement ps = conexion.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery()) {
			 
			while (rs.next()) {
				categorias.add(new Categoria(
						rs.getInt("id"),
						rs.getString("nombre_es"),
						rs.getString("nombre_eu")));
			}
		}
		return categorias;
	}
	
	// 2. Recuperar todos los registros de tabla principal (productos)
	public List<Producto> listarProductos() throws SQLException {
		List<Producto> productos = new ArrayList<>();
		String sql = "SELECT id, codigo, nombre_es, nombre_eu, precio, stock, categoria_id FROM productos ORDER BY id";
		
		try (Connection conexion = ConexionBD.getConexion();
			 PreparedStatement ps = conexion.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery()){
			
			 while (rs.next()) {
				productos.add(new Producto(
						rs.getInt("id"),
						rs.getString("codigo"),
						rs.getString("nombre_es"),
						rs.getString("nombre_eu"),
						rs.getDouble("precio"),
						rs.getInt("stock"),
						rs.getInt("categoria_id"),
						null, null));
			}
		}
		return productos;
	}
	
	// 3. Consulta combinada con JOIN (productos + categorias)
	public List<Producto>listarProductosConCategoria() throws SQLException {
		String sql = SQL_PRODUCTOS_BASE + "ORDER BY c.id, p.id";
		
		try (Connection conexion = ConexionBD.getConexion();
			 PreparedStatement ps = conexion.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery()){
			
			return mapearProductos(rs);
		}
	}
	
	// 4. Recuperar un registro por su identificador (PreparedStatement)
	public List<Producto>buscarProductoId(int idBuscado) throws SQLException {
		String sql = SQL_PRODUCTOS_BASE + "WHERE p.id = ?";
		
		try (Connection conexion = ConexionBD.getConexion();
			 PreparedStatement ps = conexion.prepareStatement(sql)){
			 
			 ps.setInt(1, idBuscado);
			 try (ResultSet rs = ps.executeQuery()){
				 return mapearProductos(rs);
			 }
		}
	}
	
	// 5. Busqueda parametrizada con LIKE por nombre (español o euskera)
	public List<Producto>buscarProductoNombre(String texto) throws SQLException {
		String sql = SQL_PRODUCTOS_BASE + "WHERE p.nombre_es LIKE ? OR p.nombre_eu LIKE ? ORDER BY p.id";
		
		try (Connection conexion = ConexionBD.getConexion();
	         PreparedStatement ps = conexion.prepareStatement(sql)) {

	            String patron = "%" + texto + "%";
	            ps.setString(1, patron);
	            ps.setString(2, patron);
	            try (ResultSet rs = ps.executeQuery()) {
	                return mapearProductos(rs);
	            }
	    }
	}
	
	// 6. Filtrar productos por categoria mediante JOIN y WHERE	
	public List<Producto> productosPorCategoria(int categoriaId) throws SQLException {
        String sql = SQL_PRODUCTOS_BASE + "WHERE p.categoria_id = ? ORDER BY p.id";

        try (Connection conexion = ConexionBD.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, categoriaId);
            try (ResultSet rs = ps.executeQuery()) {
                return mapearProductos(rs);
            }
        }
    }

	// Metodo mapearProductos AUXILIAR
	private List<Producto> mapearProductos(ResultSet rs) throws SQLException{
		List<Producto> productos = new ArrayList<>();
		while (rs.next()) {
			productos.add(new Producto(
					rs.getInt("id"),
					rs.getString("codigo"),
                    rs.getString("nombre_es"),
                    rs.getString("nombre_eu"),
                    rs.getDouble("precio"),
                    rs.getInt("stock"),
                    rs.getInt("categoria_id"),
                    rs.getString("categoria_es"),
                    rs.getString("categoria_eu")));
		}
		return productos;
	}
}