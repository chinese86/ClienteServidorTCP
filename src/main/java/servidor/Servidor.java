package servidor;

import java.io.*;
import java.net.*;

public class Servidor {
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor iniciado en puerto " + PUERTO);
            System.out.println("Esperando conexiones...\n");


            while (true) {
                try {
                    Socket socketCliente = servidor.accept();
                    System.out.println("Cliente conectado desde: " +
                            socketCliente.getInetAddress());

                    gestionarCliente(socketCliente);

                } catch (IOException e) {
                    System.err.println("Error con cliente: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("Error al iniciar servidor: " + e.getMessage());
        }
    }

    private static void gestionarCliente(Socket socketCliente) {
        try (
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socketCliente.getInputStream())
                );
                PrintWriter salida = new PrintWriter(
                        socketCliente.getOutputStream(), true
                )
        ) {
            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {
                System.out.println("Cliente dice: " + mensaje);

                if (mensaje.equalsIgnoreCase("salir")) {
                    salida.println("Cerrando conexión. ¡Hasta pronto!");
                    System.out.println("Cliente desconectado\n");
                    break;
                }

                // IMPORTANTE: Enviar respuesta con println (añade \n)
                salida.println("Servidor recibió: " + mensaje);
            }

        } catch (IOException e) {
            System.err.println("Error en comunicación: " + e.getMessage());
        } finally {
            try {
                socketCliente.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar socket: " + e.getMessage());
            }
        }
    }
}