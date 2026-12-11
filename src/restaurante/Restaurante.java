package restaurante;

import java.util.ArrayList;

public class Restaurante {

    private static Restaurante instancia;

    private ArrayList<Producto> productos;
    private ArrayList<Cliente> clientes;
    private ArrayList<Empleado> empleados;
    private ArrayList<Pedido> pedidos;
    private ArrayList<Factura> facturas;

    private int contadorProductos;
    private int contadorClientes;
    private int contadorEmpleados;
    private int contadorPedidos;
    private int contadorFacturas;

    private Restaurante() {

        productos = new ArrayList<>();
        clientes = new ArrayList<>();
        empleados = new ArrayList<>();
        pedidos = new ArrayList<>();
        facturas = new ArrayList<>();

        contadorProductos = 1;
        contadorClientes = 1;
        contadorEmpleados = 1;
        contadorPedidos = 1;
        contadorFacturas = 1;
    }

    public static Restaurante getInstancia() {

        if (instancia == null) {
            instancia = new Restaurante();
        }

        return instancia;
    }

    public void registrarProducto(Producto producto) {

        productos.add(producto);
        contadorProductos++;

        System.out.println("Producto registrado correctamente.");
    }

    public void consultarProductos() {

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (Producto producto : productos) {
            producto.mostrarInformacion();
            System.out.println("--------------------");
        }
    }

    public Producto buscarProducto(int codigo) {

        for (Producto producto : productos) {

            if (producto.getCodigo() == codigo) {
                return producto;
            }
        }

        return null;
    }

    public void registrarCliente(String nombre, String telefono) {

        Cliente cliente = new Cliente(
            contadorClientes, nombre, telefono
        );

        clientes.add(cliente);
        contadorClientes++;

        System.out.println("Cliente registrado correctamente.");
    }

    public void consultarClientes() {

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (Cliente cliente : clientes) {
            cliente.mostrarInformacion();
            System.out.println("--------------------");
        }
    }

    public Cliente buscarCliente(int id) {

        for (Cliente cliente : clientes) {

            if (cliente.getId() == id) {
                return cliente;
            }
        }

        return null;
    }

    public void registrarMesero(String nombre, double salario) {

        empleados.add(new Mesero(
            contadorEmpleados, nombre, salario
        ));

        contadorEmpleados++;

        System.out.println("Mesero registrado correctamente.");
    }

    public void registrarCocinero(String nombre, double salario) {

        empleados.add(new Cocinero(
            contadorEmpleados, nombre, salario
        ));

        contadorEmpleados++;

        System.out.println("Cocinero registrado correctamente.");
    }

    public void consultarEmpleados() {

        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        for (Empleado empleado : empleados) {

            System.out.println("ID: " + empleado.getId());
            System.out.println("Nombre: " + empleado.getNombre());
            System.out.println("Salario: $" + empleado.getSalario());

            empleado.realizarTrabajo();

            System.out.println("--------------------");
        }
    }

    public void crearPedido(int idCliente) {

        Cliente cliente = buscarCliente(idCliente);

        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        Pedido pedido = new Pedido(contadorPedidos, cliente);

        pedido.agregarObservador(new NotificadorPedido());

        pedidos.add(pedido);
        contadorPedidos++;

        System.out.println("Pedido creado correctamente.");
        System.out.println("Numero de pedido: " + pedido.getNumero());
    }

    public Pedido buscarPedido(int numero) {

        for (Pedido pedido : pedidos) {

            if (pedido.getNumero() == numero) {
                return pedido;
            }
        }

        return null;
    }

    public void agregarProductoPedido(
        int numeroPedido, int codigoProducto, int cantidad
    ) {

        Pedido pedido = buscarPedido(numeroPedido);
        Producto producto = buscarProducto(codigoProducto);

        if (pedido == null) {
            System.out.println("Pedido no encontrado.");
            return;
        }

        if (pedido.getEstado() != EstadoPedido.PENDIENTE) {
            System.out.println("No se pueden modificar pedidos iniciados.");
            return;
        }

        pedido.agregarProducto(producto, cantidad);
    }

    public void consultarPedidos() {

        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        for (Pedido pedido : pedidos) {
            pedido.mostrarPedido();
            System.out.println("--------------------");
        }
    }

    public void cambiarEstadoPedido(int numero, EstadoPedido estado) {

        Pedido pedido = buscarPedido(numero);

        if (pedido == null) {
            System.out.println("Pedido no encontrado.");
            return;
        }

        if (pedido.calcularTotal() <= 0) {
            System.out.println("No se puede avanzar un pedido sin productos.");
            return;
        }

        pedido.cambiarEstado(estado);
    }

    public void generarFactura(int numeroPedido) {

        Pedido pedido = buscarPedido(numeroPedido);

        if (pedido == null) {
            System.out.println("Pedido no encontrado.");
            return;
        }

        if (pedido.getEstado() != EstadoPedido.ENTREGADO) {
            System.out.println("El pedido debe estar entregado para facturarlo.");
            return;
        }

        for (Factura factura : facturas) {

            if (factura.getPedido().getNumero() == numeroPedido) {
                System.out.println("Este pedido ya tiene factura.");
                return;
            }
        }

        Factura factura = new Factura(contadorFacturas, pedido);

        facturas.add(factura);
        contadorFacturas++;

        factura.mostrarFactura();
    }

    public void consultarVentas() {

        if (facturas.isEmpty()) {
            System.out.println("Todavia no hay ventas registradas.");
            return;
        }

        double totalVentas = 0;

        System.out.println("\n========= HISTORIAL DE VENTAS =========");

        for (Factura factura : facturas) {

            System.out.println("Factura: " + factura.getNumero());
            System.out.println("Pedido: " + factura.getPedido().getNumero());
            System.out.println("Cliente: " +
                factura.getPedido().getCliente().getNombre());
            System.out.println("Total: $" + factura.calcularTotal());

            totalVentas += factura.calcularTotal();

            System.out.println("--------------------------------");
        }

        System.out.println("TOTAL DE VENTAS: $" + totalVentas);
    }

    public int getSiguienteCodigoProducto() {
        return contadorProductos;
    }
}
