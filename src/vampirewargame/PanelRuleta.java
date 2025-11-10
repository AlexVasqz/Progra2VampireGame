package vampirewargame;

import javax.swing.*;
import java.awt.*;

public class PanelRuleta extends JPanel {
    
    private double anguloRotacion = 0;
    private ImageIcon iconoLobo;
    private ImageIcon iconoVampiro;
    private ImageIcon iconoMuerte;
    private static final Color COLOR_ROJO = new Color(200, 20, 20);
    private static final Color COLOR_ROJO_BORDE = new Color(235, 60, 60);
    
    public PanelRuleta() {
        setPreferredSize(new Dimension(200, 200));
        setMaximumSize(new Dimension(200, 200));
        setMinimumSize(new Dimension(200, 200));
        setBackground(Color.BLACK);
        cargarIconos();
    }
    
    private void cargarIconos() {
        try {
            iconoLobo = cargarIcono("HombreLoboRojo.png");
            iconoVampiro = cargarIcono("VampiroRojo.png");
            iconoMuerte = cargarIcono("MuerteRojo.png");
        } catch (Exception e) {
        }
    }
    
    private ImageIcon cargarIcono(String nombre) {
        try {
            java.net.URL imgURL = getClass().getResource("/vampirewargame/Imagenes/" + nombre);
            if (imgURL != null) {
                ImageIcon icon = new ImageIcon(imgURL);
                Image img = icon.getImage().getScaledInstance(46, 46, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception e) {
        }
        return null;
    }
    
    public void setAngulo(double angulo) {
        this.anguloRotacion = angulo;
        repaint();
    }
    
    public double getAngulo() {
        return anguloRotacion;
    }
    
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int radio = 85;
        
        g2d.setColor(COLOR_ROJO);
        g2d.fillOval(centerX - radio, centerY - radio, radio * 2, radio * 2);
        
        g2d.setColor(COLOR_ROJO_BORDE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawOval(centerX - radio, centerY - radio, radio * 2, radio * 2);
        
        double[] angulos = {0, 120, 240};
        ImageIcon[] iconos = {iconoLobo, iconoVampiro, iconoMuerte};
        
        for (int i = 0; i < 3; i++) {
            double anguloSegmento = Math.toRadians(angulos[i] + anguloRotacion);
            int distancia = 50;
            int x = (int) (centerX + distancia * Math.cos(anguloSegmento));
            int y = (int) (centerY + distancia * Math.sin(anguloSegmento));
            
            if (iconos[i] != null) {
                int imgX = x - 23;
                int imgY = y - 23;
                g2d.drawImage(iconos[i].getImage(), imgX, imgY, this);
            }
        }
        
        for (int i = 0; i < 3; i++) {
            double angulo1 = Math.toRadians(angulos[i] + 60 + anguloRotacion);
            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(2));
            int x1 = (int) (centerX + radio * Math.cos(angulo1));
            int y1 = (int) (centerY + radio * Math.sin(angulo1));
            g2d.drawLine(centerX, centerY, x1, y1);
        }
        
        g2d.setColor(Color.WHITE);
        g2d.fillOval(centerX - 10, centerY - 10, 20, 20);
        
        int[] xFlecha = {centerX, centerX - 15, centerX + 15};
        int[] yFlecha = {centerY - radio - 20, centerY - radio, centerY - radio};
        g2d.setColor(COLOR_ROJO_BORDE);
        g2d.fillPolygon(xFlecha, yFlecha, 3);
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawPolygon(xFlecha, yFlecha, 3);
    }
}

