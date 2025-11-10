package vampirewargame;

public class Zombie extends Piezas {

    public Zombie(boolean blanca) {
        super(1, 0, 1, blanca); 
    }

 
    public boolean puedeMoverse() { 
        return false; }

    public int movimientoMax() {
        return 0;
    }

    public void ataqueEspecial(Piezas objetivo) {
        if (objetivo == null || !objetivo.estaViva()) 
            return;
        int dano = 1;
        int escudoAtacado = Math.min(objetivo.escudo, dano);
        objetivo.escudo -= escudoAtacado;
        int restante = dano - escudoAtacado;
        objetivo.vida -= restante;
        if (objetivo.vida < 0) objetivo.vida = 0;
    }
}