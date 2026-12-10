package es.plaiaundi.reto.orm;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import es.plaiaundi.reto.orm.models.Categoria;
import es.plaiaundi.reto.orm.models.Producto;
import es.plaiaundi.reto.orm.services.TiendaService;
import es.plaiaundi.reto.orm.utils.HibernateUtil;

public class Main {

    private static TiendaService service = new TiendaService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        try {
            do {
                mostrarMenu();
                opcion = leerEntero("Elige una opcion: ");
                try {
                    switch (opcion) {
                        case 1 -> listarTodos();
                        case 2 -> buscarPorId();
                        case 3 -> crearProducto();
                        case 4 -> modificarProducto();
                        case 5 -> eliminarProducto();
                        case 6 -> contarProductos();
                        case 7 -> productosPorCategoria();
                        case 8 -> buscarPorNombre();
                        case 9 -> transaccionCorrecta();
                        case 10 -> transaccionFallida();
                        case 0 -> System.out.println("Hasta pronto!");
                        default -> System.out.println("Opcion no valida.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } while (opcion != 0);
        } finally {
            // Al salir cerramos siempre el SessionFactory
            HibernateUtil.cerrar();
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--- Menu ORM ---");
        System.out.println("1. Listar todos los productos");
        System.out.println("2. Buscar producto por ID");
        System.out.println("3. Crear nuevo producto");
        System.out.println("4. Modificar precio y stock de un producto");
        System.out.println("5. Eliminar producto");
        System.out.println("6. Contar total de productos");
        System.out.println("7. Consultar productos por categoria");
        System.out.println("8. Buscar productos por nombre");
        System.out.println("9. Probar transaccion correcta");
        System.out.println("10. Probar transaccion fallida");
        System.out.println("0. Salir");
    }

    private static void listarTodos() {
        List<Producto> productos = service.listarProductos();
        System.out.println("== TODOS LOS PRODUCTOS ==");
        if (productos.isEmpty()) {
            System.out.println("(sin resultados)");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println("(" + productos.size() + " filas)");
    }

    private static void buscarPorId() {
        int id = leerEntero("ID del producto: ");
        Producto p = service.buscarPorId(id);
        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("(sin resultados)");
        }
    }

    private static void crearProducto() {
        System.out.print("Codigo: ");
        String codigo = sc.nextLine().trim();
        System.out.print("Nombre en espanol: ");
        String nombreEs = sc.nextLine().trim();
        System.out.print("Nombre en euskera: ");
        String nombreEu = sc.nextLine().trim();
        BigDecimal precio = leerPrecio("Precio: ");
        int stock = leerEntero("Stock: ");

        List<Categoria> categorias = service.listarCategorias();
        for (Categoria c : categorias) {
            System.out.println(c);
        }
        int catId = leerEntero("ID de la categoria: ");

        int idGenerado = service.crearProducto(codigo, nombreEs, nombreEu, precio, stock, catId);
        System.out.println("Producto creado con ID: " + idGenerado);
    }

    private static void modificarProducto() {
        int id = leerEntero("ID del producto a modificar: ");
        BigDecimal precio = leerPrecio("Nuevo precio: ");
        int stock = leerEntero("Nuevo stock: ");
        if (service.modificarProducto(id, precio, stock)) {
            System.out.println("Producto actualizado.");
        } else {
            System.out.println("No existe ningun producto con ese ID.");
        }
    }

    private static void eliminarProducto() {
        int id = leerEntero("ID del producto a eliminar: ");
        if (service.eliminarProducto(id)) {
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("No existe ningun producto con ese ID.");
        }
    }

    private static void contarProductos() {
        System.out.println("Total de productos: " + service.totalProductos());
    }

    private static void productosPorCategoria() {
        List<Categoria> categorias = service.listarCategorias();
        for (Categoria c : categorias) {
            System.out.println(c);
        }
        int catId = leerEntero("ID de la categoria: ");
        List<Producto> productos = service.productosPorCategoria(catId);
        if (productos.isEmpty()) {
            System.out.println("(sin resultados)");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println("(" + productos.size() + " filas)");
    }

    private static void buscarPorNombre() {
        System.out.print("Texto a buscar: ");
        String texto = sc.nextLine().trim();
        List<Producto> productos = service.buscarPorNombre(texto);
        if (productos.isEmpty()) {
            System.out.println("(sin resultados)");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println("(" + productos.size() + " filas)");
    }

    // Crea una categoria y dos productos validos -> hace COMMIT
    private static void transaccionCorrecta() {
        Categoria nuevaCat = new Categoria("Deporte", "Kirola");
        List<Producto> lista = new ArrayList<>();
        lista.add(new Producto("DEP01", "Sudadera tecnica", "Kirol jertsea", new BigDecimal("34.95"), 15, null));
        lista.add(new Producto("DEP02", "Pantalon running", "Korrika egiteko galtzak", new BigDecimal("24.50"), 20, null));

        service.crearCategoriaConProductos(nuevaCat, lista);
        System.out.println("Transaccion correcta. Categoria creada con ID: " + nuevaCat.getId());
    }

    // El segundo producto tiene precio negativo -> salta error y hace ROLLBACK de todo
    private static void transaccionFallida() {
        Categoria catError = new Categoria("Ofertas", "Eskaintzak");
        List<Producto> lista = new ArrayList<>();
        lista.add(new Producto("ERR01", "Gorra valida", "Txapel ona", new BigDecimal("12.00"), 10, null));
        lista.add(new Producto("ERR02", "Producto invalido", "Produktu okerra", new BigDecimal("-5.00"), 5, null));

        service.crearCategoriaConProductos(catError, lista);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Escribe un numero entero.");
            }
        }
    }

    private static BigDecimal leerPrecio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return new BigDecimal(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Escribe un numero decimal.");
            }
        }
    }
}