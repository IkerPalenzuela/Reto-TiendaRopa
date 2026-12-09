package com.example.aplicacion_tienda_ropa;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.aplicacion_tienda_ropa.models.Producto;
import com.example.aplicacion_tienda_ropa.utils.LeerProductos;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class LeerProductosTest {

    // =====================================================================
    // PRUEBA P1: LECTURA CORRECTA (Cumple requisito H6.5)
    // Objetivo: Comprobar que si el XML es perfecto, se lee bien.
    // =====================================================================
    @Test
    public void testP1_LecturaCorrectaXML() throws Exception {
        // 1. Creamos un XML falso perfecto en memoria
        String xmlValido = "<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
                "<productos>" +
                "<producto id=\"101\">" +
                "<codigo>CAM001</codigo>" +
                "<nombre_es>Camiseta basica</nombre_es>" +
                "<categoria_es>Camisetas</categoria_es>" +
                "<descripcion_es>Camiseta de estilo clasico.</descripcion_es>" +
                "<precio>14.99</precio>" +
                "<stock>40</stock>" +
                "<img>camiseta_basica</img>" +
                "</producto>" +
                "</productos>";

        // Lo convertimos a InputStream para que el método de lectura lo entienda
        InputStream streamXML = new ByteArrayInputStream(xmlValido.getBytes(StandardCharsets.UTF_8));

        // 2. Le pasamos el XML falso a nuestro método "motor"
        ArrayList<Producto> resultado = LeerProductos.procesarXML(streamXML, "es", "");

        // 3. Comprobamos que el resultado es exactamente lo que esperamos
        assertEquals(1, resultado.size()); // Debe haber leído 1 producto
        assertEquals("CAM001", resultado.get(0).getCodigo()); // El código debe coincidir
        assertEquals(14.99, resultado.get(0).getPrecio(), 0.001); // El precio debe ser 14.99
    }

    // =====================================================================
    // PRUEBA P4: DATOS INVÁLIDOS - PRECIO (Cumple requisito H6.12)
    // Objetivo: Comprobar que nuestro código caza un precio negativo.
    // =====================================================================
    @Test
    public void testP4_PrecioNegativoLanzaExcepcion() {
        // 1. Creamos un XML falso que tiene un PRECIO NEGATIVO a propósito
        String xmlInvalido = "<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
                "<productos>" +
                "<producto id=\"999\">" +
                "<codigo>ERR001</codigo>" +
                "<nombre_es>Error Precio</nombre_es>" +
                "<categoria_es>Errores</categoria_es>" +
                "<descripcion_es>Fallo</descripcion_es>" +
                "<precio>-5.00</precio>" + // <-- ¡EL ERROR ESTÁ AQUÍ!
                "<stock>10</stock>" +
                "<img>error_img</img>" +
                "</producto>" +
                "</productos>";

        InputStream streamXML = new ByteArrayInputStream(xmlInvalido.getBytes(StandardCharsets.UTF_8));

        // 2 y 3. Comprobamos que, al intentar procesarlo, salta la excepción que programamos
        Exception excepcion = assertThrows(Exception.class, () -> {
            LeerProductos.procesarXML(streamXML, "es", "");
        });

        // Verificamos que el mensaje de la excepción es el correcto
        assertTrue(excepcion.getMessage().contains("precio o stock negativos"));
    }

    // =====================================================================
    // PRUEBA P5: CASOS LÍMITE - CATÁLOGO VACÍO (Cumple requisito H6.12)
    // Objetivo: Comprobar que un XML sin productos no rompe la app.
    // =====================================================================
    @Test
    public void testP5_CatalogoVacio() throws Exception {
        // 1. Creamos un XML falso que no tiene ningún producto dentro
        String xmlVacio = "<?xml version=\"1.0\" encoding=\"utf-8\"?><productos></productos>";

        InputStream streamXML = new ByteArrayInputStream(xmlVacio.getBytes(StandardCharsets.UTF_8));

        // 2. Intentamos procesarlo
        ArrayList<Producto> resultado = LeerProductos.procesarXML(streamXML, "es", "");

        // 3. Comprobamos que devuelve una lista vacía (tamaño 0) y no se cuelga
        assertNotNull(resultado);
        assertEquals(0, resultado.size());
    }
}