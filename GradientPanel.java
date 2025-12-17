import javax.swing.*;
import java.awt.*;

public class GradientPanel extends JPanel {
    private Color top = new Color(0x6A0DAD);
    private Color bottom = new Color(0x1A73E8);
    public GradientPanel(){ setOpaque(true); }
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        int w = getWidth(), h = getHeight();
        GradientPaint gp = new GradientPaint(0,0, top, 0, h, bottom);
        g2.setPaint(gp);
        g2.fillRect(0,0,w,h);
        g2.dispose();
    }
}
