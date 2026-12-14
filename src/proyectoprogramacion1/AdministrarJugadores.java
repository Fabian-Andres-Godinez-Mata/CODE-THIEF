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
// Esta clase se encarga de registrar, buscar, modificar y eliminar cualquier jugador
//ademas de poder administrar sus estadisticas y el ranking
public class AdministrarJugadores {

    private Scanner teclado;
    private Jugador[] Jugadores = new Jugador[20];
    private int CantJugadores = 0;
    private int ProximoID = 1;
    private Jugador JugadorSeleccionado;
    private boolean SeleccionValida = false;

    // Permite ingresar datos a la clase
    public void Teclado(Scanner teclado) {
        this.teclado = teclado;
    }

    // Registra nuevos jugadores y verifica que cumplan con los requisitos
    public void RegistrarJugador() {
        if (CantJugadores < 20) {
            System.out.print("Nuevo jugador: ");
            String Nombre = teclado.nextLine();

            if (Nombre.trim().isEmpty()) {
                System.out.println("El alias no puede estar vacio");
                System.out.println();
                return;
            }
            Nombre = Nombre.trim();

            boolean ExisteNombre = false;
            for (int i = 0; i < CantJugadores; i++) {
                if (Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                    ExisteNombre = true;
                    break;
                }

            }

            if (ExisteNombre) {
                System.out.println("Jugador ya registrado");
                System.out.println();
            } else {
                Jugador Nuevo = new Jugador();
                Nuevo.setNombreJugador(Nombre);
                Nuevo.setID(ProximoID);
                Jugadores[CantJugadores] = Nuevo;
                CantJugadores++;
                ProximoID++;
                System.out.println("Jugador registrado con exito");
                System.out.println();
            }
        } else {
            System.out.println("Capacidad maxima de jugadores alcanzada");
            System.out.println();
        }
    }

    // Muestra una lista clara de los jugadores registrados
    public void MostrarJugadores() {

        if (CantJugadores == 0) {
            System.out.println("No hay jugadores registrados");
            System.out.println();
            return;
        }
        System.out.println("--- TABLA DE INFORMACION ---");
        System.out.println();
        for (int i = 0; i < CantJugadores; i++) {
            System.out.println("Jugador #" + (i + 1));
            System.out.println("ID: " + Jugadores[i].getID());
            System.out.println("Nombre: " + Jugadores[i].getNombreJugador());
            System.out.println("Partidas jugadas: " + Jugadores[i].getCantPartidas());
            System.out.println("Victorias: " + Jugadores[i].getCantVictorias());
            System.out.println("Mejor puntaje: " + Jugadores[i].getMejorPuntaje());
            System.out.println();
        }

    }

    // Busca jugadores registrados en base a su alias
    public void BuscarJugador() {
        System.out.println("Ingrese el alias del jugador que desea buscar");
        String Nombre = teclado.nextLine();
        boolean ExisteJugador = false;

        for (int i = 0; i < CantJugadores; i++) {
            if (Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                ExisteJugador = true;
                System.out.println("Jugador localizado");
                System.out.println("Nombre: " + Jugadores[i].getNombreJugador());
                System.out.println("Partidas jugadas: " + Jugadores[i].getCantPartidas());
                System.out.println("Victorias: " + Jugadores[i].getCantVictorias());
                System.out.println("Mejor puntaje: " + Jugadores[i].getMejorPuntaje());
                break;
            }

        }
        if (!ExisteJugador) {
            System.out.println("No existe este jugador");
            System.out.println();
        }
    }

    // Permite cambiar el alias de un jugador registrado
    public void ModificarJugador() {
        System.out.println("Ingrese el alias del jugador que desea modificar:");
        String Nombre = teclado.nextLine();
        boolean ExisteJugador = false;

        for (int i = 0; i < CantJugadores; i++) {
            if (Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                ExisteJugador = true;
                break;
            }

        }
        if (!ExisteJugador) {
            System.out.println("Jugador inexistente");
            System.out.println();
            return;
        }
        System.out.println("Ingrese un nuevo alias:");
        String NuevoNombre = teclado.nextLine();
        if (NuevoNombre.trim().isEmpty()) { // trim elimina espacios
            System.out.println("No puede haber un alias vacio");
            System.out.println();
            return;
        }
        boolean AliasUsado = false;

        for (int i = 0; i < CantJugadores; i++) {
            if (Jugadores[i].getNombreJugador().equalsIgnoreCase(NuevoNombre)
                    && !Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                AliasUsado = true;
                break;
            }
        }
        if (AliasUsado) {
            System.out.println("Alias en uso");
            System.out.println();
            return;
        }
        for (int i = 0; i < CantJugadores; i++) {
            if (Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                Jugadores[i].setNombreJugador(NuevoNombre);
                System.out.println("Alias modificado");
                System.out.println();
                return;
            }
        }
    }

    // Permite eliminar a un jugador registrado
    public void EliminarJugadores() {
        System.out.println("Ingrese el alias a eliminar:");
        String Nombre = teclado.nextLine();
        int Posicion = -1;

        for (int i = 0; i < CantJugadores; i++) {
            if (Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                Posicion = i;
                break;
            }
        }

        if (Posicion == -1) {
            System.out.println("Jugador inexistente");
            System.out.println();
            return;
        }

        // Invalida la seleccion si se elimina al jugador seleccionado
        if (Jugadores[Posicion] == JugadorSeleccionado) {
            JugadorSeleccionado = null;
            SeleccionValida = false;
        }

        for (int k = Posicion; k < CantJugadores - 1; k++) {
            Jugadores[k] = Jugadores[k + 1];
        }

        CantJugadores--;
        Jugadores[CantJugadores] = null;

        System.out.println("Jugador eliminado con exito");
        System.out.println();
    }

    // Muestra las estadisticas del jugador a buscar
    public void EstadisticasDeJugador() {
        String Nombre;
        boolean NombreEncontrado = false;

        System.out.print("Ingrese el alias del jugador: ");
        Nombre = teclado.nextLine();
        System.out.println();
        for (int i = 0; i < CantJugadores; i++) {
            if (Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                NombreEncontrado = true;
                System.out.println("ID: " + Jugadores[i].getID());
                System.out.println("Alias: " + Jugadores[i].getNombreJugador());
                System.out.println("Partidas jugadas: " + Jugadores[i].getCantPartidas());
                System.out.println("Victorias: " + Jugadores[i].getCantVictorias());
                System.out.println("Mejor puntaje: " + Jugadores[i].getMejorPuntaje());
            }

        }
        if (NombreEncontrado == false) {
            System.out.println("Jugador inexistente");
            System.out.println();
        }
    }

    // Ordena y muestra los jugadores segun su mejor puntaje obtenido en partidas recientes
    public void MostrarRanking() {
        if (CantJugadores == 0) {
            System.out.println("No hay jugadores para exponer");
            System.out.println();
            return;
        }

        for (int i = 0; i < CantJugadores - 1; i++) {
            for (int j = i + 1; j < CantJugadores; j++) {
                if (Jugadores[i].getMejorPuntaje() < Jugadores[j].getMejorPuntaje()) {
                    Jugador aux = Jugadores[i];
                    Jugadores[i] = Jugadores[j];
                    Jugadores[j] = aux;
                }
            }
        }

        for (int i = 0; i < CantJugadores; i++) {
            System.out.println(" ==== RANKING ====");
            System.out.println("Alias: " + Jugadores[i].getNombreJugador());
            System.out.println("Posicion #:" + (i + 1));
            System.out.println("Mejor puntaje: " + Jugadores[i].getMejorPuntaje());
            System.out.println();

        }
    }

    // Busca y establece el jugador que jugara 
    public void EscogerJugador() {
        SeleccionValida = false;

        System.out.println("Ingrese el alias del jugador que desea seleccionar");
        String Nombre = teclado.nextLine();

        for (int i = 0; i < CantJugadores; i++) {
            if (Jugadores[i].getNombreJugador().equalsIgnoreCase(Nombre)) {
                JugadorSeleccionado = Jugadores[i];
                SeleccionValida = true;

                System.out.println("Jugador seleccionado correctamente");
                System.out.println();
                break;
            }
        }
        if (!SeleccionValida) {
            System.out.println("No existe este jugador");
            System.out.println();
        }
    }

    // Verifica la seleccion de jugador y empieza el juego
    public void EjecutarPartida() {
        if (SeleccionValida) {
            Juego j = new Juego();
            j.IniciarPartida(JugadorSeleccionado);
            MostrarRanking();
        } else {
            System.out.println("Primero se necesita seleccionar un jugador");
            System.out.println();
        }
    }
}
