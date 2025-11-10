package vampirewargame;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author mavasquez
 */
public class PantallaLogin extends JFrame {

    private GestionDeJug admin;
    private JFrame anterior;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_HOVER = new Color(235, 60, 60);

    public PantallaLogin(GestionDeJug admin, JFrame anterior) {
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
        configurarFondo("/vampirewargame/Imagenes/fondoDeInicio.jpg", 900, 600);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("INICIAR SESION");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 36));
        lblTitulo.setForeground(COLOR_ROJO);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

       
        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new GridBagLayout());
        panelCentro.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setFont(new Font("Arial", Font.BOLD, 20));
        lblUser.setForeground(Color.WHITE);
        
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
        lblPass.setFont(new Font("Arial", Font.BOLD, 20));
        lblPass.setForeground(Color.WHITE);
        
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
        chkMostrar.setBackground(Color.BLACK);
        chkMostrar.setForeground(Color.LIGHT_GRAY);
        chkMostrar.addActionListener(e -> {
            if (chkMostrar.isSelected()) {
                pfPass.setEchoChar((char) 0); 
            } else {
                pfPass.setEchoChar('•'); 
            }
        });

        JButton btnLogin = new JButton("ENTRAR");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 22));
        btnLogin.setBackground(COLOR_ROJO);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setPreferredSize(new Dimension(300, 55));
        
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(COLOR_ROJO_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(COLOR_ROJO);
            }
        });

        btnLogin.addActionListener(e -> {
            String user = tfUser.getText();
            String pass = new String(pfPass.getPassword());
            if (admin.iniciarSesion(user, pass)) {
                PantallaPrincipal main = new PantallaPrincipal(admin, this);
                main.setVisible(true);
                this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contrasena incorrectos");
            }
        });

        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelCentro.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panelCentro.add(lblUser, gbc);
        gbc.gridx = 1;
        panelCentro.add(tfUser, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelCentro.add(lblPass, gbc);
        gbc.gridx = 1;
        panelCentro.add(pfPass, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        panelCentro.add(chkMostrar, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panelCentro.add(btnLogin, gbc);

        add(panelCentro, BorderLayout.CENTER);

        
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