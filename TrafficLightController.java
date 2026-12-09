import javax.swing.*;
import java.awt.*;

public class TrafficLightController extends JFrame {

    private final TrafficLightPanel lightPanel;

    public TrafficLightController() {
        setTitle("Traffic Light Controller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        
        lightPanel = new TrafficLightPanel();
        add(lightPanel, BorderLayout.CENTER);

       
        JButton restartButton = new JButton("Restart");
        restartButton.setFont(new Font("Arial", Font.BOLD, 14));
        restartButton.setFocusPainted(false);
        restartButton.addActionListener(e -> lightPanel.restartCycle());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        buttonPanel.add(restartButton);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TrafficLightController frame = new TrafficLightController();
            frame.setVisible(true);
        });
    }
}

class TrafficLightPanel extends JPanel {

    private enum Light {
        RED(10),
        YELLOW(3),
        GREEN(7);

        final int duration;

        Light(int duration) {
            this.duration = duration;
        }
    }

    private Light activeLight = Light.RED;
    private int secondsInPhase = 0;
    private final Timer timer;

    
    private static final Color RED_ON = new Color(235, 30, 30);
    private static final Color RED_OFF = new Color(75, 20, 20);

    private static final Color YELLOW_ON = new Color(245, 210, 20);
    private static final Color YELLOW_OFF = new Color(80, 70, 20);

    private static final Color GREEN_ON = new Color(30, 200, 60);
    private static final Color GREEN_OFF = new Color(20, 70, 30);

    public TrafficLightPanel() {
        setPreferredSize(new Dimension(220, 380));
        setBackground(new Color(240, 240, 240));

        
        timer = new Timer(1000, e -> tick());
        timer.start();
    }

    private void tick() {
        secondsInPhase++;

        if (secondsInPhase >= activeLight.duration) {
            switch (activeLight) {
                case RED -> activeLight = Light.YELLOW;
                case YELLOW -> activeLight = Light.GREEN;
                case GREEN -> activeLight = Light.RED;
            }
            secondsInPhase = 0;
            repaint();
        }
    }

    public void restartCycle() {
        activeLight = Light.RED;
        secondsInPhase = 0;
        timer.restart(); 
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        
        int housingWidth = 120;
        int housingHeight = 320;
        int housingX = (getWidth() - housingWidth) / 2;
        int housingY = (getHeight() - housingHeight) / 2;

        g2d.setColor(new Color(45, 45, 45));
        g2d.fillRoundRect(housingX, housingY, housingWidth, housingHeight, 30, 30);

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRoundRect(housingX, housingY, housingWidth, housingHeight, 30, 30);

        
        int diameter = 76;
        int lampX = housingX + (housingWidth - diameter) / 2;
        int topY = housingY + 24;
        int gap = 22;

       
        g2d.setColor(activeLight == Light.RED ? RED_ON : RED_OFF);
        g2d.fillOval(lampX, topY, diameter, diameter);

        
        g2d.setColor(activeLight == Light.YELLOW ? YELLOW_ON : YELLOW_OFF);
        g2d.fillOval(lampX, topY + diameter + gap, diameter, diameter);

        
        g2d.setColor(activeLight == Light.GREEN ? GREEN_ON : GREEN_OFF);
        g2d.fillOval(lampX, topY + 2 * (diameter + gap), diameter, diameter);
    }
}
