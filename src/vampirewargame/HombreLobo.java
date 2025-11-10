package vampirewargame;

public class HombreLobo extends Piezas{

    public HombreLobo(boolean blanca) {
        super(6, 5, 5, blanca); 
    }

    public int movimientoMax() {
        return 2;
    }

    
    public void ataqueEspecial(Piezas objetivo) {
    }
}
