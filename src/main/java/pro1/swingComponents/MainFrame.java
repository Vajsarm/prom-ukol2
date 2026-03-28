package pro1.swingComponents;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {
    private DisplayPanel displayPanel;
    private String color = "#000000";

    public void setColor(String color) {
        this.color = color;
    }

    public void clearCanvas() {
        this.displayPanel.clearAll();
    }

    public void setCrossesLarge(boolean isLarge) {
        this.displayPanel.setLarge(isLarge);
    }

    public MainFrame() {
        this.setTitle("PRO1 Drawing - Křížky");
        this.setVisible(true);
        this.setSize(800, 800);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximalizace okna po spusteni

        this.displayPanel = new DisplayPanel();
        this.add(this.displayPanel, BorderLayout.CENTER);

        OptionsPanel leftPanel = new OptionsPanel(this);
        this.add(leftPanel, BorderLayout.WEST);

        // Pridavani krizku po kliknuti mysi do hlavniho panelu
        this.displayPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                MainFrame.this.displayPanel.addCross(e.getX(), e.getY(), MainFrame.this.color);
            }
        });
    }
}