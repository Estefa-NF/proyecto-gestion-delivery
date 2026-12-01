//para comprobar el proyecto
import arboles.MainAVL;
import arboles.MainArbol;
import colas.MainCola;
import colas.MainColasAvanzadas;
import dinamico.MainMochila;
import dinamico.MainPilaEstatica;
import listas.MainDoble;
import listas.MainRuta;
import java.util.Scanner;

public class MainProyecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== PROYECTO GESTIÓN DE DELIVERY (MENÚ PRINCIPAL) ===");
            System.out.println("1. Pilas y Mochila (MainMochila / MainPilaEstatica)");
            System.out.println("2. Colas y Prioridad (MainCola / MainColasAvanzadas)");
            System.out.println("3. Listas y Rutas (MainDoble / MainRuta)");
            System.out.println("4. Árbol ABB (MainArbol)");
            System.out.println("5. Árbol AVL (MainAVL)");
            System.out.println("6. Integración General (MainIntegrado)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Ingresa un número válido.");
                sc.next();
                opcion = -1;
                continue;
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    MainPilaEstatica.main(new String[]{});
                    MainMochila.main(new String[]{});
                }
                case 2 -> {
                    MainCola.main(new String[]{});
                    MainColasAvanzadas.main(new String[]{});
                }
                case 3 -> {
                    MainDoble.main(new String[]{});
                    MainRuta.main(new String[]{});
                }
                case 4 -> MainArbol.main(new String[]{});
                case 5 -> MainAVL.main(new String[]{});
                case 6 -> MainIntegrado.main(new String[]{});
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}