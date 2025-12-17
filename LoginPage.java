import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {
    public LoginPage(){
        setTitle("EduCurator");
        setSize(480,360);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
        setVisible(true);
    }

    private void initUI(){
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Theme.BG);

        JPanel center = new JPanel(new GridLayout(6,1,8,8));
        center.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));
        center.setBackground(Theme.BG);

        JLabel lbl = new JLabel("EduCurator", SwingConstants.CENTER);
        lbl.setFont(Theme.TITLE);
        lbl.setForeground(Theme.PRIMARY);
        center.add(lbl);

        JLabel sub = new JLabel("Smart OOP learning in Java", SwingConstants.CENTER);
        sub.setFont(Theme.BODY);
        sub.setForeground(Theme.SECONDARY);
        center.add(sub);

        JTextField user = new JTextField();
        user.setFont(Theme.BODY);
        user.setBorder(BorderFactory.createTitledBorder("Username"));
        center.add(user);

        JPasswordField pass = new JPasswordField();
        pass.setFont(Theme.BODY);
        pass.setBorder(BorderFactory.createTitledBorder("Password"));
        center.add(pass);

        JButton login = new JButton("Login");
        login.setFont(Theme.BUTTON);
        login.setBackground(Theme.PRIMARY); login.setForeground(Color.WHITE);
        center.add(login);

        JButton guest = new JButton("Continue as Guest");
        guest.setFont(Theme.BODY);
        guest.setBackground(Theme.ACCENT); guest.setForeground(Color.WHITE);
        center.add(guest);

        main.add(center, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);

        login.addActionListener(e -> {
            dispose();
            new HomeFrame();
        });

        guest.addActionListener(e -> {
            dispose();
            new HomeFrame();
        });
    }
}
