/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoprogramacion1;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Laptop
 */
// Esta clase desarrolla las partidas y el funcionamiento del escenario de juego
public class Juego {

    private String[][] Escenario = new String[8][8];
    Random Aleatorio = new Random();
    private int PosicionF = 0;
    private int PosicionC = 0;
    private int Vidas = 3;
    private int MovimientosJugador = 0;
    private int Tesoros = 0;
    private Jugador ActualJugador;

    // Llena las 64 posiciones del escenario con "."
    public void CargarMapa() {
        for (int f = 0; f < Escenario.length; f++) {
            for (int c = 0; c < Escenario[f].length; c++) {
                Escenario[f][c] = ".";
            }
        }
    }
    
    // Muestra el escenario y la ubicacion del jugador
    public void MostrarMapa() {
        for (int f = 0; f < Escenario.length; f++) {
            for (int c = 0; c < Escenario[f].length; c++) {
                if (f == PosicionF && c == PosicionC) {
                    System.out.print("J ");
                } else if (Escenario[f][c].equals("$") || Escenario[f][c].equals("!")) {
                    System.out.print(". ");
                } else {
                    System.out.print(Escenario[f][c] + " ");
                }
            }
            System.out.println();
        }
    }

    // Genera los fajos de billetes, camaras de seguridad y obstaculos del mapa
    public void GenerarObjetos() {

        for (int i = 0; i < 5; i++) {
            UbicarObjetos("$");
        }

        for (int i = 0; i < 5; i++) {
            UbicarObjetos("!");
        }

        for (int i = 0; i < 10; i++) {
            UbicarObjetos("#");
        }
    }
    
    // Coloca cada objeto en una posicion completamente aleatoria permitida
    public void UbicarObjetos(String Elemento) {
        int f;
        int c;

        do {
            f = Aleatorio.nextInt(8);
            c = Aleatorio.nextInt(8);
        } while (!Escenario[f][c].equals(".") || (f == 0 && c == 0) || (f == 7 && c == 7)
                || (Elemento.equals("#") && (f == 0 || c == 7)));

        Escenario[f][c] = Elemento;
    }
    
    // Genera la ubicacion de aparicion del jugador en una ubicacion fija
    public void GenerarJugador() {
        PosicionF = 0;
        PosicionC = 0;
    }
    
    // Genera la salida en una ubicacion fija
    public void GenerarSalida() {
        Escenario[7][7] = "S";
    }
    
    // Fija el movimiento del jugador con las teclas wasd y aplica restricciones
    public void MovimientoDelJugador() {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Movimiento (W/A/S/D): ");
        String Movimiento = teclado.nextLine();
        System.out.println();
        
        int NuevaFila = PosicionF;
        int NuevaColumna = PosicionC;

        switch (Movimiento.toUpperCase()) {
            case "W":
                NuevaFila--;
                break;

            case "S":
                NuevaFila++;
                break;

            case "A":
                NuevaColumna--;
                break;

            case "D":
                NuevaColumna++;
                break;

            default:
                System.out.println("Tecla invalida");
                return;

        }
        if (NuevaFila >= 0 && NuevaFila < 8 && NuevaColumna >= 0
                && NuevaColumna < 8) {
            if (Escenario[NuevaFila][NuevaColumna].equals("#")) {
                System.out.println("No puedes atravesar objetos solidos, eres solamente un ladron...");

            } else {
                if (!Escenario[PosicionF][PosicionC].equals("S")) {
                    Escenario[PosicionF][PosicionC] = "-";
                }

                PosicionF = NuevaFila;
                PosicionC = NuevaColumna;
                MovimientosJugador++;

                if (Escenario[PosicionF][PosicionC].equals("$")) {
                    Tesoros++;
                    Escenario[PosicionF][PosicionC] = ".";
                    System.out.println("Encontraste un fajo de billetes");
                    System.out.println("Dinero total: " + Tesoros);
                } else if (Escenario[PosicionF][PosicionC].equals("!")) {
                    Vidas--;
                    Escenario[PosicionF][PosicionC] = ".";
                    System.out.println("Te ha detectado una camara de seguridad");
                    System.out.println("Vidas restantes: " + Vidas);
                }

            }

        } else {
            System.out.println("No puedes salir del banco con las manos vacias...");
        }
    }
    
    // Reinicia la partida y crea un nuevo escenario
    public void PrepararPartida() {
        Vidas = 3;
        Tesoros = 0;
        MovimientosJugador = 0;
        PosicionF = 0;
        PosicionC = 0;

        CargarMapa();
        GenerarObjetos();
        GenerarJugador();
        GenerarSalida();

    }
    
    // Calcula el puntaje final y actualiza el record del jugador
    public void CalcularPuntaje() {
        int Puntaje = (Tesoros * 50) + (Vidas * 25) - (MovimientosJugador * 2);
        if (Puntaje < 0) {
            Puntaje = 0;
        }
        ActualJugador.ActualizarPuntajes(Puntaje);
        System.out.println("Puntaje obtenido: " + Puntaje);
    }
    
    // Ejecuta la partida completa 
    public void IniciarPartida(Jugador ActualJugador) {
        this.ActualJugador = ActualJugador;
        PrepararPartida();
        ActualJugador.SumarPartidas();

        while (Vidas > 0 && !(PosicionF == 7 && PosicionC == 7 && Tesoros == 5)) {
            MostrarMapa();
            MovimientoDelJugador();
        }

        if (Vidas == 0) {
            System.out.println("Te arrestaron, Te quedaste sin vidas");
            System.out.println();
        } else {
            ActualJugador.SumarVictorias();
            System.out.println("Felicitaciones, robo al banco exitoso");
            System.out.println();
        }
        System.out.println();
        System.out.println("========= PARTIDA TERMINADA ==========");
        System.out.println("Tesoros encontrados: " + Tesoros);
        System.out.println("Vidas restantes: " + Vidas);
        System.out.println("Movimientos utilizados: " + MovimientosJugador);
        CalcularPuntaje();
    }

}
