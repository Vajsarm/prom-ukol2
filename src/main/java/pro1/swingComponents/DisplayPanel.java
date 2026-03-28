package pro1.swingComponents;

import pro1.drawingModel.Cross;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DisplayPanel extends JPanel {

    // Uloziste pro nakreslene krizky, aby nezmizely pri zmene okna
    private ArrayList<Cross> crosses = new ArrayList<>();
    private boolean isLarge = false;

    public DisplayPanel() {
        this.setBackground(Color.WHITE);
    }

    public void addCross(int x, int y, String color) {
        Cross novyKrizek = new Cross(x, y, color);
        crosses.add(novyKrizek);

        // Hlida, aby na platne bylo max 10 krizku
        if (crosses.size() > 10) {
            crosses.remove(0);
        }

        this.repaint();
    }

    public void clearAll() {
        crosses.clear();
        this.repaint();
    }

    public void setLarge(boolean large) {
        this.isLarge = large;
        this.repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setStroke(new BasicStroke(3));

        // Nastaveni velikosti podle zaskrtnuteho checkboxu
        int size;
        if (this.isLarge) {
            size = 40;
        } else {
            size = 15;
        }

        // Vykresleni vsech krizku ulozenych v seznamu
        for (int i = 0; i < crosses.size(); i++) {
            Cross krizek = crosses.get(i);
            g2d.setColor(krizek.getColor());

            int kx = krizek.getX();
            int ky = krizek.getY();

            g2d.drawLine(kx - size, ky - size, kx + size, ky + size);
            g2d.drawLine(kx - size, ky + size, kx + size, ky - size);
        }
    }
}