package vampirewargame;

import javax.swing.*;
import java.awt.*;

public class PantallaReportes extends JFrame {

    private GestionDeJug admin;
    private JFrame anterior;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_HOVER = new Color(235, 60, 60);

    public PantallaReportes(GestionDeJug admin, JFrame anterior) {
        this.admin = admin;
        this.anterior = anterior;
        setTitle("Alexve Games");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        configurarFondo("/vampirewargame/Imagenes/fondoReportes.jpg", 800, 600);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("REPORTES");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 44));
        lblTitulo.setForeground(COLOR_ROJO);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.setOpaque(false);
        
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 20, 0));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 100, 20, 100));
        
        JButton btnRanking = new JButton("RANKING");
        btnRanking.setFont(new Font("Arial", Font.BOLD, 22));
        btnRanking.setBackground(COLOR_ROJO);
        btnRanking.setForeground(Color.WHITE);
        btnRanking.setFocusPainted(false);
        btnRanking.setBorderPainted(false);
        btnRanking.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnRanking.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnRanking.setBackground(COLOR_ROJO_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnRanking.setBackground(COLOR_ROJO);
            }
        });
        
        JButton btnLogs = new JButton("MIS LOGS");
        btnLogs.setFont(new Font("Arial", Font.BOLD, 22));
        btnLogs.setBackground(COLOR_ROJO);
        btnLogs.setForeground(Color.WHITE);
        btnLogs.setFocusPainted(false);
        btnLogs.setBorderPainted(false);
        btnLogs.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnLogs.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogs.setBackground(COLOR_ROJO_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogs.setBackground(COLOR_ROJO);
            }
        });
        
        panelBotones.add(btnRanking);
        panelBotones.add(btnLogs);
        
        DefaultListModel<String> modelo = new DefaultListModel<>();
        JList<String> lista = new JList<>(modelo);
        lista.setFont(new Font("Arial", Font.PLAIN, 18));
        lista.setForeground(Color.WHITE);
        lista.setBackground(new Color(30, 30, 30));
        lista.setSelectionBackground(COLOR_ROJO);
        lista.setSelectionForeground(Color.WHITE);
        
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 50, 20, 50),
            BorderFactory.createLineBorder(COLOR_ROJO, 2)
        ));
        scroll.getViewport().setBackground(new Color(30, 30, 30));
        
        btnRanking.addActionListener(e -> {
            modelo.clear();
            java.util.List<Jugador> jugadores = new java.util.ArrayList<>(admin.getListaJugadores());
            jugadores.sort((j1, j2) -> Integer.compare(j2.getPuntos(), j1.getPuntos()));
            
            int pos = 1;
            for (Jugador j : jugadores) {
                if (j.estaConect()) {
                    modelo.addElement(pos + ". " + j.getNombre() + " - " + j.getPuntos() + " puntos");
                    pos++;
                }
            }
            
            if (modelo.isEmpty()) {
                modelo.addElement("No hay jugadores registrados");
            }
        });
        
        btnLogs.addActionListener(e -> {
            modelo.clear();
            Jugador conectado = admin.getConectado();
            
            if (conectado == null) {
                modelo.addElement("No hay usuario conectado");
                return;
            }
            
            java.util.List<String> logs = admin.obtenerLogsJugador(conectado);
            
            if (logs.isEmpty()) {
                modelo.addElement("No tienes partidas jugadas aun");
            } else {
                for (int i = logs.size() - 1; i >= 0; i--) {
                    modelo.addElement(logs.get(i));
                }
            }
        });
        
        btnRanking.doClick();
        
        panelCentral.add(panelBotones, BorderLayout.NORTH);
        panelCentral.add(scroll, BorderLayout.CENTER);
        
        add(panelCentral, BorderLayout.CENTER);
        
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
}
