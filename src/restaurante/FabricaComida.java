package restaurante;

public class FabricaComida extends ProductoFactory {

    @Override
    public Producto crearProducto(int codigo, String nombre, double precio) {
        return new Producto(codigo, nombre, precio, TipoProducto.COMIDA);
    }
}
