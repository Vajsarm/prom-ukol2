package pro1.swingComponents;

import pro1.utils.ColorUtils;

import javax.swing.*;
import java.awt.*;

public class OptionsPanel extends JPanel {
    private final MainFrame parent;
    private JSlider rSlider;
    private JSlider gSlider;
    private JSlider bSlider;

    public OptionsPanel(MainFrame parent) {
        this.parent = parent;

        // Levy panel sirkou odpovida zadani (mezi 150 a 450 px)
        this.setPreferredSize(new Dimension(200, 0));

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JButton newColorBtn = new JButton("Náhodná barva");
        this.add(newColorBtn);
        newColorBtn.addActionListener(
                (e)-> {
                    this.parent.setColor(ColorUtils.randomColor());
                }
        );

        this.add(Box.createVerticalStrut(20));

        // Slidery pro vyber barvy
        this.add(new JLabel("Červená:"));
        this.rSlider = new JSlider(0,255,0);
        this.add(this.rSlider);

        this.add(new JLabel("Zelená:"));
        this.gSlider = new JSlider(0,255,0);
        this.add(this.gSlider);

        this.add(new JLabel("Modrá:"));
        this.bSlider = new JSlider(0,255,0);
        this.add(this.bSlider);

        this.rSlider.addChangeListener((e)->this.sliderChanged());
        this.gSlider.addChangeListener((e)->this.sliderChanged());
        this.bSlider.addChangeListener((e)->this.sliderChanged());

        this.add(Box.createVerticalStrut(40));

        JButton resetBtn = new JButton("Reset plátna");
        resetBtn.addActionListener(e -> this.parent.clearCanvas());
        this.add(resetBtn);

        this.add(Box.createVerticalStrut(15));

        JCheckBox sizeCheck = new JCheckBox("Větší křížky");
        sizeCheck.addActionListener(e -> this.parent.setCrossesLarge(sizeCheck.isSelected()));
        this.add(sizeCheck);
    }

    private void sliderChanged(){
        this.parent.setColor(ColorUtils.color(
                this.rSlider.getValue(),
                this.gSlider.getValue(),
                this.bSlider.getValue()
        ));
    }
}