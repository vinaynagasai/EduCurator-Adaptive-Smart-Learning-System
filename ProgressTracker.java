import javax.swing.*;
import java.awt.*;

public class ProgressTracker extends JPanel {
    public ProgressTracker() {
        setLayout(new BorderLayout());
        JLabel header = new JLabel("Progress Tracker", SwingConstants.LEFT);
        header.setFont(Theme.HEADER);
        add(header, BorderLayout.NORTH);

        String[] cols = {"Attempt","Score","Total","Percent"};
        Object[][] data = Database.getAttemptsTable();
        JTable table = new JTable(data, cols);
        table.setFont(Theme.BODY);
        table.setRowHeight(30);
        add(new JScrollPane(table), BorderLayout.CENTER);

        int percent = Database.getOverallPercent();
        JProgressBar bar = new JProgressBar(0,100);
        bar.setValue(percent);
        bar.setStringPainted(true);
        bar.setFont(Theme.BODY);
        add(bar, BorderLayout.SOUTH);
    }
}
