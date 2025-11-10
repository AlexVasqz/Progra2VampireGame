package vampirewargame;

public class VampireWargame {

    public static void main(String[] args) {
        GestionDeJug admin = new GestionDeJug();
        PantallaDeinicio inicio = new PantallaDeinicio(admin);
        inicio.setVisible(true);
    }
}

