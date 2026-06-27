import java.text.NumberFormat;
import java.util.Locale;

public class Producto {

private int id;
private String nombre;
private String descripcion;
private double precio;
private int cantidad;
private String tipoDeProducto;

    // Constructor

    public Producto(int id, String nombre, String descripcion, double precio, int cantidad, String tipoDeProducto) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
        this.tipoDeProducto = tipoDeProducto;
    }

    // Metodos Getter
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public double getPrecio() {
        return precio;
    }
    public int getCantidad() {
        return cantidad;
    }
    public String getTipoDeProducto() {
        return tipoDeProducto;
    }

    // Metodo Setter
    public void setId(int id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public void setTipoDeProducto(String tipoDeProducto) {
        this.tipoDeProducto = tipoDeProducto;
    }

    @Override
    public String toString() {
    // primero formateamos
        Locale locale = Locale.forLanguageTag("es-CO");
        NumberFormat formatopeso = NumberFormat.getCurrencyInstance(locale);
        String precioFormateado = formatopeso.format(precio);

        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precioFormateado + // Usamos la variable formateada
                ", cantidad=" + cantidad +
                ", tipoDeProducto='" + tipoDeProducto + '\'' +
                '}';



    }
    public static void main(String[] args) {
        Producto p1 = new Producto(1, "Pan de queso", "Pan Artesanal", 1500, 100, "Panaderia");
        System.out.println(p1);
        Producto p2 = new Producto(2, "pan Hojaldrado", "Pan Artesnal", 500, 100, "Panaderia");
        System.out.println(p2);
        Producto p3 = new Producto(3, "Pan blandito", "Pan Artesanal", 500, 200, "Panaderia");
        System.out.println(p3);
        Producto p4 = new Producto(4, "Leche Entera", "Lacteos", 2500, 50, "Panaderia");
        System.out.println(p4);


    }
}

