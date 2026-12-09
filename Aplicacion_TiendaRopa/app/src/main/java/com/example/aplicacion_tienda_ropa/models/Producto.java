package com.example.aplicacion_tienda_ropa.models;

public class Producto {
    private int id;
    private String codigo;
    private String nombre;
    private String categoria;
    private String descripcion;
    private double precio;
    private int stock;
    private String img;

    // Constructor ORIGINAL (para no romper el código que ya tienes)
    public Producto(String codigo, String nombre, String categoria, String descripcion, double precio, String img){
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.precio = precio;
        this.img = img;
    }

    // Constructor NUEVO (para usarlo al leer el XML y cumplir el hito)
    public Producto(int id, String codigo, String nombre, String categoria, String descripcion, double precio, int stock, String img){
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.img = img;
    }

    public int getId(){ return id; }
    public String getCodigo(){ return codigo; }
    public String getNombre(){ return nombre; }
    public String getCategoria(){ return categoria; }
    public String getDescripcion(){ return descripcion; }
    public double getPrecio(){ return precio; }
    public int getStock(){ return stock; }
    public String getImg(){ return img; }
}