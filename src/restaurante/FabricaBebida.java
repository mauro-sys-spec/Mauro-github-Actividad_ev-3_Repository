package restaurante;

public class FabricaBebida extends ProductoFactory {

    @Override
    public Producto crearProducto(int codigo, String nombre, double precio) {
        return new Producto(codigo, nombre, precio, TipoProducto.BEBIDA);
    }
}