import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private List<Producto> productos = new ArrayList<>();

    // 1. Agrega un producto a la lista
    public void agregarProducto(Producto producto) {
        productos.add(producto); // tu código aquí
    }

    // 2. Muestra todos los productos
    public void listarProductos() {
        for (Producto p : productos) {// Pista: usa un for-each
            System.out.println(p);  // for (Producto p : productos) { ... }
        }
    }

    // 3. Busca un producto por nombre y lo retorna
    public Producto buscarPorNombre(String nombre) {
        for (Producto p : productos) { // Pista: recorre la lista y compara con .equals()
            if (p.getNombre().equals(nombre)) {
                return p; // ← encontró, retorna el producto
            }
        }
        return  null; // ← no encontró nada
    }

        public static void main (String[]args){
            Inventario inventario = new Inventario();

            inventario.agregarProducto(new Producto(1, "Pan de queso", "Artesanal", 1500, 100, "Panaderia"));
            inventario.agregarProducto(new Producto(2, "Leche Entera", "Lacteos", 2500, 50, "Supermercado"));
            inventario.agregarProducto(new Producto(3, "Croissant", "Artesanal", 3000, 30, "Panaderia"));

            System.out.println("=== INVENTARIO ===");
            inventario.listarProductos();

            System.out.println("\n=== BÚSQUEDA ===");
            Producto encontrado = inventario.buscarPorNombre("Leche Entera");
            System.out.println(encontrado);

            // Agrega 3 productos y lista todos
        }
    }

