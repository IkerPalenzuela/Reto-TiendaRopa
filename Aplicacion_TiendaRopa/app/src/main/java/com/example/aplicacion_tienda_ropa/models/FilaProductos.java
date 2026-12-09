package com.example.aplicacion_tienda_ropa.models;

public class FilaProductos {
    private Producto producto1; // Producto de la izquierda
    private Producto producto2; // Producto de la derecha

    // Constructor que recibe hasta dos productos para mostrar en la misma fila
    public FilaProductos(Producto producto1, Producto producto2){
        this.producto1 = producto1;
        this.producto2 = producto2;
    }

    // Devuelve el producto de la izquierda
    public Producto getProducto1(){
        return producto1;
    }

    // Devuelve el producto de la derecha (puede ser null si la lista es impar)
    public Producto getProducto2(){
        return producto2;
    }
}