package restaurante;

public class Mesero extends Empleado {

    public Mesero(int id, String nombre, double salario) {
        super(id, nombre, salario);
    }

    @Override
    public void realizarTrabajo() {
        System.out.println("El mesero esta atendiendo a los clientes.");
    }
}
