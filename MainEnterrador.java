import java.util.Scanner;

public class MainEnterrador {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Enterrador enterrador;

        System.out.print("Ingrese el nombre del enterrador: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese las herramientas del enterrador: ");
        String herramientas = scanner.nextLine();
        System.out.print("Ingrese el número de tumbas cavadas: ");
        int tumbascabadas = scanner.nextInt();
        System.out.print("Ingrese el número de cuerpos profanados: ");
        int cuerposprofan = scanner.nextInt();
        scanner.nextLine(); 

        // Crear el objeto Enterrador con los datos proporcionados
        enterrador = new Enterrador(nombre, herramientas, tumbascabadas, cuerposprofan);

        while (true) {
            System.out.println("\n¿Qué acción quieres que realice el enterrador?");
            System.out.println("1. Enterrar un muerto");
            System.out.println("2. Cuidar las tumbas");
            System.out.println("3. Desenterrar un muerto");
            System.out.println("4. Cavar una fosa");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            int opcion = 0;

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 
            } catch (Exception e) {
                System.out.println("Por favor, ingrese un número válido.");
                scanner.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    enterrador.Entierra();
                    break;

                case 2:
                    enterrador.Cuidatumbas();
                    break;

                case 3:
                    enterrador.Desenterrar();
                    break;

                case 4:
                    enterrador.Cavarfosa();
                    break;

                case 5:
                    return; 

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
