import javax.swing.*;
import java.awt.*;

class CatFrame extends JFrame {

    public CatFrame() {
        setTitle("Swing Cat Drawing");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new CatPanel());
    }
}

class CatPanel extends JPanel {

    public CatPanel() {
        setBackground(new Color(240, 248, 255)); // Soft background
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        int size = Math.min(w, h) / 2;
        int x = (w - size) / 2;
        int y = (h - size) / 2;

        // ===== Face =====
        g2.setColor(new Color(255, 200, 150));
        g2.fillOval(x, y, size, size);

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x, y, size, size);

        // ===== Ears =====
        Polygon leftEar = new Polygon();
        leftEar.addPoint(x + size / 5, y + size / 5);
        leftEar.addPoint(x + size / 2 - size / 10, y - size / 4);
        leftEar.addPoint(x + size / 2 - size / 20, y + size / 3);

        Polygon rightEar = new Polygon();
        rightEar.addPoint(x + size - size / 5, y + size / 5);
        rightEar.addPoint(x + size / 2 + size / 10, y - size / 4);
        rightEar.addPoint(x + size / 2 + size / 20, y + size / 3);

        g2.setColor(new Color(255, 200, 150));
        g2.fill(leftEar);
        g2.fill(rightEar);
        g2.setColor(Color.BLACK);
        g2.draw(leftEar);
        g2.draw(rightEar);

        // ===== Eyes =====
        int eyeSize = size / 8;
        int eyeY = y + size / 3;

        g2.fillOval(x + size / 4 - eyeSize / 2, eyeY, eyeSize, eyeSize);
        g2.fillOval(x + 3 * size / 4 - eyeSize / 2, eyeY, eyeSize, eyeSize);

        // ===== Nose =====
        Polygon nose = new Polygon();
        nose.addPoint(x + size / 2, y + size / 2);
        nose.addPoint(x + size / 2 - 10, y + size / 2 + 15);
        nose.addPoint(x + size / 2 + 10, y + size / 2 + 15);

        g2.setColor(Color.PINK);
        g2.fill(nose);
        g2.setColor(Color.BLACK);
        g2.draw(nose);

        // ===== Mouth =====
        g2.drawArc(x + size / 2 - 20, y + size / 2 + 10, 20, 20, 180, 180);
        g2.drawArc(x + size / 2, y + size / 2 + 10, 20, 20, 180, 180);

        // ===== Whiskers =====
        int whiskerY = y + size / 2 + 10;

        g2.drawLine(x + size / 4, whiskerY, x + size / 10, whiskerY - 10);
        g2.drawLine(x + size / 4, whiskerY + 5, x + size / 10, whiskerY + 5);
        g2.drawLine(x + size / 4, whiskerY + 10, x + size / 10, whiskerY + 20);

        g2.drawLine(x + 3 * size / 4, whiskerY, x + size - size / 10, whiskerY - 10);
        g2.drawLine(x + 3 * size / 4, whiskerY + 5, x + size - size / 10, whiskerY + 5);
        g2.drawLine(x + 3 * size / 4, whiskerY + 10, x + size - size / 10, whiskerY + 20);
    }
}

public class Test {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CatFrame().setVisible(true);
        });
    }
}
