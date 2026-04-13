import java.util.Scanner;

public class Empleado {
    protected String nombre;
    protected double salarioBase;
    Scanner sc = new Scanner(System.in);

    public void pedirDatos() {
        System.out.print("Ingrese nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese salario base: ");
        salarioBase = sc.nextDouble();
        sc.nextLine();
    }

    public double calcularBono() {
        return 0;
    }

    public void mostrarSalario() {
        double bono = calcularBono();
        double salarioFinal = salarioBase + bono;

        System.out.println("\nEmpleado: " + nombre);
        System.out.println("Salario base: " + salarioBase);
        System.out.println("Bono: " + bono);
        System.out.println("Salario final: " + salarioFinal);
    }
}