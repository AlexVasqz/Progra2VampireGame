package vampirewargame;

import java.util.List;

public interface Almacenamiento {
    
    void agregarJugador(Jugador jugador);
    
    void eliminarJugador(Jugador jugador);
    
    Jugador buscarJugador(String nombre);
    
    List<Jugador> obtenerJugadores();
    
    void agregarLog(String log);
    
    List<String> obtenerLogs();
    
}

