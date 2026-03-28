package pro1.drawingModel;

import java.awt.Color;

public class Cross {
    private int x;
    private int y;
    private Color color;

    public Cross(int x, int y, String hexColor) {
        this.x = x;
        this.y = y;
        // Prevod hex barvy na objekt Color pro snadnejsi vykreslovani
        this.color = Color.decode(hexColor);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Color getColor() {
        return color;
    }
}