import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre) {
        this.nombre = nombre;
        this.precio = 0.0; 
        this.cantidad = 0;
    }

    public Producto(String nombre, double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("Error: El precio no puede ser negativo.");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = 0; 
    }

    public Producto(String nombre, double precio, int cantidad) {
        if (precio < 0) {
            throw new IllegalArgumentException("Error: El precio no puede ser negativo.");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("Error: La cantidad no puede ser negativa.");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {
        return "Producto: " + nombre + ", Precio: " + precio + ", Cantidad: " + cantidad;
    }
}

public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(String nombre) {
        Producto producto = new Producto(nombre);
        productos.add(producto);
        System.out.println("Producto agregado: " + producto);
    }

    public void agregarProducto(String nombre, double precio) {
        try {
            Producto producto = new Producto(nombre, precio);
            productos.add(producto);
            System.out.println("Producto agregado: " + producto);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void agregarProducto(String nombre, double precio, int cantidad) {
        try {
            Producto producto = new Producto(nombre, precio, cantidad);
            productos.add(producto);
            System.out.println("Producto agregado: " + producto);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void mostrarInventario() {
        System.out.println("\nInventario:");
        for (Producto producto : productos) {
            System.out.println(producto);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Inventario inventario = new Inventario();

        inventario.agregarProducto("Laptop");
        inventario.agregarProducto("Mouse", 15.99);
        inventario.agregarProducto("Teclado", 25.49, 10);

        inventario.agregarProducto("Monitor", -100.0); 
        inventario.agregarProducto("Parlantes", 50.0, -5); 

        inventario.mostrarInventario();

        scanner.close();
    }
}
