package vampirewargame;

import java.util.Calendar;

public class Jugador {

    private String nombre;
    private String contra;
    private int puntos;
    private Calendar fechaRegistro;
    private boolean estaConectado;

    public Jugador(String nombre, String contra) {
        this.nombre = nombre;
        this.contra = contra;
        this.puntos = 0;
        this.fechaRegistro = Calendar.getInstance();
        this.estaConectado = true;
    }

    public final String getNombre() {
        return nombre;
    }

    public final String getContra() {
        return contra;
    }

    public void setContra(String clave) {
        this.contra = clave;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public Calendar getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean estaConect() {
        return estaConectado;
    }

    public void setConectado(boolean activo) {
        this.estaConectado = activo;
    }

    public String fechatoString() {
        int dia = fechaRegistro.get(Calendar.DAY_OF_MONTH);
        int mes = fechaRegistro.get(Calendar.MONTH) + 1;
        int ano = fechaRegistro.get(Calendar.YEAR);
        return dia + "/" + mes + "/" + ano;
    }
}
