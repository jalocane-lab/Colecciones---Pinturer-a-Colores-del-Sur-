package pintureria;

import java.util.ArrayList;


public class Proveedor {
	

	private String tipo;
	private String nombre;
	private String telefono;
	private ArrayList<Producto> productos;
	
	public Proveedor(String tipo, String nombre, String telefono, ArrayList<Producto> productos) {
		this.tipo = tipo;
		this.nombre = nombre;
		this.telefono = telefono;
		this.productos = new ArrayList<>();
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
	public void agregarProducto(Producto p) {
        productos.add(p);
    }
	
	public void mostrarProductos() {
        System.out.println("Proveedor: " + nombre + " | Tel: " + telefono + " --> Productos: " + productos);  
    }
	
	public Producto buscarProducto(String nombreProducto) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombreProducto)) {
                return p;
            }
        }
        return null;
    }
	public boolean eliminarProducto(String nombreProducto) {
        Producto p = buscarProducto(nombreProducto);
        if (p != null) {
            productos.remove(p);
            return true;
        }
        return false;
    }


	
}


