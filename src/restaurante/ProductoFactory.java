package restaurante;

public abstract class ProductoFactory {

    public abstract Producto crearProducto(
        int codigo, String nombre, double precio
    );
}
