package restaurante;

public class Cocinero extends Empleado {

    public Cocinero(int id, String nombre, double salario) {
        super(id, nombre, salario);
    }

    @Override
    public void realizarTrabajo() {
        System.out.println("El cocinero esta preparando los pedidos.");
    }
}

