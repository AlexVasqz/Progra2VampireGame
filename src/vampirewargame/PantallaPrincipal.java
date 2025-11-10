package vampirewargame;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PantallaPrincipal extends JFrame {

    private GestionDeJug admin;
    private JFrame anterior;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_HOVER = new Color(235, 60, 60);

    public PantallaPrincipal(GestionDeJug admin, JFrame anterior) {
        this.admin = admin;
        this.anterior = anterior;
        setTitle("Alexve Games");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        configurarFondo("/vampirewargame/Imagenes/fondoPrincipal.jpg", 1000, 700);
        setLayout(new BorderLayout());
        
        JPanel panelSuperior = new JPanel();
        panelSuperior.setOpaque(false);
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(40, 0, 30, 0));

        JLabel lblTitulo = new JLabel("VAMPIRE WARGAME");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 48));
        lblTitulo.setForeground(COLOR_ROJO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblUsuario = new JLabel("Jugador: " + admin.getConectado().getNombre());
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 20));
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panelSuperior.add(lblTitulo);
        panelSuperior.add(Box.createRigidArea(new Dimension(0, 10)));
        panelSuperior.add(lblUsuario);
        
        add(panelSuperior, BorderLayout.NORTH);

       
        JPanel panelCentral = new JPanel();
        panelCentral.setOpaque(false);
        panelCentral.setLayout(new GridLayout(4, 1, 0, 25));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(60, 300, 80, 300));

        JButton btnJugar = new JButton("JUGAR");
        JButton btnCuenta = new JButton("MI CUENTA");
        JButton btnReportes = new JButton("REPORTES");
        JButton btnLogout = new JButton("CERRAR SESION");

        JButton[] botones = {btnJugar, btnCuenta, btnReportes, btnLogout};
        for (JButton b : botones) {
            b.setBackground(COLOR_ROJO);
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial", Font.BOLD, 32));
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.setPreferredSize(new Dimension(400, 70));
        }
        
        for (JButton b : botones) {
            b.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    b.setBackground(COLOR_ROJO_HOVER);
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    b.setBackground(COLOR_ROJO);
                }
            });
        }

        btnJugar.addActionListener(e -> iniciarJuego());
        btnCuenta.addActionListener(e -> {
            PantallaMiCuenta cuenta = new PantallaMiCuenta(admin, this);
            cuenta.setVisible(true);
            this.setVisible(false);
        });
        btnReportes.addActionListener(e -> {
            PantallaReportes reportes = new PantallaReportes(admin, this);
            reportes.setVisible(true);
            this.setVisible(false);
        });
        btnLogout.addActionListener(e -> {
            admin.cerrarSesion();
            PantallaDeinicio inicio = new PantallaDeinicio(admin);
            inicio.setVisible(true);
            this.dispose();
        });

        panelCentral.add(btnJugar);
        panelCentral.add(btnCuenta);
        panelCentral.add(btnReportes);
        panelCentral.add(btnLogout);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInferior.setOpaque(false);
        panelInferior.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 20));
        
        JButton btnVolver = new JButton("VOLVER");
        btnVolver.setFont(new Font("Arial", Font.BOLD, 18));
        btnVolver.setBackground(new Color(60, 60, 60));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFocusPainted(false);
        btnVolver.setBorderPainted(false);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnVolver.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnVolver.setBackground(new Color(80, 80, 80));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnVolver.setBackground(new Color(60, 60, 60));
            }
        });
        
        btnVolver.addActionListener(e -> {
            anterior.setVisible(true);
            this.dispose();
        });
        panelInferior.add(btnVolver);

        add(panelCentral, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void configurarFondo(String ruta, int anchoFallback, int altoFallback) {
        int ancho = getWidth();
        int alto = getHeight();
        if (ancho <= 0 || alto <= 0) {
            ancho = anchoFallback;
            alto = altoFallback;
        }
        ImageIcon original = new ImageIcon(getClass().getResource(ruta));
        Image escalada = original.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        JLabel fondo = new JLabel(new ImageIcon(escalada));
        fondo.setLayout(new BorderLayout());
        setContentPane(fondo);
    }

    private void iniciarJuego() {
        List<Jugador> jugadores = admin.getListaJugadores();
        
        if (jugadores.size() < 2) {
                JOptionPane.showMessageDialog(this, "Necesitas al menos 2 jugadores registrados para jugar");
            return;
        }
        
        List<String> nombresOponentes = new ArrayList<>();
        for (Jugador j : jugadores) {
            if (!j.getNombre().equals(admin.getConectado().getNombre())) {
                nombresOponentes.add(j.getNombre());
            }
        }
        
        if (nombresOponentes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay oponentes disponibles. Necesitas al menos 2 jugadores registrados.");
            return;
        }
        
        String oponenteNombre = (String) JOptionPane.showInputDialog(this, 
                "Selecciona tu oponente:", 
                "Elegir Oponente",
                JOptionPane.QUESTION_MESSAGE, 
                null, 
                nombresOponentes.toArray(), 
                nombresOponentes.get(0));
        
        if (oponenteNombre == null) {
            return;
        }
        
        Jugador oponente = admin.buscarJugador(oponenteNombre);
        
        if (oponente == null) {
            JOptionPane.showMessageDialog(this, "Error al encontrar el oponente");
            return;
        }
        
        PantallaJuego juego = new PantallaJuego(admin, this, admin.getConectado(), oponente);
        juego.setVisible(true);
        this.setVisible(false);
    }
}