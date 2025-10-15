import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("DC");

        boolean volver = true;

        while (volver) {
            System.out.print("Quieres crear un (1) bueno o (2) malo: ");
            int tipo = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Poder: ");
            String poder = scanner.nextLine();

            System.out.print("Identidad secreta: ");
            String identidad = scanner.nextLine();

            if (tipo == 1) {
                Bueno nuevoHeroe = new Bueno(nombre, poder, identidad);

                System.out.println("\nNuevo Heroe Creado:");
                nuevoHeroe.presentarse();
                nuevoHeroe.usarPoder();
                nuevoHeroe.revelarSecreto();

            } else if (tipo == 2) {
                System.out.print("Plan malvado: ");
                String plan = scanner.nextLine();
                Malo nuevoVillano = new Malo(nombre, poder, identidad, plan);

                System.out.println("\nNuevo Villano Creado:");
                nuevoVillano.presentarse();
                nuevoVillano.usarPoder();
                nuevoVillano.revelarSecreto();
            }

            System.out.println("Deseas agregar mas personajes (1)NO (2)SI: ");
            int repetir = scanner.nextInt();

            if (repetir == 1) {
                volver = false;
            }

        }

        scanner.close();
    }
}