import javax.swing.*;
import java.awt.*;

public class Ntokozo_Sibiya_Receiving extends JFrame {
    private JButton[] buttons = new JButton[4];
    private JLabel[] labels = new JLabel[4];
    private String[] names = {"Cough Syrup", "Headache Pills", "Pain Syrup", "Vitamins"};

    public Ntokozo_Sibiya_Receiving() {
        setLayout(new GridLayout(4, 2));
        for (int i = 0; i < 4; i++) {
            int index = i;
            buttons[i] = new JButton(names[i]);
            labels[i] = new JLabel("0");
            buttons[i].addActionListener(e -> {
                int[] vals = Connector.connectToServer(index, 48);
                updateLabels(vals);
            });
            add(buttons[i]);
            add(labels[i]);
        }
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void updateLabels(int[] vals) {
        for (int i = 0; i < 4; i++) labels[i].setText(String.valueOf(vals[i]));
    }

    public static void main(String[] args) { new Ntokozo_Sibiya_Receiving (); }
}