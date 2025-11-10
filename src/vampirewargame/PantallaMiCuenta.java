package vampirewargame;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.*;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.Image;

public class PantallaMiCuenta extends JFrame {

    private GestionDeJug admin;
    private JFrame anterior;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_HOVER = new Color(235, 60, 60);

    public PantallaMiCuenta(GestionDeJug admin, JFrame anterior) {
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
        configurarFondo("/vampirewargame/Imagenes/fondoMiCuenta.jpg", 800, 600);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("MI PERFIL");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 44));
        lblTitulo.setForeground(COLOR_ROJO);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        add(lblTitulo, BorderLayout.NORTH);

        
        JPanel panelCentral = new JPanel();
        panelCentral.setOpaque(false);
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));

        Jugador j = admin.getConectado();
        
        JPanel panelInfo = new JPanel();
        panelInfo.setBackground(new Color(30, 30, 30, 200));
        panelInfo.setOpaque(true);
        panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));
        panelInfo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_ROJO, 2),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        panelInfo.setMaximumSize(new Dimension(600, 200));

        JLabel lblNombre = new JLabel("Usuario: " + j.getNombre());
        lblNombre.setFont(new Font("Arial", Font.BOLD, 26));
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPuntos = new JLabel("Puntos: " + j.getPuntos());
        lblPuntos.setFont(new Font("Arial", Font.BOLD, 26));
        lblPuntos.setForeground(new Color(255, 215, 0));
        lblPuntos.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblFecha = new JLabel("Registro: " + j.fechatoString());
        lblFecha.setFont(new Font("Arial", Font.PLAIN, 20));
        lblFecha.setForeground(new Color(180, 180, 180));
        lblFecha.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panelInfo.add(lblNombre);
        panelInfo.add(Box.createRigidArea(new Dimension(0, 15)));
        panelInfo.add(lblPuntos);
        panelInfo.add(Box.createRigidArea(new Dimension(0, 15)));
        panelInfo.add(lblFecha);
        
        panelCentral.add(panelInfo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotones.setOpaque(false);
        panelBotones.setMaximumSize(new Dimension(700, 60));

        JButton btnCambiar = new JButton("Cambiar Password");
        btnCambiar.setBackground(COLOR_ROJO);
        btnCambiar.setForeground(Color.WHITE);
        btnCambiar.setFont(new Font("Arial", Font.BOLD, 18));
        btnCambiar.setFocusPainted(false);
        btnCambiar.setBorderPainted(false);
        btnCambiar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCambiar.setPreferredSize(new Dimension(240, 50));
        
        btnCambiar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCambiar.setBackground(COLOR_ROJO_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCambiar.setBackground(COLOR_ROJO);
            }
        });

        btnCambiar.addActionListener(e -> {
            boolean passwordCorrecto = false;
            String actual = "";
            
            while (!passwordCorrecto) {
                JPasswordField pfActual = new JPasswordField();
                int opcion = JOptionPane.showConfirmDialog(
                    this,
                    pfActual,
                    "Ingresa tu password actual:",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
                );
                
                if (opcion != JOptionPane.OK_OPTION) {
                    return;
                }
                
                actual = new String(pfActual.getPassword());
                if (actual.equals(j.getContra())) {
                    passwordCorrecto = true;
                } else {
                    JOptionPane.showMessageDialog(this, "Password actual incorrecto. Intenta de nuevo.");
                }
            }
            
            boolean passwordNuevoValido = false;
            String nuevo = "";
            
            while (!passwordNuevoValido) {
                JPasswordField pfNuevo = new JPasswordField();
                int opcion2 = JOptionPane.showConfirmDialog(
                    this,
                    pfNuevo,
                    "Nuevo password (5 caracteres, 1 mayuscula, 1 numero, 1 especial):",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
                );
                
                if (opcion2 != JOptionPane.OK_OPTION) {
                    return;
                }
                
                nuevo = new String(pfNuevo.getPassword());
                
                if (nuevo.length() == 5 && validarPassword(nuevo)) {
                    passwordNuevoValido = true;
                } else {
                    JOptionPane.showMessageDialog(this, "Error: Password debe tener 5 caracteres, 1 mayuscula, 1 numero y 1 especial. Intenta de nuevo.");
                }
            }
            
            j.setContra(nuevo);
            JOptionPane.showMessageDialog(this, "Password cambiado exitosamente!");
        });

        JButton btnEliminar = new JButton("Eliminar Cuenta");
        btnEliminar.setBackground(COLOR_ROJO);
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 18));
        btnEliminar.setFocusPainted(false);
        btnEliminar.setBorderPainted(false);
        btnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEliminar.setPreferredSize(new Dimension(240, 50));
        
        btnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnEliminar.setBackground(COLOR_ROJO_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnEliminar.setBackground(COLOR_ROJO);
            }
        });

        btnEliminar.addActionListener(e -> {
            int confirmar = JOptionPane.showConfirmDialog(
                this, 
                "Estas seguro de eliminar tu cuenta?\nEsta accion NO se puede deshacer.", 
                "Confirmar Eliminacion", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }
            
            JPasswordField pfConfirmar = new JPasswordField();
            int opcion = JOptionPane.showConfirmDialog(
                this,
                pfConfirmar,
                "Confirma tu password para continuar:",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (opcion != JOptionPane.OK_OPTION) {
                return;
            }
            
            String pass = new String(pfConfirmar.getPassword());
            
            if (pass.equals(j.getContra())) {
                admin.eliminarConectado();
                JOptionPane.showMessageDialog(this, "Cuenta eliminada exitosamente");
                PantallaDeinicio inicio = new PantallaDeinicio(admin);
                inicio.setVisible(true);
                anterior.dispose();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Password incorrecto. No se elimino la cuenta");
            }
        });

        panelBotones.add(btnCambiar);
        panelBotones.add(btnEliminar);
        
        panelCentral.add(panelBotones);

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

    private boolean validarPassword(String clave) {
        boolean tieneMayuscula = false;
        boolean tieneEspecial = false;
        boolean tieneNumero = false;
        
        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            }
            if (Character.isDigit(c)) {
                tieneNumero = true;
            }
            if (!Character.isLetterOrDigit(c)) {
                tieneEspecial = true;
            }
        }
        
        return tieneMayuscula && tieneEspecial && tieneNumero;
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