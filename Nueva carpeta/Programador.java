public class Programador extends Empleado {

    @Override
    public double calcularBono() {
        return salarioBase * 0.20;
    }
}