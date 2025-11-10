package vampirewargame;

public class Vampiro extends Piezas {

    public Vampiro(boolean blanca) {
        super(4, 5, 3, blanca);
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
        this.vida += 1;
    }
    
}
