package pintureria;

public class Producto {
	    // Atributos
		private String tipo;
	    private String nombre;
	    private String color;
	    private double precio;

	    // Constructor
	    public Producto(String tipo, String nombre, String color, double precio) {
	    	this.tipo = tipo;
	        this.nombre = nombre;
	        this.color = color;
	        this.precio = precio;
	    }

	    // Getters y Setters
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

	    public String getColor() {
	        return color;
	    }

	    public void setColor(String color) {
	        this.color = color;
	    }

	    public double getPrecio() {
	        return precio;
	    }

	    public void setPrecio(double precio) {
	        this.precio = precio;
	    }

	    // Método mostrar
	    public void mostrar() {
	        System.out.println("   -> Producto: " + nombre + " -> Descripción: " + tipo + " | Color: " + color + " | Precio: $" + precio);
	    }
	}