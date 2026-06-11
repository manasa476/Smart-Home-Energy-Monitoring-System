import javax.swing.*;

public class Dashboard {

    JFrame frame = new JFrame("Smart Home Energy Dashboard");
    JLabel label = new JLabel();

    public Dashboard() {
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(label);
        frame.setVisible(true);
    }

    public void update(String text) {
        label.setText("<html>" + text + "</html>");
    }
}
