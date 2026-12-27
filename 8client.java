import java.net.*;

class UDPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket();
        byte[] hi = "Hello Server".getBytes();
        InetAddress ip = InetAddress.getByName("localhost");
        s.send(new DatagramPacket(hi, hi.length, ip, 9876));

        DatagramPacket p = new DatagramPacket(new byte[1024], 1024);
        s.receive(p);
        System.out.println("FROM SERVER: " + new String(p.getData(), 0, p.getLength()));
        s.close();
    }
}
