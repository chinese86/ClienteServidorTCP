package cliente;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try (Socket socket = new Socket(HOST, PUERTO)) {
            System.out.println("✓ Conectado al servidor " + HOST + ":" + PUERTO + "\n");

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true
            );

            String mensaje;
            String respuesta;

            while (true) {
                System.out.print("Escribe mensaje (o 'salir' para terminar): ");
                mensaje = teclado.nextLine();

                // Mensaje al servidor
                salida.println(mensaje);

                // Esperar respuesta del servidor
                respuesta = entrada.readLine();

                if (respuesta == null) {
                    System.out.println("Servidor cerró la conexión");
                    break;
                }

                System.out.println("Respuesta del servidor: " + respuesta + "\n");

                if (mensaje.equalsIgnoreCase("salir")) {
                    break;
                }
            }

            System.out.println("Conexión finalizada");

        } catch (UnknownHostException e) {
            System.err.println("Error: No se encuentra el servidor " + HOST);
        } catch (IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
            System.err.println("Asegúrate de que el servidor esté ejecutándose");
        } finally {
            teclado.close();
        }
    }
}