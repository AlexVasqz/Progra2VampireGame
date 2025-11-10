package vampirewargame;

public abstract class Piezas {
     protected int vida;
    protected int escudo;
    protected int ataque;
    protected boolean blanca;

    public Piezas(int vida, int escudo, int ataque, boolean blanca) {
        this.vida = vida;
        this.escudo = escudo;
        this.ataque = ataque;
        this.blanca = blanca;
    }
    
    public final int getVida() {
        return vida; }
    public final int getEscudo() { 
        return escudo; }
    public final int getAtaque() { 
        return ataque; }
    public final boolean esBlanca() { 
        return blanca; }

    
    public void atacar(Piezas objetivo) {
        if (objetivo == null || !objetivo.estaViva()) 
            return;
        int dano = this.ataque;

        int escudoAtacado= Math.min(objetivo.escudo, dano);
        objetivo.escudo -= escudoAtacado;
        int restante = dano - escudoAtacado;
        objetivo.vida -= restante;

        if (objetivo.vida < 0) objetivo.vida = 0;
    }

   
    public abstract void ataqueEspecial(Piezas objetivo);

   
    public int movimientoMax() { 
        return 1; }

   
    public boolean puedeMoverse() {
        return true; }

   
    public final boolean estaViva() { 
        return vida > 0; }

   
    
}
    
