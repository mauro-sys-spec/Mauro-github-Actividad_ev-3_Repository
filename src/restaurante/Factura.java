package restaurante;

public class Factura {

    private int numero;
    private Pedido pedido;
    public int getNumero() {
        return numero;
    }

    public Pedido getPedido() {
        return pedido;
    }
    
    public Factura(int numero, Pedido pedido) {
        this.numero = numero;
        this.pedido = pedido;
    }

    public double calcularTotal() {
        return pedido.calcularTotal();
    }

    public void mostrarFactura() {

        System.out.println("\n================================");
        System.out.println("          FACTURA");
        System.out.println("================================");

        System.out.println("Factura numero: " + numero);
        System.out.println("Pedido numero: " + pedido.getNumero());
        System.out.println("Cliente: " + pedido.getCliente().getNombre());

        pedido.mostrarPedido();

        System.out.println("--------------------------------");
        System.out.println("TOTAL A PAGAR: $" + calcularTotal());
        System.out.println("================================");
    }
}