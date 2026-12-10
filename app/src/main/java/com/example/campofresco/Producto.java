package com.example.campofresco;

// Modelo de datos de un producto agrícola
public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private double precioOferta;
    private int imagenResId;

    public Producto(int id, String nombre, double precio, double precioOferta, int imagenResId) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.precioOferta = precioOferta;
        this.imagenResId = imagenResId;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public double getPrecioOferta() { return precioOferta; }
    public int getImagenResId() { return imagenResId; }
}
