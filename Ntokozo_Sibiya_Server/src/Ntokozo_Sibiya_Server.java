import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class Ntokozo_Sibiya_Server extends JFrame {
    private JTextArea textArea;
    private int[] products = new int[4]; // 0: Cough, 1: Headache, 2: Pain, 3: Vitamins
    private String[] names = {"Cough Syrup", "Headache Pills", "Pain Syrup", "Vitamins"};

    public Ntokozo_Sibiya_Server() {
        setTitle("Warehouse Server");
        textArea = new JTextArea(10, 30);
        add(new JScrollPane(textArea));
        updateDisplay();
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        startServer();
    }

    private void updateDisplay() {
        textArea.setText("--- Warehouse Inventory ---\n");
        for (int i = 0; i < 4; i++) {
            textArea.append(names[i] + ": " + products[i] + "\n");
        }
    }

    private void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(9090)) {
            while (true) {
                try (Socket socket = serverSocket.accept();
                     DataInputStream in = new DataInputStream(socket.getInputStream());
                     DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {
                    
                    int productType = in.readInt();
                    int change = in.readInt();
                    
                    if (productType >= 0 && productType < 4) {
                        products[productType] += change;
                    }
                    
                    for (int val : products) out.writeInt(val);
                    updateDisplay();
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void main(String[] args) { new Ntokozo_Sibiya_Server(); }
}