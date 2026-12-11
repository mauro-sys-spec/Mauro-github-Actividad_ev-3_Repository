package restaurante;

public class Producto {

    private int codigo;
    private String nombre;
    private double precio;
    private TipoProducto tipo;
    private boolean disponible;

    public Producto(int codigo, String nombre, double precio, TipoProducto tipo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.tipo = tipo;
        this.disponible = true;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public TipoProducto getTipo() {
        return tipo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        }
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Tipo: " + tipo);
        System.out.println("Disponible: " + disponible);
    }
}
