package vampirewargame;

import java.util.ArrayList;
import java.util.List;

public class GestionDeJug implements Almacenamiento {

    private List<Jugador> listaJugadores;
    private Jugador conectado;
    private List<String> logs;

    public GestionDeJug() {
        listaJugadores = new ArrayList<>();
        conectado = null;
        logs = new ArrayList<>();
    }

    public void agregarJugador(Jugador jugador) {
        listaJugadores.add(jugador);
    }

    public void eliminarJugador(Jugador jugador) {
        listaJugadores.remove(jugador);
    }

    public Jugador buscarJugador(String nombre) {
        try {
            if (nombre == null) {
                return null;
            }
            for (Jugador j : listaJugadores) {
                if (j.getNombre().equals(nombre)) {
                    return j;
                }
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public List<Jugador> obtenerJugadores() {
        return listaJugadores;
    }

    public void agregarLog(String log) {
        logs.add(log);
    }

    public List<String> obtenerLogs() {
        return logs;
    }

    public boolean iniciarSesion(String nombre, String contra) {
        try {
            if (nombre == null || contra == null) {
                return false;
            }
            for (Jugador j : listaJugadores) {
                if (j.getNombre().equals(nombre) && j.getContra().equals(contra)) {
                    conectado = j;
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean registrarJugador(String nombre, String clave) {
        try {
            if (nombre == null || nombre.trim().isEmpty()) {
                return false;
            }
            if (clave == null || clave.length() != 5) {
                return false;
            }
            if (!validarPassword(clave)) {
                return false;
            }
            for (Jugador j : listaJugadores) {
                if (j.getNombre().equals(nombre)) {
                    return false;
                }
            }
            Jugador nuevo = new Jugador(nombre, clave);
            listaJugadores.add(nuevo);
            conectado = nuevo;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean validarPassword(String clave) {
        boolean tieneMayuscula = false;
        boolean tieneEspecial = false;
        boolean tieneNumero = false;
        
        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            }
            if (Character.isDigit(c)) {
                tieneNumero = true;
            }
            if (!Character.isLetterOrDigit(c)) {
                tieneEspecial = true;
            }
        }
        
        return tieneMayuscula && tieneEspecial && tieneNumero;
    }

    public void cerrarSesion() {
        conectado = null;
    }

    public Jugador getConectado() {
        return conectado;
    }

    public List<Jugador> getListaJugadores() {
        return listaJugadores;
    }

    public void eliminarConectado() {
        if (conectado != null) {
            listaJugadores.remove(conectado);
            conectado = null;
        }
    }

    public List<String> obtenerLogsJugador(Jugador jugador) {
        List<String> logsJugador = new ArrayList<>();
        for (String log : logs) {
            if (log.contains(jugador.getNombre())) {
                logsJugador.add(log);
            }
        }
        return logsJugador;
    }
}
