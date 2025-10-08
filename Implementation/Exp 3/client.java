import java.io.*;
import java.net.*;

public class FTPClient {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java FTPClient <destination-file-name>");
            return;
        }

        final String SERVER_ADDRESS = "localhost";
        final int PORT = 8000;
        Socket socket = null;
        FileOutputStream fos = null;
        InputStream is = null;

        try {
            // Create client socket and connect to server
            socket = new Socket(SERVER_ADDRESS, PORT);
            System.out.println("Connected to server.");

            // Prepare to receive the file
            is = socket.getInputStream();
            fos = new FileOutputStream(args[0]);

            byte[] buffer = new byte[4096];
            int bytesRead;

            // Write received file data to the destination file
            while ((bytesRead = is.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            System.out.println("File received successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Close all connections
            try {
                if (fos != null) fos.close();
                if (is != null) is.close();
                if (socket != null) socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
