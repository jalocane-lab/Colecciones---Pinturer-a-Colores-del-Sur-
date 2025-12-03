package pintureria;

import java.util.ArrayList;

public class Proveedor {
   
    private String nombre;
    private String telefono;
    private ArrayList<Producto> productos;

    
    public Proveedor(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.productos = new ArrayList<>(); // Inicializamos la lista vacía
    }

    
    public String getNombre() {
        return nombre;
    }

    // Métodos de gestión de productos

    // 1. Agregar producto a la lista del proveedor
    public void agregarProducto(Producto p) {
        this.productos.add(p);
        System.out.println("Producto agregado correctamente al proveedor " + this.nombre);
    }

    // 2. Mostrar todos los productos de este proveedor
    public void mostrarProductos() {
        System.out.println("Proveedor: " + nombre + " (Tel: " + telefono + ")");
        if (productos.isEmpty()) {
            System.out.println("   [Sin productos registrados]");
        } else {
            for (Producto p : productos) {
                p.mostrar();
            }
        }
        System.out.println("-------------------------------------------------");
    }

    // 3. Buscar producto por nombre (Retorna el objeto o null si no existe)
    public Producto buscarProducto(String nombreProducto) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombreProducto)) {
                return p;
            }
        }
        return null;
    }

    // 4. Eliminar producto
    public boolean eliminarProducto(String nombreProducto) {
        Producto p = buscarProducto(nombreProducto);
        if (p != null) {
            productos.remove(p);
            return true; // Eliminado con éxito
        }
        return false; // No se encontró
    }
}

