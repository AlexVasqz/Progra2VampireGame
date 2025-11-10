package vampirewargame;

import javax.swing.*;
import java.awt.*;

public class PantallaCrearJugador extends JFrame {

    private GestionDeJug admin;
    private JFrame anterior;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_HOVER = new Color(235, 60, 60);

    public PantallaCrearJugador(GestionDeJug admin, JFrame anterior) {
        this.admin = admin;
        this.anterior = anterior;
        setTitle("Alexve Games");
        setSize(900, 600); 
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        configurarFondo("/vampirewargame/Imagenes/fondoCrearJugador.jpg", 900, 600);
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("CREAR NUEVO JUGADOR");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 36));
        lblTitulo.setForeground(COLOR_ROJO);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Arial", Font.BOLD, 20));

        JTextField tfUser = new JTextField(25);
        tfUser.setFont(new Font("Arial", Font.PLAIN, 22));
        tfUser.setBackground(new Color(40, 40, 40));
        tfUser.setForeground(Color.WHITE);
        tfUser.setCaretColor(Color.WHITE);
        tfUser.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_ROJO, 2),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setForeground(Color.WHITE);
        lblPass.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel lblRequisitos = new JLabel("(5 caracteres, 1 mayuscula, 1 numero, 1 especial)");
        lblRequisitos.setForeground(new Color(180, 180, 180));
        lblRequisitos.setFont(new Font("Arial", Font.ITALIC, 14));

        JPasswordField pfPass = new JPasswordField(25);
        pfPass.setFont(new Font("Arial", Font.PLAIN, 22));
        pfPass.setBackground(new Color(40, 40, 40));
        pfPass.setForeground(Color.WHITE);
        pfPass.setCaretColor(Color.WHITE);
        pfPass.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_ROJO, 2),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        JCheckBox chkMostrar = new JCheckBox("Mostrar contraseña");
        chkMostrar.setFont(new Font("Arial", Font.PLAIN, 16));
        chkMostrar.setForeground(Color.LIGHT_GRAY);
        chkMostrar.setBackground(Color.BLACK);
        chkMostrar.addActionListener(e -> {
            if (chkMostrar.isSelected()) {
                pfPass.setEchoChar((char) 0);
            } else {
                pfPass.setEchoChar('•');
            }
        });

        JButton btnCrear = new JButton("CREAR JUGADOR");
        btnCrear.setBackground(COLOR_ROJO);
        btnCrear.setForeground(Color.WHITE);
        btnCrear.setFont(new Font("Arial", Font.BOLD, 22));
        btnCrear.setFocusPainted(false);
        btnCrear.setBorderPainted(false);
        btnCrear.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCrear.setPreferredSize(new Dimension(300, 55));
        
        btnCrear.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCrear.setBackground(COLOR_ROJO_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCrear.setBackground(COLOR_ROJO);
            }
        });

       
        btnCrear.addActionListener(e -> {
            String user = tfUser.getText();
            String pass = new String(pfPass.getPassword());
            if (admin.registrarJugador(user, pass)) {
                JOptionPane.showMessageDialog(this, "Jugador creado y logueado con exito");
                PantallaPrincipal main = new PantallaPrincipal(admin, this);
                main.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error: Username ya existe o password invalido\n(Debe tener 5 caracteres, 1 mayuscula, 1 numero y 1 especial)");
            }
        });

      
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblUser, gbc);
        gbc.gridx = 1;
        panel.add(tfUser, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblPass, gbc);
        gbc.gridx = 1;
        panel.add(pfPass, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(lblRequisitos, gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(chkMostrar, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(btnCrear, gbc);

        add(panel, BorderLayout.CENTER);
        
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