import javax.swing.*;
import java.awt.*;

public class InternalFrameFactory {
    public static JInternalFrame create(String title, int w, int h) {
        JInternalFrame f = new JInternalFrame(title, true, true, true, true);
        f.setSize(w,h);
        f.setVisible(true);
        f.setLayout(new BorderLayout());
        return f;
    }
}
