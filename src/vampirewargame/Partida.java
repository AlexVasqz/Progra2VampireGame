package vampirewargame;

import java.util.Calendar;

public class Partida {
    
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador ganador;
    private boolean seRetiro;
    private Calendar fecha;
    
    public Partida(Jugador jugador1, Jugador jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.ganador = null;
        this.seRetiro = false;
        this.fecha = Calendar.getInstance();
    }
    
    public void terminarPartida(Jugador ganador, boolean seRetiro) {
        try {
            if (ganador == null) {
                return;
            }
            this.ganador = ganador;
            this.seRetiro = seRetiro;
            ganador.setPuntos(ganador.getPuntos() + 3);
        } catch (Exception e) {
        }
    }
    
    public String generarLog() {
        try {
            if (ganador == null) {
                return "Partida no terminada";
            }
            
            Jugador perdedor = (ganador == jugador1) ? jugador2 : jugador1;
            
            if (seRetiro) {
                return perdedor.getNombre() + " SE HA RETIRADO, FELICIDADES " + 
                       ganador.getNombre() + ", HAS GANADO 3 PUNTOS";
            } else {
                return ganador.getNombre() + " VENCIO A " + perdedor.getNombre() + 
                       ", FELICIDADES HAS GANADO 3 PUNTOS";
            }
        } catch (Exception e) {
            return "Error al generar log";
        }
    }
    
    public Jugador getJugador1() {
        return jugador1;
    }
    
    public Jugador getJugador2() {
        return jugador2;
    }
    
    public Jugador getGanador() {
        return ganador;
    }
    
    public boolean isSeRetiro() {
        return seRetiro;
    }
    
    public Calendar getFecha() {
        return fecha;
    }
}

