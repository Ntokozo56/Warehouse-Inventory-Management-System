import java.io.*;
import java.net.*;

public class Connector {
    public static int[] connectToServer(int productType, int change) {
        int[] updatedValues = new int[4];
        try (Socket socket = new Socket("localhost", 9090);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             DataInputStream in = new DataInputStream(socket.getInputStream())) {
            
            out.writeInt(productType);
            out.writeInt(change);
            
            for (int i = 0; i < 4; i++) updatedValues[i] = in.readInt();
        } catch (IOException e) { e.printStackTrace(); }
        return updatedValues;
    }
}