
import javax.swing.*;
import java.awt.*;

public class DessinVisage extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Activer un rendu plus lisse
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dessiner la tête (grand cercle rempli)
        g2.setColor(Color.YELLOW);
        g2.fillOval(50, 50, 200, 200);

        // Dessiner les yeux (petits cercles remplis)
        g2.setColor(Color.BLACK);
        g2.fillOval(90, 110, 30, 30);   // œil gauche
        g2.fillOval(180, 110, 30, 30);  // œil droit

        // Dessiner la bouche (arc)
        g2.setColor(Color.RED);
        g2.drawArc(100, 150, 100, 50, 0, -180);

        // Afficher un texte en bas de la fenêtre
        g2.setColor(Color.BLUE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Bonjour, voici mon dessin !", 70, 280);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Dessin Visage");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(320, 350);
        frame.add(new DessinVisage());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
