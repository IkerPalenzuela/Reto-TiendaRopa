package es.plaiaundi.reto.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import es.plaiaundi.reto.jdbc.dao.TiendaDAO;

public class Main {

    private static final TiendaDAO dao = new TiendaDAO();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ");
            try {
                switch (opcion) {
                    case 1 -> mostrar("TODOS LOS PRODUCTOS", dao.listarProductos());
                    case 2 -> mostrar("PRODUCTOS CON CATEGORIA", dao.listarProductosConCategoria());
                    case 3 -> buscarPorId();
                    case 4 -> buscarPorNombre();
                    case 5 -> productosPorCategoria();
                    case 6 -> probarErrorConexion();
                    case 0 -> System.out.println("Hasta pronto!");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--- Menu de Consultas ---");
        System.out.println("1. Listar todos los productos");
        System.out.println("2. Listar productos con su categoria");
        System.out.println("3. Buscar producto por ID");
        System.out.println("4. Buscar productos por nombre");
        System.out.println("5. Consultar productos por categoria");
        System.out.println("6. Probar control de error de conexion");
        System.out.println("0. Salir");
    }

    private static void buscarPorId() throws SQLException {
        int id = leerEntero("Id del producto: ");
        mostrar("BUSQUEDA POR ID " + id, dao.buscarProductoId(id));
    }

    private static void buscarPorNombre() throws SQLException {
        System.out.print("Texto a buscar en el nombre: ");
        String texto = sc.nextLine().trim();
        mostrar("BUSQUEDA POR NOMBRE '" + texto + "'", dao.buscarProductoNombre(texto));
    }

    private static void productosPorCategoria() throws SQLException {
        mostrar("CATEGORIAS DISPONIBLES", dao.listarCategorias());
        int id = leerEntero("Id de la categoria: ");
        mostrar("PRODUCTOS DE LA CATEGORIA " + id, dao.productosPorCategoria(id));
    }

    private static void probarErrorConexion() {
        System.out.println("== PRUEBA DE ERROR DE CONEXION CONTROLADO ==");
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/tienda_ropa?sslMode=DISABLED&allowPublicKeyRetrieval=true",
                "dam",
                "clave_incorrecta")) {
            System.out.println("Conectado inesperadamente.");
        } catch (SQLException e) {
            System.out.println("Error capturado correctamente -> SQLState: "
                    + e.getSQLState() + " | Mensaje: " + e.getMessage());
        }
    }

    private static void mostrar(String titulo, List<?> filas) {
        System.out.println("== " + titulo + " ==");
        if (filas.isEmpty()) {
            System.out.println("(sin resultados)");
            return;
        }
        filas.forEach(System.out::println);
        System.out.println("(" + filas.size() + " filas)");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Escribe un numero entero.");
            }
        }
    }
}