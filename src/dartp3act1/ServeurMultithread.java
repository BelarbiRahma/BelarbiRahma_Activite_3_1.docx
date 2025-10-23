package dartp3act1;

import java.io.*;
import java.net.*;

public class ServeurMultithread {
    static int clientCount = 0;

    public static void main(String[] args) throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            System.out.println("Serveur démarré sur le port 1234");
            System.out.println("En attente de connexions clients...\n");
            while (true) {
                Socket socket = serverSocket.accept(); 
                clientCount++;
                System.out.println("Client n°" + clientCount + " connecté depuis : " + socket.getRemoteSocketAddress());
                new Thread(new ClientHandler(socket, clientCount)).start();
            }
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;
    private int clientId;

    public ClientHandler(Socket socket, int clientId) {
        this.socket = socket;
        this.clientId = clientId;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            out.println("Bonjour Client n°" + clientId );
            out.println("Vous êtes connecté au serveur multi-thread !");
            out.println("Tapez '0' pour quitter.\n");

            String message;
            while ((message = in.readLine()) != null) {
                if (message.equalsIgnoreCase("0")) {
                    out.println("Déconnexion du client n°" + clientId + "...");
                    break;
                }

                System.out.println(" [Client " + clientId + "] : " + message);
                out.println("Serveur → Message reçu : " + message);
            }

        } catch (IOException e) {
            System.err.println("Erreur avec le client n°" + clientId + " : " + e.getMessage());
        } finally {
            try {
                socket.close();
                System.out.println("Client n°" + clientId + " déconnecté.\n");
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture de la connexion client.");
            }
        }
        System.out.println("Déconnexion serveur ");
    }
}
