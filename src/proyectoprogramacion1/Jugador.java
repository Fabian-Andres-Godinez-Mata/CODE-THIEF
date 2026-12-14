/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoprogramacion1;

/**
 *
 * @author Laptop
 */

// Esta clase almacena la informacion y las estadisticas de cada jugador
public class Jugador {

    private int ID;
    private String NombreJugador;
    private int CantPartidas;
    private int CantVictorias;
    private int MejorPuntaje;
    
    // Restablece las estadisticas del jugador al inicio de cada partida
    public Jugador() {
        CantPartidas = 0;
        CantVictorias = 0;
        MejorPuntaje = 0;
    }
    
    // Permite establecer o cambiar el alias de un jugador
    public void setNombreJugador(String nombre) {

        this.NombreJugador = nombre;
    }
    
    // Coloca un identificador a cada jugador
    public void setID(int numero) {

        this.ID = numero;
    }

    public String getNombreJugador() {
        return NombreJugador;
    }
    
    // Permite consultar el identificador del jugador
    public int getID() {
        return ID;
    }
    
    // Permite consultar la cantidad de partidas jugdas
    public int getCantPartidas() {
        return CantPartidas;
    }
    
    // Permite consultar la cantidad de victorias
    public int getCantVictorias() {
        return CantVictorias;
    }

    // Permite consultar el mejor puntaje obtenido
    public int getMejorPuntaje() {
        return MejorPuntaje;
    }
    
    // Aumenta el contador de partidas
    public void SumarPartidas(){
        CantPartidas++;
    }
    
    // Aumenta el contador de victorias
    public void SumarVictorias(){
        CantVictorias++;
    }
    
    // Actualiza el mejor puntaje cada que uno nuevo sea mayor al actual
    public void ActualizarPuntajes(int Puntaje){
        if (Puntaje > MejorPuntaje){
            MejorPuntaje = Puntaje;
        }
    }
}
