import javax.swing.*;
import java.awt.*;

public class DessinJoli extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        int centerX = width / 2;
        int centerY = height / 2;

        // Dessiner des lignes du centre vers les bords
        for (int i = 0; i < width; i += 5) {
            g.drawLine(centerX, centerY, i, 0);          // vers le haut
            g.drawLine(centerX, centerY, i, height);     // vers le bas
        }

        for (int i = 0; i < height; i += 10) {
            g.drawLine(centerX, centerY, 0, i);          // vers la gauche
            g.drawLine(centerX, centerY, width, i);      // vers la droite
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Dessin artistique");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        frame.add(new DessinJoli());
        frame.setVisible(true);
    }
}
