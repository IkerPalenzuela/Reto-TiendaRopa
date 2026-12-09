package com.example.aplicacion_tienda_ropa.utils;

import com.example.aplicacion_tienda_ropa.R;

public class ImagenesProducto {
    // Devuelve el id de la imagen segun el nombre que viene en el XML
    public static int obtenerImagen(String nombre){
        switch (nombre) {
            case "camiseta_basica": return R.drawable.camiseta_basica;
            case "camiseta_estampada": return R.drawable.camiseta_estampada;
            case "pantalon_vaquero": return R.drawable.pantalon_vaquero;
            case "pantalon_deportivo": return R.drawable.pantalon_deportivo;
            case "chaqueta_vaquera": return R.drawable.chaqueta_vaquera;
            case "sudadera": return R.drawable.sudadera;
            case "zapatillas_deportivas": return R.drawable.zapatillas_deportivas;
            case "botas": return R.drawable.botas;
            case "gorra": return R.drawable.gorra;
            case "camisa_casual": return R.drawable.camisa_casual;
            case "bufanda": return R.drawable.bufanda;
            case "calcetines": return R.drawable.calcetines;
            default: return 0;
        }
    }
}