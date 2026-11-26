import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClienteAdivina {

    private static final String HOST = "localhost";
    private static final int PUERTO = 6456;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             Scanner teclado = new Scanner(System.in)) {

            System.out.println("Conectado al servidor. Escribe un número del 1 al 100 (o ADIOS para salir):");

            while (true) {
                System.out.print("> ");
                String orden = teclado.nextLine();

                // Enviamos la línea al servidor
                out.println(orden);

                // Esperamos su única respuesta
                String respuesta = in.readLine();
                if (respuesta == null) {
                    System.out.println("Servidor desconectado");
                    break;
                }

                System.out.println(respuesta);

                // Si escribimos ADIOS, cerramos
                if (orden.trim().equalsIgnoreCase("ADIOS")) {
                    break;
                }
            }

        } catch (ConnectException e) {
            System.out.println("No hay nadie escuchando en el puerto " + PUERTO);
        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}
