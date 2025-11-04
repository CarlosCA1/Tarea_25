import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Tarea_25 {
    public static void main (String[] args){
        String ip;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Introduce una dirección ip: ");
            ip = scanner.nextLine();
            if (ip.equals("salir")){
                break;
            }
            conexion(ip);
        } while (true);
        scanner.close();
        System.out.println("Programa finalizado");
    }

    public static void conexion (String ip){
        int[] puertos = {21, 22, 80, 443};
        for (int puerto : puertos) {
            try {
                Socket socket = new Socket(ip, puerto);
                System.out.println("Puerto " + puerto + " abierto en " + ip);
                socket.close();
            } catch (IOException e) {
                System.out.println("Puerto " + puerto + " cerrado en " + ip);
            }
        }
    }
}

