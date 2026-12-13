import java.util.Scanner;

public class Basica {
    private static Scanner scan = new Scanner(System.in);

    public static String leerCadena(String msj) {
        System.out.println(msj);
        return scan.nextLine();
    }

    public static int leerEntero(String msj, int min, int max) {
        int aux;
        System.out.println(msj);
        do {
            while (!scan.hasNextInt()) {
                scan.nextLine();
                System.out.println("Ingrese un numero entero:");
            }
            aux = scan.nextInt();
            scan.nextLine();
            if (aux < min || aux > max)
                System.out.println("Error... valores entre " + min + " y " + max);
        } while (aux < min || aux > max);
        return aux;
    }

    public static float leerReal(String msj, float min, float max) {
        float aux;
        System.out.println(msj);
        do {
            while (!scan.hasNextFloat()) {
                scan.nextLine();
                System.out.println("Ingrese un numero real:");
            }
            aux = scan.nextFloat();
            scan.nextLine();
        } while (aux < min || aux > max);
        return aux;
    }

    public static int Menu() {
        System.out.println("[1] Registrar seleccion de futbol");
        System.out.println("[2] Mostrar el masajista con mayor experiencia");
        System.out.println("[3] Mostrar los futbolistas de una determinada posicion");
        System.out.println("[4] Salir");
        return leerEntero("Ingrese una opcion:", 1, 4);
    }
}
