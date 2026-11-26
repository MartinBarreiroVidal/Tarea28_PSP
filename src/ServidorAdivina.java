import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

public class ServidorAdivina {

    private final static int PUERTO = 6456;

    public static void main(String[] args) {
        System.out.println("Servidor esperando conexiones en el puerto " + PUERTO + "...");

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            while (true) {
                try (Socket cliente = servidor.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));
                     PrintWriter out = new PrintWriter(
                             new OutputStreamWriter(cliente.getOutputStream(), StandardCharsets.UTF_8), true)) {

                    System.out.println("Cliente conectado desde " + cliente.getInetAddress());

                    int aleatorio = (int) (Math.random() * 100) + 1;
                    int intentos = 0;

                    String linea;
                    while ((linea = in.readLine()) != null) {
                        String mensaje = linea.trim();

                        if (mensaje.equalsIgnoreCase("ADIOS")) {
                            out.println("OK Chao pescao");
                            break;
                        }

                        out.println(evaluarIntento(mensaje, aleatorio, ++intentos));
                    }

                    System.out.println("Cliente desconectado.");

                } catch (SocketException e) {

                    System.out.println("El cliente cerró la conexión con Ctrl + C.");
                } catch (IOException e) {
                    System.out.println("Error de comunicación con el cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
        }

    }
    private static String evaluarIntento(String mensaje, int aleatorio, int intentos) {
        try {
            int numero = Integer.parseInt(mensaje);

            if (numero < aleatorio) {
                return "MENOR";
            } else if (numero > aleatorio) {
                return "MAYOR";
            } else {
                return "ACIERTO en " + intentos + " intentos";
            }
        } catch (NumberFormatException e) {
            return "ERROR Comando no válido";

            }
        }
    }
}
