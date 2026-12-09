package com.example.aplicacion_tienda_ropa.models;
public class OpcionCategoria {
    private String categoria;
    private int nombreEs;
    private int nombreEu;
    private int img;

    // Constructor para inicializar una opción de categoría con sus textos e imagen
    public OpcionCategoria(String categoria, int nombreEs, int nombreEu, int img){
        this.categoria = categoria;
        this.nombreEs = nombreEs;
        this.nombreEu = nombreEu;
        this.img = img;
    }

    // Devuelve el nombre de la categoría utilizado para el filtro
    public String getCategoria(){
        return categoria;
    }

    // Devuelve el ID del recurso de texto en castellano
    public int getNombreEs(){
        return nombreEs;
    }

    // Devuelve el ID del recurso de texto en euskera
    public int getNombreEu(){
        return nombreEu;
    }

    // Devuelve el ID del recurso la imagen
    public int getImg(){
        return img;
    }
}