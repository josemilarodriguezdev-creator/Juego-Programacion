package aventura.app;

import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

/**

+ * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */
public class Juego {

    public static Scanner scanner = new Scanner(System.in);
    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "No recuerdas muy bien cómo, pero te encuentras en un cuartillo ubicado en un desguace, necesitas encontrar la forma de volver a casa, a lo lejos observas un coche que apenas logra arrancar, piensas que lo mejor es buscar en la zona piezas para repararlo. ";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {
            "Estas en un cuartillo de madera. Hay una puerta a la DERECHA.",  // Posición 0 (Cuartillo)
            "Estas en el inicio del camino. Hay un taller a la DERECHA y vuelves al camino por la IZQUIERDA.",  // Posición 1 (Camino)
            "Estas en un taller. Hay una caravana abandona a la DERECHA.",  // Posición 2 (Taller)
            "Estas en una caravana abandonada. Hay un coche reparable a la DERECHA y vuelves al taller por la IZQUIERDA.",  // Posición 3 (Caravana)
            "Estas en un coche. Hay una caravana a la IZQUIERDA.",  // Posición 4 (Coche)
            // Borra las habitaciones y escribe las tuyas
    };

    // Los objetos que hay en cada habitación.
    // TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {null,null},           // Objetos en el cuartillo
            {"llaveTaller",null},           // Objetos en el camino
            {"Batería", "Gasolina"},           // Objetos en el taller
            {"Bujía", "Ruedas"}, // Objetos en la caravana
            {null,null} // objetos en la zona del coche
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

    // --- FIN DE LA DEFINICIÓN DE DATOS ---


    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        boolean jugando = true;

        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------");

        // TODO 1a: Muestra la descripción general del juego

        System.out.println(descripcionJuego);

        // TODO 1b: Muestra la descripción de la primera habitación
        System.out.println(habitaciones[0]);

        System.out.println("Escribe el comando (ayuda) para conseguir información");

        // TODO 2: Iniciar el bucle principal del juego (game loop)
        while (jugando) {

            // TODO 3: Leer el comando del usuario por teclado
            System.out.print("\n> ");
            String comando = scanner.nextLine();

            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */
            switch (comando) {
                case "ayuda":

                   mostrarAyuda();

                    break;
                case "mirar":

                    mostrarMirar();

                    break;
                case "inventario":

                    mostrarInventario();

                    break;
                case "ir derecha":

                    moverDerecha();

                    break;
                case "ir izquierda":

                    moverIzquierda();

                    break;
                case "coger":

                    cogerObjeto();

                    break;
                case "salir":
                    jugando = false;

                    break;
            }


        }

        System.out.println("¡Gracias por jugar!");
        scanner.close();
    }

    /**
     * Muestra el inventario
     */
    private static void mostrarInventario(){

        boolean vacio = true;

        for (int i = 0; i < inventario.length; i++) {


            if (inventario[i] == null){
                continue;
            }

            vacio = false;
            System.out.println(inventario[i]);

        }

        if (vacio){
            System.out.println("El inventario está vacío");
        }
    }

    /**
     * Imprime el menu de ayuda.
      */
    private static void mostrarAyuda(){

        System.out.println("==========================================");
        System.out.println("              MENU DE AYUDA               ");
        System.out.println("==========================================");
        System.out.println();
        System.out.println("COMANDOS DISPONIBLES:");
        System.out.println();
        System.out.println("ir derecha    - Ve a la habitación derecha.");
        System.out.println("ir izquierda  - Ve a la habitación izquierda.");
        System.out.println("mirar         - Describe la sala y sus objetos.");
        System.out.println("coger         - Guarda un objeto en el inventario.");
        System.out.println("inventario    - Muestra los objetos que tienes.");
        System.out.println("salir         - Termina el juego.");
        System.out.println();
        System.out.println("==========================================");

    }


    /**
     * Muestra los objetos de la habitacion actual y la descripcion de la habitación
     */
    public static void mostrarMirar(){

        System.out.println(habitaciones[habitacionActual]);

        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {

            if (objetosMapa[habitacionActual][i] != null){
                System.out.println(objetosMapa[habitacionActual][i]);
            }
        }
    }

    /**
     * Sumas una posición para desplazarte a la derecha
     */
    public static void moverDerecha(){
        if (habitacionActual == habitaciones.length-1) {
            System.out.println("No hay mas habitaciones a la DERECHA");
        } else {
            habitacionActual++;
            System.out.println(habitaciones[habitacionActual]);
        }
    }

    /**
     * Resta una posición para desplazarte a la izquierda
     */
    public static void moverIzquierda(){
        if (habitacionActual == 0) {
            System.out.println("No hay mas habitaciones a la IZQUIERDA");
        } else {
            habitacionActual--;
            System.out.println(habitaciones[habitacionActual]);
        }
    }

    /**
     * Mira la sala si hay objetos o no para cogerlo y compara con el inventario
     */
    public static void cogerObjeto(){
        boolean siHayObjeto = false;
        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
            if (objetosMapa[habitacionActual][i] != null) {
                siHayObjeto = true;
                break;
            }
        }

        if (siHayObjeto) {
            int espacioLleno = 0;

            System.out.print("Que objeto deseas coger?: ");
            String objeto = scanner.nextLine();
            for (int i = 0; i < objetosMapa[i].length; i++) {
                if (objeto.equals(objetosMapa[habitacionActual][i])) {
                    for (int j = 0; j < inventario.length; j++) {
                        if (inventario[j] == null) {
                            inventario[j] = objeto;
                            objetosMapa[habitacionActual][i] = null;
                            System.out.println("Objeto añadido al inventario con exito");
                            break;
                        } else {
                            espacioLleno++;
                        }

                        if (espacioLleno == inventario.length) {
                            System.out.println("El inventario esta lleno");
                        }
                    }
                    break;
                } else {
                    System.out.println("Ese objeto no esta en esta habitacion");
                    break;
                }
            }

        } else {
            System.out.println("En esta habitacion no hay objetos");
        }
    }
}