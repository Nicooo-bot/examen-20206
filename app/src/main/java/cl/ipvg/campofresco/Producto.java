package cl.ipvg.campofresco;

// Modelo de datos de un producto (Firestore)
public class Producto {

    private final int id;
    private final String nombre;
    private final double precio;
    private final double precioOferta;
    private final int imagenResId;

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
