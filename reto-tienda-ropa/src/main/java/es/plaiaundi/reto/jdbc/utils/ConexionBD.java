package es.plaiaundi.reto.jdbc.utils;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public final class ConexionBD {
	private static final String FICHERO_PROPS = "/db.properties";
	private static final String URL;
	private static final String USUARIO;
	private static final String CONTRASENA;
	
	static {
		try(InputStream input = ConexionBD.class.getResourceAsStream(FICHERO_PROPS)){
			if(input == null) {
				throw new RuntimeException("No se encueta " + FICHERO_PROPS
				 + ". Copia db.properties.example como ddb.properties y rellena tus datos.");
			}
			
			Properties props = new Properties();
			props.load(input);
			URL = props.getProperty("db.url");
			USUARIO = props.getProperty("db.user");
			CONTRASENA = props.getProperty("db.password");
		}catch (IOException e) {
			throw new RuntimeException("Error al leer db.properties: " + e.getMessage());
		}
	}
	
	private ConexionBD() {
		// Clase de utilidad: no se instancia
	}
	
	/** 
	 * Abre una conexion NUEVA con la BD.
	 * Quien la pide es responsable de cerrarla (try-with-resources).
	 */
	public static Connection getConexion() throws SQLException {
		return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
	}
	
	/*
	 * Sobrecarga para comprobar errores de conexion controlados con parametros personalizados.
	 */
	public static Connection getConexion(String url, String usuario, String contrasena) throws SQLException {
		return DriverManager.getConnection(url, usuario, contrasena);
	}
}
