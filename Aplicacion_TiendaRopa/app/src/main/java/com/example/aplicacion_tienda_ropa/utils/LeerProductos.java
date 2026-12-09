package com.example.aplicacion_tienda_ropa.utils;

import android.content.Context;
import com.example.aplicacion_tienda_ropa.R;
import com.example.aplicacion_tienda_ropa.models.Producto;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class LeerProductos {

    /**
     * MÉTODO 1: EL QUE USA LA APLICACIÓN ANDROID
     * Recibe el Context de Android, busca tu archivo R.raw.productos real y lo abre.
     * Al no cambiar ni el nombre ni los parámetros, el resto de tus pantallas no se enteran del cambio.
     */
    public static ArrayList<Producto> leerProudctos(Context contexto, String idioma, String categoriaFiltro) throws Exception {
        // Abre el XML real de la app usando el Context
        try (InputStream archivo = contexto.getResources().openRawResource(R.raw.productos)) {
            // En vez de hacer el trabajo sucio aquí, le pasamos el archivo abierto al Método 2
            return procesarXML(archivo, idioma, categoriaFiltro);
        } catch (Exception e) {
            throw new Exception("Error al cargar los productos desde el XML");
        }
    }

    /**
     * MÉTODO 2: EL "MOTOR" INTERNO (CREADO PARA PODER HACER LOS TESTS)
     * Este método hace el trabajo de leer las etiquetas XML.
     * Como recibe un "InputStream" genérico (y no un Context de Android),
     * nos permite engañarle desde los tests pasándole textos XML falsos.
     */
    public static ArrayList<Producto> procesarXML(InputStream archivo, String idioma, String categoriaFiltro) throws Exception {
        ArrayList<Producto> productos = new ArrayList<>();

        // 1. Preparamos el lector de XML (DOM)
        DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();
        DocumentBuilder constructor = fabrica.newDocumentBuilder();
        Document documento = constructor.parse(archivo);

        // 2. Buscamos todas las etiquetas <producto>
        NodeList listaProductos = documento.getElementsByTagName("producto");

        // 3. Recorremos los productos encontrados
        for (int i = 0; i < listaProductos.getLength(); i++) {
            Element elemento = (Element) listaProductos.item(i);
            String categoriaEs = elemento.getElementsByTagName("categoria_es").item(0).getTextContent();

            // Si no hay filtro o la categoría coincide, procesamos el producto
            if (categoriaFiltro.equals("") || categoriaFiltro.equals(categoriaEs)) {

                int id = Integer.parseInt(elemento.getAttribute("id"));
                String codigo = elemento.getElementsByTagName("codigo").item(0).getTextContent();
                String nombre = elemento.getElementsByTagName("nombre_" + idioma).item(0).getTextContent();
                String categoria = elemento.getElementsByTagName("categoria_" + idioma).item(0).getTextContent();
                String descripcion = elemento.getElementsByTagName("descripcion_" + idioma).item(0).getTextContent();

                // Extraemos precio y stock como números para poder validarlos
                double precio = Double.parseDouble(elemento.getElementsByTagName("precio").item(0).getTextContent());
                int stock = Integer.parseInt(elemento.getElementsByTagName("stock").item(0).getTextContent());

                // 4. VALIDACIÓN OBLIGATORIA (H6.12): Si detectamos trampa, cortamos la ejecución con un error
                if (precio < 0 || stock < 0) {
                    throw new Exception("Datos inválidos en el producto " + codigo + ": precio o stock negativos.");
                }

                String img = elemento.getElementsByTagName("img").item(0).getTextContent();

                // 5. Añadimos el producto válido a la lista final
                productos.add(new Producto(id, codigo, nombre, categoria, descripcion, precio, stock, img));
            }
        }
        return productos; // Devolvemos la lista terminada
    }
}