import java.io.*;
import java.net.*;

public class FTPServer {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java FTPServer <file-to-send>");
            return;
        }

        final int PORT = 8000;
        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        FileInputStream fis = null;
        OutputStream os = null;

        try {
            // Create server socket
            serverSocket = new ServerSocket(PORT);
            System.out.println("Server is listening on port " + PORT + "...");

            // Accept client connection
            clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress());

            // Read the file to be sent
            File file = new File(args[0]);
            fis = new FileInputStream(file);
            os = clientSocket.getOutputStream();

            byte[] buffer = new byte[4096];
            int bytesRead;

            // Send file data to client
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }

            System.out.println("File sent successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Close all connections
            try {
                if (fis != null) fis.close();
                if (os != null) os.close();
                if (clientSocket != null) clientSocket.close();
                if (serverSocket != null) serverSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
