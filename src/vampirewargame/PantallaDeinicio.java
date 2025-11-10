package vampirewargame;

import javax.swing.*;
import java.awt.*;

public class PantallaDeinicio extends JFrame {

    private GestionDeJug admin;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_HOVER = new Color(235, 60, 60);

    public PantallaDeinicio(GestionDeJug admin) {
        this.admin = admin;
        setTitle("Alexve Games");

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        configurarFondo();
        setLayout(new BorderLayout());

        JPanel panelTitulo = new JPanel();
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BoxLayout(panelTitulo, BoxLayout.Y_AXIS));
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(80, 0, 50, 0));
        
        JLabel lblTitulo = new JLabel("VAMPIRE WARGAME", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 72));
        lblTitulo.setForeground(COLOR_ROJO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitulo = new JLabel("Lords of Shadow", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Serif", Font.ITALIC, 28));
        lblSubtitulo.setForeground(new Color(200, 200, 200));
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createRigidArea(new Dimension(0, 15)));
        panelTitulo.add(lblSubtitulo);
        add(panelTitulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel();
        panelBotones.setOpaque(false);
        panelBotones.setLayout(new GridLayout(3, 1, 0, 25));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(50, 350, 150, 350));
        
        JButton btnLogin = new JButton("INICIAR SESIÓN");
        JButton btnCrear = new JButton("CREAR JUGADOR");
        JButton btnSalir = new JButton("SALIR");

        JButton[] botones = {btnLogin, btnCrear, btnSalir};
        for (JButton btn : botones) {
            btn.setFont(new Font("Arial", Font.BOLD, 32));
            btn.setBackground(COLOR_ROJO);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        
        for (JButton btn : botones) {
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(COLOR_ROJO_HOVER);
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(COLOR_ROJO);
                }
            });
        }

        btnLogin.addActionListener(e -> {
            PantallaLogin login = new PantallaLogin(admin, this);
            login.setVisible(true);
            this.setVisible(false);
        });

        btnCrear.addActionListener(e -> {
            PantallaCrearJugador crear = new PantallaCrearJugador(admin, this);
            crear.setVisible(true);
            this.setVisible(false);
        });

        btnSalir.addActionListener(e -> System.exit(0));

        panelBotones.add(btnLogin);
        panelBotones.add(btnCrear);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.CENTER);
    }

    private void configurarFondo() {
        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        ImageIcon original = new ImageIcon(getClass().getResource("/vampirewargame/Imagenes/fondoDeInicio.jpg"));
        Image escalada = original.getImage().getScaledInstance((int) pantalla.getWidth(), (int) pantalla.getHeight(), Image.SCALE_SMOOTH);
        JLabel fondo = new JLabel(new ImageIcon(escalada));
        fondo.setLayout(new BorderLayout());
        setContentPane(fondo);
    }
}
