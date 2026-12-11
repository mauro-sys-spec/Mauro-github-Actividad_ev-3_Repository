package restaurante;

import java.util.ArrayList;

public class Pedido {

    private int numero;
    private Cliente cliente;
    private ArrayList<DetallePedido> detalles;
    private EstadoPedido estado;
    private ArrayList<ObservadorPedido> observadores;

    public Pedido(int numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
        this.observadores = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void agregarObservador(ObservadorPedido observador) {
        observadores.add(observador);
    }

    public void notificarObservadores(String mensaje) {
        for (ObservadorPedido observador : observadores) {
            observador.actualizar(mensaje);
        }
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (producto != null && producto.isDisponible() && cantidad > 0) {
            for (DetallePedido detalle : detalles) {
                if (detalle.getProducto().getCodigo() == producto.getCodigo()) {
                    // Se conserva el detalle y se agrega una nueva cantidad.
                    detalles.add(new DetallePedido(producto, cantidad));
                    return;
                }
            }

            detalles.add(new DetallePedido(producto, cantidad));
            System.out.println("Producto agregado al pedido.");
        } else {
            System.out.println("Producto no disponible o cantidad invalida.");
        }
    }

    public double calcularTotal() {
        double total = 0;

        for (DetallePedido detalle : detalles) {
            total += detalle.calcularSubtotal();
        }

        return total;
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {

        if (estado == EstadoPedido.ENTREGADO ||
                estado == EstadoPedido.CANCELADO) {
            System.out.println("El pedido ya esta finalizado.");
            return;
        }

        estado = nuevoEstado;

        notificarObservadores(
            "El pedido " + numero + " cambio a: " + nuevoEstado
        );
    }

    public void mostrarPedido() {
        System.out.println("\nNumero de pedido: " + numero);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Estado: " + estado);

        System.out.println("\nProductos:");

        for (DetallePedido detalle : detalles) {
            detalle.mostrarDetalle();
        }

        System.out.println("Total: $" + calcularTotal());
    }
}
