//flujo de colas,mochilas y rutas
import colas.ColaPedidos;
import dinamico.MochilaReparto;
import dinamico.Pedido;
import listas.RutaCircular;
import listas.RutaDoble;
import listas.RutaReparto;

import java.util.Scanner;

public class MainIntegrado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ColaPedidos colaCocina = new ColaPedidos();
        MochilaReparto mochila = new MochilaReparto();
        RutaReparto rutaSimple = new RutaReparto();
        RutaDoble rutaDoble = new RutaDoble();
        RutaCircular rutaCircular = new RutaCircular();

        int opcion;
        do {
            System.out.println("\n SISTEMA INTEGRADO DE DELIVERY ");
            System.out.println("1. Registrar pedido nuevo");
            System.out.println("2. Despachar de Cola Guardar en Mochila ");
            System.out.println("3. Entregar pedido de la Mochila ");
            System.out.println("4. Probar Lista Simple ");
            System.out.println("5. Probar Lista Doble ");
            System.out.println("6. Probar Lista Circular");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ID del pedido: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre del restaurante: ");
                    String rest = sc.nextLine();
                    colaCocina.enqueue(new Pedido(id, rest));
                    break;

                case 2:
                    Pedido listo = colaCocina.dequeue();
                    if (listo != null) {
                        mochila.push(listo);
                    }
                    break;

                case 3:
                    mochila.pop();
                    break;

                case 4:
                    rutaSimple.insertarFinal(new Pedido(30, "Starbucks"));
                    rutaSimple.insertarFinal(new Pedido(10, "Burger King"));
                    rutaSimple.insertarFinal(new Pedido(20, "KFC"));
                    rutaSimple.mostrarRuta();
                    rutaSimple.buscarPorId(20);
                    rutaSimple.ordenarPorId();
                    rutaSimple.mostrarRuta();
                    break;

                case 5:
                    rutaDoble.insertarFinal(new Pedido(1, "KFC"));
                    rutaDoble.insertarFinal(new Pedido(2, "Popeyes"));
                    rutaDoble.insertarInicio(new Pedido(3, "McDonald's VIP"));
                    rutaDoble.recorrerAdelante();
                    rutaDoble.recorrerAtras();
                    break;

                case 6:
                    rutaCircular.insertar(new Pedido(101, "Zona Centro"));
                    rutaCircular.insertar(new Pedido(102, "Zona Norte"));
                    rutaCircular.insertar(new Pedido(103, "Zona Sur"));
                    rutaCircular.mostrarCiclo();
                    rutaCircular.eliminarPorId(102);
                    rutaCircular.mostrarCiclo();
                    break;

                case 0:
                    System.out.println("Cerrando sistema integrado...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}