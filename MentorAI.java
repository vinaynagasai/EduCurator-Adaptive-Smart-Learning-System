import javax.swing.*;
import java.awt.*;

public class MentorAI extends JPanel {
    private JTextArea chat;
    private JTextField input;

    public MentorAI(){
        setLayout(new BorderLayout());
        chat = new JTextArea(); chat.setEditable(false); chat.setFont(Theme.BODY);
        input = new JTextField(); input.setFont(Theme.BODY);
        JButton send = new JButton("Send"); send.setFont(Theme.BUTTON);
        send.addActionListener(e-> sendMessage());
        JPanel bottom = new JPanel(new BorderLayout()); bottom.add(input, BorderLayout.CENTER); bottom.add(send, BorderLayout.EAST);
        add(new JScrollPane(chat), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void sendMessage(){
        String msg = input.getText().trim(); if(msg.isEmpty()) return;
        chat.append("You: "+msg+"\n");
        chat.append("Mentor: Here are a few pointers — try revising the related module and attempt practice problems.\n\n");
        input.setText("");
    }
}
