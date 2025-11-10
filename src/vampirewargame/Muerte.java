package vampirewargame;

public final class Muerte extends Piezas {

    public Muerte(boolean blanca) {
        super(5, 3, 4, blanca); 
    }

    public void ataqueEspecial(Piezas objetivo) {
        if (objetivo == null || !objetivo.estaViva())
            return;
        int dano = this.ataque / 2; 
        objetivo.vida -= dano;
        if (objetivo.vida < 0) objetivo.vida = 0;
    }


    public Zombie conjurarZombie() {
        return new Zombie(this.blanca);
    }

    public void ordenarZombieAtacar(Zombie zombie, Piezas objetivo) {
        if (zombie == null || objetivo == null || !objetivo.estaViva()) 
            return;
        int dano = 1;
        int escudoAtacado = Math.min(objetivo.escudo, dano);
        objetivo.escudo -= escudoAtacado;
        int restante = dano - escudoAtacado;
        objetivo.vida -= restante;
        if (objetivo.vida < 0) objetivo.vida = 0;
    }
}
