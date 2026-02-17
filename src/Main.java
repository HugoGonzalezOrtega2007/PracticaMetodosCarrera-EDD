import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int estres = 50;
        int posicion = 5;
        juego(estres, posicion, scanner, rand);
        scanner.close();
    }

    public static void juego(int estres, int posicion, Scanner scanner, Random rand) {
        System.out.println("== INGENIERO DE CARRERA ==");
        int turno = 1;
        while (turno <= 20) {

            int probabilidadChoque = rand.nextInt(5) + 1;
            int perdidaPuesto = rand.nextInt(3) + 1;
            int ganaPuesto = rand.nextInt(3) + 1;

            String actitud = menu(scanner, posicion, estres);
            int[] resultado;

            System.out.println("\nTURNO NÚMERO " + turno + ":");

            if (estres>= 80 && probabilidadChoque==2) {
                System.out.println("Final de la partida. Tu coche a chocado");
                break;
            }

            if (actitud.equalsIgnoreCase("paciente")) {
                resultado = paciente(perdidaPuesto, estres, posicion);

            } else if (actitud.equalsIgnoreCase("agresivo")) {
                resultado = agresivo(ganaPuesto, estres, posicion);

            } else {
                resultado = temerario(estres, posicion);
            }
            estres = resultado[0];
            posicion = resultado[1];
            turno++;
        }
    }

    public static String menu(Scanner scanner, int posicion, int estres) {
        String actitud = "";
        boolean actitudValida = true;
        while (actitudValida) {
            System.out.println("Estadisticas ----- Posición: " + posicion + " / Estrés: " + estres);
            System.out.print("¿Que actitud deseas adpotar en este turno (Paciente | Agresivo | Temerario)? ");
            actitud = scanner.next();

            if (!actitud.equalsIgnoreCase("paciente") &&
                    !actitud.equalsIgnoreCase("agresivo") &&
                    !actitud.equalsIgnoreCase("temerario")) {

                System.out.println("Debes introducir una opción válida.");
            } else {
                actitudValida = false;
            }
        }
        return actitud;
    }

    public static int[] paciente(int perdidaPuesto, int estres, int posicion) {
        System.out.println("Has elegido tener una actitud paciente.");
        if (perdidaPuesto == 2) {
            posicion += 1;
            System.out.println("Has perdido una posición.");
            System.out.println("");
        } else {
            System.out.println("Te mantienes en la misma posición.");
            System.out.println("");
        }

        estres -= 20;
        if (estres < 0) {
            estres = 0;
        }
        return new int[]{estres, posicion};
    }

    public static int[] agresivo(int ganaPuesto, int estres, int posicion) {
        System.out.println("Has elegido tener una actitud agresiva.");
        if (ganaPuesto == 2) {
            posicion -= 1;
            System.out.println("Has ganado una posición.");
            System.out.println("");
        } else {
            System.out.println("Te mantienes en la misma posición.");
            System.out.println("");
        }

        estres += 10;
        if (estres > 100) {
            estres = 100;
        }
        return new int[]{estres, posicion};
    }

    public static int[] temerario(int estres, int posicion) {
        System.out.println("Has elegido tener una actitud temeraria.");
        System.out.println("Has ganado una posición.");
        System.out.println("");
        posicion -= 1;
        estres += 25;
        if (estres > 100) {
            estres = 100;
        }
        return new int[]{estres, posicion};
    }
}