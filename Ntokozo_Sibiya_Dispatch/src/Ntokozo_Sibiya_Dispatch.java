import javax.swing.*;
import java.awt.*;

public class Ntokozo_Sibiya_Dispatch extends JFrame {
    private JButton[] buttons = new JButton[4];
    private JLabel[] labels = new JLabel[4];
    private String[] names = {"Cough Syrup", "Headache Pills", "Pain Syrup", "Vitamins"};

    public Ntokozo_Sibiya_Dispatch () {
        setLayout(new GridLayout(4, 2));
        for (int i = 0; i < 4; i++) {
            int index = i;
            buttons[i] = new JButton(names[i]);
            labels[i] = new JLabel("0");
            buttons[i].addActionListener(e -> {
                this.setVisible(false);
                new AmountFrame(this, index);
            });
            add(buttons[i]);
            add(labels[i]);
        }
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void refresh(int[] vals) {
        for (int i = 0; i < 4; i++) labels[i].setText(String.valueOf(vals[i]));
        this.setVisible(true);
    }

    public static void main(String[] args) { new Ntokozo_Sibiya_Dispatch (); }
}

class AmountFrame extends JFrame {
    private JTextField textField = new JTextField();
    private int product_ID;

    public AmountFrame(Ntokozo_Sibiya_Dispatch parent, int id) {
        this.product_ID = id;
        setLayout(new BorderLayout());
        add(textField, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(4, 3));
        
        for (int i = 1; i <= 9; i++) {
            JButton b = new JButton(String.valueOf(i));
            b.addActionListener(e -> textField.setText(textField.getText() + b.getText()));
            panel.add(b);
        }
        
        JButton b0 = new JButton("0");
        b0.addActionListener(e -> textField.setText(textField.getText() + "0"));
        panel.add(b0);

        JButton enter = new JButton("Enter");
        enter.addActionListener(e -> {
            int numBottles = Integer.parseInt(textField.getText());
            int[] vals = Connector.connectToServer(product_ID, -numBottles);
            this.dispose();
            parent.refresh(vals);
        });
        
        panel.add(enter);
        add(panel, BorderLayout.CENTER);
        setSize(250, 300);
        setVisible(true);
    }
    
}

