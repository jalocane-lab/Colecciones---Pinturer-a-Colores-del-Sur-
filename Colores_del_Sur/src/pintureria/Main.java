package pintureria;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // Lista de proveedores
    private static ArrayList<Proveedor> listaProveedores = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;

        do {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    registrarProveedor();
                    break;
                case 2:
                    registrarProducto();
                    break;
                case 3:
                    mostrarTodo();
                    break;
                case 4:
                    buscarProductoEnProveedor();
                    break;
                case 5:
                    modificarPrecio();
                    break;
                case 6:
                    eliminarProductoDeProveedor();
                    break;
                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
            System.out.println();

        } while (opcion != 7);
    }

    // Metodos Auxiliares

    private static void mostrarMenu() {
        System.out.println("=== PINTURERÍA COLORES DEL SUR ===");
        System.out.println("1. Agregar Proveedor");
        System.out.println("2. Agregar Producto a un Proveedor");
        System.out.println("3. Mostrar Proveedores y Productos");
        System.out.println("4. Buscar Producto");
        System.out.println("5. Modificar Precio");
        System.out.println("6. Eliminar Producto");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Opción 1
    private static void registrarProveedor() {
        System.out.print("Ingrese nombre del proveedor: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese teléfono: ");
        String telefono = scanner.nextLine();

        Proveedor nuevoProv = new Proveedor(nombre, telefono);
        listaProveedores.add(nuevoProv);
        System.out.println("Proveedor registrado con éxito.");
    }

    // Buscar proveedor
    private static Proveedor buscarProveedor(String nombre) {
        for (Proveedor p : listaProveedores) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    // Opción 2
    private static void registrarProducto() {
        System.out.print("Ingrese el nombre del proveedor al cual agregar el producto: ");
        String nombreProv = scanner.nextLine();
        Proveedor prov = buscarProveedor(nombreProv);

        if (prov != null) {
            System.out.print("Nombre del producto: ");
            String nombreProd = scanner.nextLine();
            System.out.print("Ingrese una descripción del producto: ");
            String tipo = scanner.nextLine();
            System.out.print("Color/Línea: ");
            String color = scanner.nextLine();
            System.out.print("Precio: ");
            double precio = Double.parseDouble(scanner.nextLine());

            Producto nuevoProd = new Producto(tipo, nombreProd, color, precio);
            prov.agregarProducto(nuevoProd);
        } else {
            System.out.println("Error: Proveedor no encontrado.");
        }
    }

    // Opción 3
    private static void mostrarTodo() {
        if (listaProveedores.isEmpty()) {
            System.out.println("No hay proveedores registrados.");
        } else {
            for (Proveedor p : listaProveedores) {
                p.mostrarProductos();
            }
        }
    }

    // Opción 4
    private static void buscarProductoEnProveedor() {
        System.out.print("Ingrese el proveedor donde buscar: ");
        Proveedor prov = buscarProveedor(scanner.nextLine());

        if (prov != null) {
            System.out.print("Ingrese nombre del producto: ");
            Producto prod = prov.buscarProducto(scanner.nextLine());
            if (prod != null) {
                System.out.println("--- Producto Encontrado ---");
                prod.mostrar();
            } else {
                System.out.println("Producto no encontrado en este proveedor.");
            }
        } else {
            System.out.println("Proveedor no existe.");
        }
    }

    // Opción 5
    private static void modificarPrecio() {
        System.out.print("Ingrese el proveedor del producto: ");
        Proveedor prov = buscarProveedor(scanner.nextLine());

        if (prov != null) {
            System.out.print("Ingrese nombre del producto a modificar: ");
            Producto prod = prov.buscarProducto(scanner.nextLine());
            
            if (prod != null) {
                System.out.println("Precio actual: " + prod.getPrecio());
                System.out.print("Ingrese nuevo precio: ");
                double nuevoPrecio = Double.parseDouble(scanner.nextLine());
                prod.setPrecio(nuevoPrecio);
                System.out.println("Precio actualizado.");
            } else {
                System.out.println("Producto no encontrado.");
            }
        } else {
            System.out.println("Proveedor no existe.");
        }
    }

    // Opción 6
    private static void eliminarProductoDeProveedor() {
        System.out.print("Ingrese el proveedor: ");
        Proveedor prov = buscarProveedor(scanner.nextLine());

        if (prov != null) {
            System.out.print("Ingrese nombre del producto a eliminar: ");
            boolean eliminado = prov.eliminarProducto(scanner.nextLine());
            
            if (eliminado) {
                System.out.println("Producto eliminado del catálogo.");
            } else {
                System.out.println("No se pudo eliminar (no existe).");
            }
        } else {
            System.out.println("Proveedor no existe.");
        }
    }
}