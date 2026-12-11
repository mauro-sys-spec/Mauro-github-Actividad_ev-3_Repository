package restaurante;

import java.util.Scanner;

public class Main {

    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        Restaurante restaurante = Restaurante.getInstancia();

        int opcion;

        do {

            System.out.println("\n========================================");
            System.out.println("      SISTEMA DE GESTION RESTAURANTE");
            System.out.println("========================================");
            System.out.println("1. Registrar producto");
            System.out.println("2. Consultar menu");
            System.out.println("3. Registrar cliente");
            System.out.println("4. Consultar clientes");
            System.out.println("5. Registrar empleado");
            System.out.println("6. Consultar empleados");
            System.out.println("7. Crear pedido");
            System.out.println("8. Agregar productos al pedido");
            System.out.println("9. Consultar pedidos");
            System.out.println("10. Cambiar estado del pedido");
            System.out.println("11. Generar factura");
            System.out.println("12. Consultar ventas");
            System.out.println("13. Salir");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    registrarProducto(restaurante);
                    break;

                case 2:
                    restaurante.consultarProductos();
                    break;

                case 3:
                    registrarCliente(restaurante);
                    break;

                case 4:
                    restaurante.consultarClientes();
                    break;

                case 5:
                    registrarEmpleado(restaurante);
                    break;

                case 6:
                    restaurante.consultarEmpleados();
                    break;

                case 7:
                    int idCliente = leerEntero("Ingrese el ID del cliente: ");
                    restaurante.crearPedido(idCliente);
                    break;

                case 8:
                    int numeroPedido = leerEntero("Numero del pedido: ");
                    int codigoProducto = leerEntero("Codigo del producto: ");
                    int cantidad = leerEntero("Cantidad: ");

                    restaurante.agregarProductoPedido(
                        numeroPedido, codigoProducto, cantidad
                    );
                    break;

                case 9:
                    restaurante.consultarPedidos();
                    break;

                case 10:
                    cambiarEstado(restaurante);
                    break;

                case 11:
                    int numeroFactura = leerEntero(
                        "Ingrese el numero del pedido: "
                    );

                    restaurante.generarFactura(numeroFactura);
                    break;

                case 12:
                    restaurante.consultarVentas();
                    break;

                case 13:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 13);

        entrada.close();
    }

    public static int leerEntero(String mensaje) {

        while (true) {

            try {
                System.out.print(mensaje);
                return Integer.parseInt(entrada.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    public static double leerDouble(String mensaje) {

        while (true) {

            try {
                System.out.print(mensaje);
                return Double.parseDouble(entrada.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un valor numerico.");
            }
        }
    }

    public static void registrarProducto(Restaurante restaurante) {

        System.out.println("\nTIPOS DE PRODUCTO");
        System.out.println("1. Comida");
        System.out.println("2. Bebida");
        System.out.println("3. Postre");

        int tipo = leerEntero("Seleccione el tipo: ");

        String nombre;

        System.out.print("Nombre del producto: ");
        nombre = entrada.nextLine();

        double precio = leerDouble("Precio del producto: ");

        if (nombre.trim().isEmpty() || precio <= 0) {
            System.out.println("Datos del producto no validos.");
            return;
        }

        ProductoFactory fabrica;

        switch (tipo) {

            case 1:
                fabrica = new FabricaComida();
                break;

            case 2:
                fabrica = new FabricaBebida();
                break;

            case 3:
                fabrica = new FabricaPostre();
                break;

            default:
                System.out.println("Tipo de producto no valido.");
                return;
        }

        Producto producto = fabrica.crearProducto(
            restaurante.getSiguienteCodigoProducto(),
            nombre,
            precio
        );

        restaurante.registrarProducto(producto);
    }

    public static void registrarCliente(Restaurante restaurante) {

        System.out.print("Nombre del cliente: ");
        String nombre = entrada.nextLine();

        System.out.print("Telefono del cliente: ");
        String telefono = entrada.nextLine();

        if (nombre.trim().isEmpty() || telefono.trim().isEmpty()) {
            System.out.println("Debe completar todos los datos.");
            return;
        }

        restaurante.registrarCliente(nombre, telefono);
    }

    public static void registrarEmpleado(Restaurante restaurante) {

        System.out.println("\nTIPO DE EMPLEADO");
        System.out.println("1. Mesero");
        System.out.println("2. Cocinero");

        int tipo = leerEntero("Seleccione el tipo: ");

        System.out.print("Nombre del empleado: ");
        String nombre = entrada.nextLine();

        double salario = leerDouble("Salario: ");

        if (nombre.trim().isEmpty() || salario <= 0) {
            System.out.println("Datos no validos.");
            return;
        }

        if (tipo == 1) {
            restaurante.registrarMesero(nombre, salario);

        } else if (tipo == 2) {
            restaurante.registrarCocinero(nombre, salario);

        } else {
            System.out.println("Tipo de empleado no valido.");
        }
    }

    public static void cambiarEstado(Restaurante restaurante) {

        int numero = leerEntero("Numero del pedido: ");

        System.out.println("\nESTADOS DEL PEDIDO");
        System.out.println("1. Pendiente");
        System.out.println("2. En preparacion");
        System.out.println("3. Listo");
        System.out.println("4. Entregado");
        System.out.println("5. Cancelado");

        int opcion = leerEntero("Seleccione el nuevo estado: ");

        EstadoPedido estado;

        switch (opcion) {

            case 1:
                estado = EstadoPedido.PENDIENTE;
                break;

            case 2:
                estado = EstadoPedido.EN_PREPARACION;
                break;

            case 3:
                estado = EstadoPedido.LISTO;
                break;

            case 4:
                estado = EstadoPedido.ENTREGADO;
                break;

            case 5:
                estado = EstadoPedido.CANCELADO;
                break;

            default:
                System.out.println("Estado no valido.");
                return;
        }

        restaurante.cambiarEstadoPedido(numero, estado);
    }
}
