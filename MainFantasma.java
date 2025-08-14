import java.util.Scanner;

public class MainFantasma {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Fantasma fantasma;

        System.out.print("Ingrese la peligrosidad del fantasma (por ejemplo: Alta, Media, Baja): ");
        String peligrosidad = scanner.nextLine();
        System.out.print("Ingrese el número de avistamientos: ");
        int avistamientos = scanner.nextInt();
        scanner.nextLine(); 

        fantasma = new Fantasma(peligrosidad, avistamientos);

        while (true) {
            System.out.println("\n¿Qué acción quieres saber del fantasma?");
            System.out.println("1. Ver el número de avistamientos");
            System.out.println("2. Ver la peligrosidad del fantasma");
            System.out.println("3. Hacer que el fantasma posea a alguien");
            System.out.println("4. Salir");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    fantasma.CantObserv();
                    break;

                case 2:
                    fantasma.verpeligro();
                    break;

                case 3:
                    fantasma.poseer();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
