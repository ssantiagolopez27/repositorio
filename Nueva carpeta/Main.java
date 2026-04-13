public class Main {
    public static void main(String[] args) {

        System.out.println("=== PROGRAMADOR ===");
        Programador prog = new Programador();
        prog.pedirDatos();
        prog.mostrarSalario();

        System.out.println("\n=== DISENADOR ===");
        Disenador dis = new Disenador();
        dis.pedirDatos();
        dis.mostrarSalario();
    }
}