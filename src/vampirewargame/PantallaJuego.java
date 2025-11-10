package vampirewargame;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PantallaJuego extends JFrame {
    
    private Timer animacionRuleta;
    private double velocidadRuleta = 0;
    private double anguloActual = 0;
    private String resultadoFinal = null;
    
    private GestionDeJug admin;
    private JFrame anterior;
    private TableroJuego tablero;
    private Jugador jugador1;
    private Jugador jugador2;
    private Partida partida;
    
    private JButton[][] botonesTablero;
    private JLabel lblTurno;
    private JLabel lblPiezaSeleccionada;
    private PanelRuleta panelRuleta;
    private JLabel lblResultadoRuleta;
    private JLabel lblInfo;
    private JButton btnRuleta;
    private JButton btnRetirar;
    
    private int filaSeleccionada = -1;
    private int colSeleccionada = -1;
    private String tipoPiezaRuleta = null;
    private int girosDisponibles = 1;
    private int girosUsados = 0;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_HOVER = new Color(235, 60, 60);
    
    public PantallaJuego(GestionDeJug admin, JFrame anterior, Jugador jugador1, Jugador jugador2) {
        this.admin = admin;
        this.anterior = anterior;
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.tablero = new TableroJuego();
        this.partida = new Partida(jugador1, jugador2);
        
        setTitle("Alexve Games");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(true);
        getContentPane().setBackground(Color.BLACK);
        initComponents();
    }

    private void configurarFondoPantallaCompleta(String ruta) {
        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        ImageIcon original = new ImageIcon(getClass().getResource(ruta));
        Image escalada = original.getImage().getScaledInstance((int) pantalla.getWidth(), (int) pantalla.getHeight(), Image.SCALE_SMOOTH);
        JLabel fondo = new JLabel(new ImageIcon(escalada));
        fondo.setLayout(new BorderLayout());
        setContentPane(fondo);
    }
    
    private void initComponents() {
        configurarFondoPantallaCompleta("/vampirewargame/Imagenes/fondoPrincipal.jpg");
        setLayout(new BorderLayout());
        
        JPanel panelIzquierdo = crearPanelInfo();
        add(panelIzquierdo, BorderLayout.WEST);
        
        JPanel panelTablero = crearPanelTablero();
        add(panelTablero, BorderLayout.CENTER);
        
        actualizarTableroVisual();
        actualizarTurno();
    }
    
    private JPanel crearPanelInfo() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(450, 900));
        panel.setBackground(new Color(10, 10, 10));
        panel.setOpaque(true);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 0, 3, COLOR_ROJO),
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        ));
        
        JLabel lblTitulo = new JLabel("VAMPIRE WARGAME");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 22));
        lblTitulo.setForeground(COLOR_ROJO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTitulo);
        
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        JPanel panelJugadores = new JPanel();
        panelJugadores.setBackground(new Color(25, 25, 25));
        panelJugadores.setOpaque(true);
        panelJugadores.setLayout(new BoxLayout(panelJugadores, BoxLayout.Y_AXIS));
        panelJugadores.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 80), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panelJugadores.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelJugadores.setMaximumSize(new Dimension(380, 120));
        
        JLabel lblJugadoresTitulo = new JLabel("JUGADORES:");
        lblJugadoresTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblJugadoresTitulo.setForeground(new Color(200, 200, 200));
        lblJugadoresTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblBlancas = new JLabel("Rojas: " + jugador1.getNombre());
        lblBlancas.setFont(new Font("Arial", Font.PLAIN, 16));
        lblBlancas.setForeground(Color.WHITE);
        lblBlancas.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblNegras = new JLabel("Negras: " + jugador2.getNombre());
        lblNegras.setFont(new Font("Arial", Font.PLAIN, 16));
        lblNegras.setForeground(Color.WHITE);
        lblNegras.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panelJugadores.add(lblJugadoresTitulo);
        panelJugadores.add(Box.createRigidArea(new Dimension(0, 10)));
        panelJugadores.add(lblBlancas);
        panelJugadores.add(Box.createRigidArea(new Dimension(0, 8)));
        panelJugadores.add(lblNegras);
        
        panel.add(panelJugadores);
        
        panel.add(Box.createRigidArea(new Dimension(0, 25)));
        
        lblTurno = new JLabel("Turno: Rojas");
        lblTurno.setFont(new Font("Arial", Font.BOLD, 18));
        lblTurno.setForeground(Color.WHITE);
        lblTurno.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTurno);
        
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        JLabel lblRuletaTitulo = new JLabel("RULETA:");
        lblRuletaTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblRuletaTitulo.setForeground(Color.RED);
        lblRuletaTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblRuletaTitulo);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        panelRuleta = new PanelRuleta();
        panelRuleta.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(panelRuleta);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        lblResultadoRuleta = new JLabel("Gira la ruleta");
        lblResultadoRuleta.setFont(new Font("Arial", Font.BOLD, 18));
        lblResultadoRuleta.setForeground(Color.WHITE);
        lblResultadoRuleta.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblResultadoRuleta);
        
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        btnRuleta = new JButton("GIRAR RULETA");
        btnRuleta.setFont(new Font("Arial", Font.BOLD, 16));
        btnRuleta.setBackground(COLOR_ROJO);
        btnRuleta.setForeground(Color.WHITE);
        btnRuleta.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRuleta.setFocusPainted(false);
        btnRuleta.setBorderPainted(false);
        btnRuleta.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRuleta.setMaximumSize(new Dimension(200, 45));
        
        btnRuleta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (btnRuleta.isEnabled()) {
                    btnRuleta.setBackground(COLOR_ROJO_HOVER);
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnRuleta.setBackground(COLOR_ROJO);
            }
        });
        
        btnRuleta.addActionListener(e -> girarRuleta());
        panel.add(btnRuleta);
        
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        lblPiezaSeleccionada = new JLabel("Pieza: Ninguna");
        lblPiezaSeleccionada.setFont(new Font("Arial", Font.PLAIN, 14));
        lblPiezaSeleccionada.setForeground(new Color(200, 200, 200));
        lblPiezaSeleccionada.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblPiezaSeleccionada);
        
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        lblInfo = new JLabel("<html><center>Gira la ruleta<br>para empezar tu turno</center></html>");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 14));
        lblInfo.setForeground(new Color(150, 150, 150));
        lblInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblInfo);
        
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        btnRetirar = new JButton("RETIRARSE");
        btnRetirar.setFont(new Font("Arial", Font.BOLD, 14));
        btnRetirar.setBackground(new Color(80, 0, 0));
        btnRetirar.setForeground(Color.WHITE);
        btnRetirar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRetirar.setFocusPainted(false);
        btnRetirar.setBorderPainted(false);
        btnRetirar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRetirar.setMaximumSize(new Dimension(180, 40));
        
        btnRetirar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnRetirar.setBackground(new Color(120, 0, 0));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnRetirar.setBackground(new Color(80, 0, 0));
            }
        });
        
        btnRetirar.addActionListener(e -> retirarse());
        panel.add(btnRetirar);
        
        return panel;
    }
    
    private JPanel crearPanelTablero() {
        JPanel panelContenedor = new JPanel(new GridBagLayout());
        panelContenedor.setOpaque(false);
        
        JPanel panel = new JPanel(new GridLayout(6, 6, 3, 3));
        panel.setBackground(new Color(50, 50, 50));
        panel.setBorder(BorderFactory.createLineBorder(COLOR_ROJO, 5));
        
        botonesTablero = new JButton[6][6];
        
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(100, 100));
                btn.setFont(new Font("Arial", Font.BOLD, 14));
                btn.setFocusPainted(false);
                btn.setBorderPainted(true);
                btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
                
                Color colorClaro;
                Color colorOscuro;
                
                if ((i + j) % 2 == 0) {
                    colorClaro = new Color(220, 200, 170);
                    colorOscuro = new Color(200, 180, 150);
                    btn.setBackground(colorClaro);
                } else {
                    colorClaro = new Color(140, 100, 70);
                    colorOscuro = new Color(120, 80, 50);
                    btn.setBackground(colorOscuro);
                }
                
                final int fila = i;
                final int col = j;
                final Color colorNormal = btn.getBackground();
                final Color colorHover = (i + j) % 2 == 0 ? new Color(240, 220, 190) : new Color(160, 120, 90);
                
                btn.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        if (fila != filaSeleccionada || col != colSeleccionada) {
                            btn.setBackground(colorHover);
                        }
                    }
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        if (fila != filaSeleccionada || col != colSeleccionada) {
                            btn.setBackground(colorNormal);
                        }
                    }
                });
                
                btn.addActionListener(e -> seleccionarCasilla(fila, col));
                
                botonesTablero[i][j] = btn;
                panel.add(btn);
            }
        }
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panelContenedor.add(panel, gbc);
        
        return panelContenedor;
    }
    
    private void actualizarTableroVisual() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                Piezas pieza = tablero.getPieza(i, j);
                JButton btn = botonesTablero[i][j];
                
                if (pieza == null) {
                    btn.setText("");
                    btn.setIcon(null);
                } else {
                    btn.setText("");
                    ImageIcon icono = obtenerIconoPieza(pieza);
                    if (icono != null) {
                        btn.setIcon(icono);
                    } else {
                        String texto = obtenerNombrePieza(pieza);
                        btn.setText(texto);
                        if (pieza.esBlanca()) {
                            btn.setForeground(Color.BLUE);
                        } else {
                            btn.setForeground(Color.RED);
                        }
                    }
                }
            }
        }
    }
    
    private String obtenerNombrePieza(Piezas pieza) {
        if (pieza instanceof HombreLobo) return "LOBO";
        if (pieza instanceof Vampiro) return "VAMP";
        if (pieza instanceof Muerte) return "MUERTE";
        if (pieza instanceof Zombie) return "ZOMBIE";
        return "???";
    }
    
    private ImageIcon obtenerIconoPieza(Piezas pieza) {
        String nombreArchivo = "";
        
        if (pieza instanceof HombreLobo) {
            nombreArchivo = pieza.esBlanca() ? "HombreLoboRojo.png" : "HombreLoboNegro.png";
        } else if (pieza instanceof Vampiro) {
            nombreArchivo = pieza.esBlanca() ? "VampiroRojo.png" : "VampiroNegro.png";
        } else if (pieza instanceof Muerte) {
            nombreArchivo = pieza.esBlanca() ? "MuerteRojo.png" : "MuerteNegra.png";
        } else if (pieza instanceof Zombie) {
            nombreArchivo = pieza.esBlanca() ? "ZombieRojo.png" : "ZombieNegro.png";
        }
        
        if (nombreArchivo.isEmpty()) {
            return null;
        }
        
        try {
            java.net.URL imgURL = getClass().getResource("/vampirewargame/Imagenes/" + nombreArchivo);
            if (imgURL != null) {
                ImageIcon icon = new ImageIcon(imgURL);
                Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception e) {
            System.out.println("Error cargando imagen: " + nombreArchivo);
        }
        
        return null;
    }
    
    private void girarRuleta() {
        if (girosUsados >= girosDisponibles) {
            JOptionPane.showMessageDialog(this, "Ya no tienes giros disponibles");
            return;
        }
        
        List<String> piezasDisponibles = obtenerPiezasDisponibles();
        
        if (piezasDisponibles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No tienes piezas disponibles. Pierdes el turno.");
            cambiarTurno();
            return;
        }
        
        java.util.Random rand = new java.util.Random();
        resultadoFinal = piezasDisponibles.get(rand.nextInt(piezasDisponibles.size()));
        
        int anguloInicial = 0;
        if (resultadoFinal.equals("LOBO")) {
            anguloInicial = 0;
        } else if (resultadoFinal.equals("VAMPIRO")) {
            anguloInicial = 120;
        } else if (resultadoFinal.equals("MUERTE")) {
            anguloInicial = 240;
        }
        
        int anguloDestino = 270 - anguloInicial;
        if (anguloDestino < 0) {
            anguloDestino += 360;
        }
        
        int vueltasExtra = 3 + rand.nextInt(3);
        int anguloFinal = (vueltasExtra * 360) + anguloDestino;
        
        btnRuleta.setEnabled(false);
        lblResultadoRuleta.setText("Girando...");
        lblInfo.setText("<html><center>Girando ruleta...</center></html>");
        
        velocidadRuleta = 30;
        anguloActual = 0;
        
        animacionRuleta = new Timer(20, e -> {
            anguloActual += velocidadRuleta;
            panelRuleta.setAngulo(anguloActual);
            
            if (anguloActual < anguloFinal - 360) {
                velocidadRuleta = Math.max(25, velocidadRuleta);
            } else {
                velocidadRuleta *= 0.96;
            }
            
            if (velocidadRuleta < 0.5 && anguloActual >= anguloFinal) {
                animacionRuleta.stop();
                finalizarAnimacionRuleta();
            }
        });
        
        animacionRuleta.start();
    }
    
    private void finalizarAnimacionRuleta() {
        tipoPiezaRuleta = resultadoFinal;
        girosUsados++;
        
        lblResultadoRuleta.setText("Resultado: " + resultadoFinal);
        
        Timer delayMostrarTexto = new Timer(1000, e -> {
            if (girosUsados >= girosDisponibles) {
                lblInfo.setText("<html><center>Selecciona tu " + tipoPiezaRuleta + "<br>para mover o atacar</center></html>");
            } else {
                btnRuleta.setEnabled(true);
                lblInfo.setText("<html><center>Tienes " + (girosDisponibles - girosUsados) + " giro(s) mas<br>o juega con " + tipoPiezaRuleta + "</center></html>");
            }
            ((Timer)e.getSource()).stop();
        });
        delayMostrarTexto.setRepeats(false);
        delayMostrarTexto.start();
    }
    
    private List<String> obtenerPiezasDisponibles() {
        List<String> disponibles = new ArrayList<>();
        boolean esBlanca = tablero.isTurnoBlancas();
        
        boolean tieneLobo = false;
        boolean tieneVampiro = false;
        boolean tieneMuerte = false;
        
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                Piezas pieza = tablero.getPieza(i, j);
                if (pieza != null && pieza.esBlanca() == esBlanca && pieza.estaViva() && !(pieza instanceof Zombie)) {
                    if (pieza instanceof HombreLobo) tieneLobo = true;
                    if (pieza instanceof Vampiro) tieneVampiro = true;
                    if (pieza instanceof Muerte) tieneMuerte = true;
                }
            }
        }
        
        if (tieneLobo) {
            disponibles.add("LOBO");
            disponibles.add("LOBO");
        }
        if (tieneVampiro) {
            disponibles.add("VAMPIRO");
            disponibles.add("VAMPIRO");
        }
        if (tieneMuerte) {
            disponibles.add("MUERTE");
            disponibles.add("MUERTE");
        }
        
        return disponibles;
    }
    
    private void seleccionarCasilla(int fila, int col) {
        if (tipoPiezaRuleta == null) {
            JOptionPane.showMessageDialog(this, "Primero gira la ruleta");
            return;
        }
        
        if (filaSeleccionada == -1) {
            Piezas pieza = tablero.getPieza(fila, col);
            if (pieza == null) {
                JOptionPane.showMessageDialog(this, "Casilla vacia");
                return;
            }
            
            if (!validarPiezaRuleta(pieza)) {
                JOptionPane.showMessageDialog(this, "Debes seleccionar un " + tipoPiezaRuleta);
                return;
            }
            
            if (!tablero.esPiezaPropia(fila, col)) {
                JOptionPane.showMessageDialog(this, "No es tu pieza");
                return;
            }
            
            filaSeleccionada = fila;
            colSeleccionada = col;
            botonesTablero[fila][col].setBorder(BorderFactory.createLineBorder(Color.GREEN, 3));
            lblPiezaSeleccionada.setText("Pieza: " + obtenerNombrePieza(pieza) + " [" + fila + "," + col + "]");
            lblInfo.setText("<html><center>Selecciona destino<br>o enemigo a atacar</center></html>");
        } else {
            realizarAccion(fila, col);
        }
    }
    
    private boolean validarPiezaRuleta(Piezas pieza) {
        if (tipoPiezaRuleta.equals("LOBO") && pieza instanceof HombreLobo) return true;
        if (tipoPiezaRuleta.equals("VAMPIRO") && pieza instanceof Vampiro) return true;
        if (tipoPiezaRuleta.equals("MUERTE") && pieza instanceof Muerte) return true;
        return false;
    }
    private void realizarAccion(int fila, int col) {
        Piezas piezaOrigen = tablero.getPieza(filaSeleccionada, colSeleccionada);
        Piezas piezaDestino = tablero.getPieza(fila, col);
        
        if (piezaDestino == null) {
            if (piezaOrigen instanceof Muerte) {
                String[] opciones = {"Mover", "Conjurar Zombie", "Cancelar"};
                int opcion = JOptionPane.showOptionDialog(this, "Que deseas hacer?", "Muerte - Casilla vacia",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                
                if (opcion == 0) {
                    moverPieza(fila, col);
                } else if (opcion == 1) {
                    conjurarZombie(fila, col);
                }
            } else {
                moverPieza(fila, col);
            }
        } else if (tablero.esPiezaEnemiga(fila, col)) {
            mostrarOpcionesAtaque(fila, col);
        } else {
            JOptionPane.showMessageDialog(this, "No puedes seleccionar tu propia pieza como destino");
            resetearSeleccion();
        }
    }
    
    private void moverPieza(int fila, int col) {
        if (tablero.moverPieza(filaSeleccionada, colSeleccionada, fila, col)) {
            actualizarTableroVisual();
            JOptionPane.showMessageDialog(this, "Pieza movida exitosamente");
            finalizarTurno();
        } else {
            JOptionPane.showMessageDialog(this, "Movimiento invalido");
            resetearSeleccion();
        }
    }
    
    private void conjurarZombie(int fila, int col) {
        String resultado = tablero.muerteConjurarZombie(filaSeleccionada, colSeleccionada, fila, col);
        actualizarTableroVisual();
        JOptionPane.showMessageDialog(this, resultado);
        finalizarTurno();
    }
    
    private void mostrarOpcionesAtaque(int fila, int col) {
        Piezas piezaOrigen = tablero.getPieza(filaSeleccionada, colSeleccionada);
        
        List<String> opciones = new ArrayList<>();
        opciones.add("Ataque Normal");
        
        if (piezaOrigen instanceof Vampiro) {
            opciones.add("Chupar Sangre");
        } else if (piezaOrigen instanceof Muerte) {
            opciones.add("Lanzar Lanza");
            opciones.add("Ataque con Zombie");
        }
        opciones.add("Cancelar");
        
        String[] opcionesArray = opciones.toArray(new String[0]);
        int opcion = JOptionPane.showOptionDialog(this, "Tipo de ataque:", "Atacar enemigo",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcionesArray, opcionesArray[0]);
        
        if (opcion == -1 || opcion == opciones.size() - 1) {
            resetearSeleccion();
            return;
        }
        
        String resultado = "";
        
        if (opcionesArray[opcion].equals("Ataque Normal")) {
            resultado = tablero.atacarNormal(filaSeleccionada, colSeleccionada, fila, col);
        } else if (opcionesArray[opcion].equals("Chupar Sangre")) {
            resultado = tablero.vampiroChuparSangre(filaSeleccionada, colSeleccionada, fila, col);
        } else if (opcionesArray[opcion].equals("Lanzar Lanza")) {
            resultado = tablero.muerteLanzarLanza(filaSeleccionada, colSeleccionada, fila, col);
        } else if (opcionesArray[opcion].equals("Ataque con Zombie")) {
            realizarAtaqueZombie(fila, col);
            return;
        }
        
        actualizarTableroVisual();
        JOptionPane.showMessageDialog(this, resultado);
        
        if (resultado.contains("Error")) {
            resetearSeleccion();
        } else {
            verificarFinJuego();
            finalizarTurno();
        }
    }
    
    private void realizarAtaqueZombie(int filaObjetivo, int colObjetivo) {
        String input = JOptionPane.showInputDialog(this, "Ingresa posicion del zombie (fila,col):");
        if (input == null) {
            resetearSeleccion();
            return;
        }
        
        try {
            String[] partes = input.split(",");
            int filaZombie = Integer.parseInt(partes[0].trim());
            int colZombie = Integer.parseInt(partes[1].trim());
            
            String resultado = tablero.muerteAtaqueZombie(filaSeleccionada, colSeleccionada, 
                    filaZombie, colZombie, filaObjetivo, colObjetivo);
            
            actualizarTableroVisual();
            JOptionPane.showMessageDialog(this, resultado);
            
            if (resultado.contains("Error")) {
                resetearSeleccion();
            } else {
                verificarFinJuego();
                finalizarTurno();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Formato invalido. Usa: fila,col");
            resetearSeleccion();
        }
    }
    
    private void finalizarTurno() {
        resetearSeleccion();
        cambiarTurno();
    }
    
    private void cambiarTurno() {
        tablero.cambiarTurno();
        tipoPiezaRuleta = null;
        girosUsados = 0;
        resultadoFinal = null;
        
        int piezasPerdidas = tablero.contarPiezasPerdidas(tablero.isTurnoBlancas());
        if (piezasPerdidas >= 4) {
            girosDisponibles = 3;
        } else if (piezasPerdidas >= 2) {
            girosDisponibles = 2;
        } else {
            girosDisponibles = 1;
        }
        
        actualizarTurno();
        btnRuleta.setEnabled(true);
        lblResultadoRuleta.setText("Gira la ruleta");
        panelRuleta.setAngulo(0);
        lblInfo.setText("<html><center>Gira la ruleta<br>para empezar tu turno</center></html>");
    }
    
    private void actualizarTurno() {
        if (tablero.isTurnoBlancas()) {
            lblTurno.setText("Turno: " + jugador1.getNombre() + " (Rojas)");
        } else {
            lblTurno.setText("Turno: " + jugador2.getNombre() + " (Negras)");
        }
    }
    
    private void resetearSeleccion() {
        if (filaSeleccionada != -1) {
            botonesTablero[filaSeleccionada][colSeleccionada].setBorder(null);
        }
        filaSeleccionada = -1;
        colSeleccionada = -1;
        lblPiezaSeleccionada.setText("Pieza: Ninguna");
    }
    
    private void verificarFinJuego() {
        if (tablero.verificarFinJuego()) {
            String ganador = tablero.getGanador();
            if (ganador == null) {
                return;
            }
            Jugador jugadorGanador = ganador.equals("Blancas") ? jugador1 : jugador2;
            
            partida.terminarPartida(jugadorGanador, false);
            String log = partida.generarLog();
            admin.agregarLog(log);
            
            JOptionPane.showMessageDialog(this, log);
            
            anterior.setVisible(true);
            this.dispose();
        }
    }
    
    private void retirarse() {
        int confirmar = JOptionPane.showConfirmDialog(this, 
                "Estas seguro de retirarte?\nEl otro jugador ganara automaticamente.", 
                "Retirarse", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        
        if (confirmar == JOptionPane.YES_OPTION) {
            Jugador ganador = tablero.isTurnoBlancas() ? jugador2 : jugador1;
            
            partida.terminarPartida(ganador, true);
            String log = partida.generarLog();
            admin.agregarLog(log);
            
            JOptionPane.showMessageDialog(this, log);
            
            anterior.setVisible(true);
            this.dispose();
        }
    }
}

