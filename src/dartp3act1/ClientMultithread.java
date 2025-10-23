package dartp3act1;

import java.io.*;
import java.net.*;

public class ClientMultithread {
    public static void main(String[] args) {
        try (
            Socket socket = new Socket("localhost", 1234);
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in))
        ) {
            System.out.println("Connecté au serveur !");
            System.out.println("Tapez '0' pour quitter.\n");

            String response;
            while ((response = input.readLine()) != null) {
                System.out.println("Serveur : " + response);
                if (response.contains("0")) break;

                System.out.print("Vous : ");
                String msg = console.readLine();
                output.println(msg);

                if (msg.equalsIgnoreCase("0")) break;
            }

        } catch (IOException e) {
            System.err.println("❌ Erreur Client : " + e.getMessage());
        }
    }
}
