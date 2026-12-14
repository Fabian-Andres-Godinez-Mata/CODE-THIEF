/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoprogramacion1;

import java.util.Scanner;

/**
 *
 * @author Laptop
 */

// Esta clase controla los menus del programa y permite acceder a cada opcion del juego.
public class Menu { 

    private Scanner teclado;
    private AdministrarJugadores ad;
    
    // Inicializa los objetos primordiales del programa y maneja las operaciones del sistema.
    public void Iniciador() { 
        
        teclado = new Scanner(System.in);
        ad = new AdministrarJugadores();
        ad.Teclado(teclado);
        int Opcion = 0;

        do {
            System.out.println("======== CODE: THIEF =========");
            System.out.println("=                            =");
            System.out.println("=  1. Jugar                  =");
            System.out.println("=  2. Registrar jugador      =");
            System.out.println("=  3. Administracion         =");
            System.out.println("=  4. Informacion            =");
            System.out.println("=  5. Salir                  =");
            System.out.println("=                            =");
            System.out.println("=   Seleccione una opcion:   =");
            System.out.println("==============================");
            if (teclado.hasNextInt()) {
                Opcion = teclado.nextInt();
                teclado.nextLine();

            } else {
                teclado.nextLine();
                Opcion = 0;
            }
            System.out.println();

            switch (Opcion) {
                case 1:
                    SubMenuJugar();
                    break;

                case 2:
                    ad.RegistrarJugador();
                    break;

                case 3:
                    SubMenuAdministrador();
                    break;

                case 4:
                    SubMenuInformacion();
                    break;

                case 5:
                    System.out.println("Muchas gracias por jugar CODE: THIEF :D ");
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (Opcion != 5);
    }

    // Gestiona la seleccion del jugador y el acceso a las funciones de la partida
    public void SubMenuJugar() {
        int Opcion = 0;
        do {
            System.out.println();
            System.out.println("=========  PREPARATE  ==========");
            System.out.println("=                              =");
            System.out.println("=  1. Seleccionar jugador      =");
            System.out.println("=  2. Iniciar partida          =");
            System.out.println("=  3. Volver al menu principal =");
            System.out.println("=                              =");
            System.out.println("=   Seleccione una opcion:     =");
            System.out.println("================================");
            if (teclado.hasNextInt()) {
                Opcion = teclado.nextInt();
                teclado.nextLine();

            } else {
                teclado.nextLine();
                Opcion = 0;
            }
            System.out.println();

            switch (Opcion) {

                case 1:
                    ad.EscogerJugador();
                    break;

                case 2:
                    ad.EjecutarPartida();
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Opcion invalida");
                    System.out.println();
                    break;
            }

        } while (Opcion != 3);

    }
    
    // Permite realizar las diferentes operaciones con los jugadores registrados.
    public void SubMenuAdministrador() { 
        int Opcion = 0;

        do {
            System.out.println();
            System.out.println("===========  ADMIN  ============");
            System.out.println("=                              =");
            System.out.println("=  1. Mostrar jugadores        =");
            System.out.println("=  2. Buscar jugador           =");
            System.out.println("=  3. Modificar jugador        =");
            System.out.println("=  4. Eliminar jugador         =");
            System.out.println("=  5. Estadisticas             =");
            System.out.println("=  6. Ver Ranking              =");
            System.out.println("=  7. Volver al menu principal =");
            System.out.println("================================");
            System.out.println("=   Seleccione una opcion:     =");
            System.out.println("================================");
            if (teclado.hasNextInt()) {
                Opcion = teclado.nextInt();
                teclado.nextLine();

            } else {
                teclado.nextLine();
                Opcion = 0;
            }
            System.out.println();

            switch (Opcion) {
                case 1:
                    ad.MostrarJugadores();
                    break;

                case 2:
                    ad.BuscarJugador();
                    break;

                case 3:
                    ad.ModificarJugador();
                    break;

                case 4:
                    ad.EliminarJugadores();
                    break;

                case 5:
                    ad.EstadisticasDeJugador();
                    break;

                case 6:
                    ad.MostrarRanking();
                    break;

                case 7:

                    break;

                default:
                    System.out.println("Opcion invalida");
                    System.out.println();
                    break;
            }
        } while (Opcion != 7);
    }
    
    // Muestra las instrucciones y la informacion general del juego.
    public void SubMenuInformacion() {
        int Opcion = 0;

        do {
            System.out.println();
            System.out.println("========  INFORMACION  =========");
            System.out.println("=                              =");
            System.out.println("=  1. Instrucciones del juego  =");
            System.out.println("=  2. Acerca de CODE: THIEF    =");
            System.out.println("=  3. Volver al menu principal =");
            System.out.println("=                              =");
            System.out.println("=   Seleccione una opcion:     =");
            System.out.println("================================");
            if (teclado.hasNextInt()) {
                Opcion = teclado.nextInt();
                teclado.nextLine();

            } else {
                teclado.nextLine();
                Opcion = 0;
            }
            System.out.println();

            switch (Opcion) {

                case 1:
                    System.out.println("=====================  INSTRUCCIONES  ========================");
                    System.out.println("Juegas como Raul Bautista, un ladron de bancos profesional...");
                    System.out.println("Es un robo como cualquiera en la vida de Raul, juega tranquilo.");
                    System.out.println();
                    System.out.println("Objetivo: Tomar los 5 fajos de billetes que hay escondidos dentro del banco y escapar");
                    System.out.println("Inicias con 3 vidas");
                    System.out.println("Hay camaras de seguridad ocultas y activar una te resta una vida");
                    System.out.println("Hay obstaculos que te impiden el paso");
                    System.out.println();
                    System.out.println("Movimiento:");
                    System.out.println("La tecla W te desplaza hacia arriba");
                    System.out.println("La tecla S te desplaza hacia abajo");
                    System.out.println("La tecla A te desplaza hacia la izquierda");
                    System.out.println("La tecla D te desplaza hacia la derecha");
                    System.out.println("Al seleccionar la direccion donde quieras moverte presiona Enter");
                    System.out.println("para confirmar el desplazamiento, OJO UNA TECLA A LA VEZ");
                    System.out.println("============================================================");
                    break;

                case 2:
                    System.out.println("=======================================================");
                    System.out.println("Bienvenido a CODE: THIEF, juego de aventuras por turnos");
                    System.out.println("Encarnas a Raul, un ladron de bancos famoso");
                    System.out.println("Deberas recoger los 5 fajos de billetes y salir");
                    System.out.println("del banco a salvo esquivando camaras y obstaculos.");
                    System.out.println();
                    System.out.println("Desarrollado como proyecto de Programacion I");
                    System.out.println("Treasure Hunt CR - v1.0");
                    System.out.println("=======================================================");
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Opcion invalida");
                    System.out.println();
                    break;
            }
        } while (Opcion != 3);

    }
}
