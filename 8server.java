import java.net.*;
import java.util.Scanner;

class UDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket(9876);
        DatagramPacket p = new DatagramPacket(new byte[1024], 1024);
        System.out.println("Server ready");
        s.receive(p);                            // learn client's address

        System.out.println("Enter the message:");
        byte[] msg = new Scanner(System.in).nextLine().getBytes();
        s.send(new DatagramPacket(msg, msg.length, p.getAddress(), p.getPort()));
        s.close();
    }
}
