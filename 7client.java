import java.io.*;
import java.net.*;
import java.util.Scanner;

class TCPClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 4000);
        Scanner key = new Scanner(System.in);
        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        System.out.println("Enter file name:");
        out.println(key.nextLine());

        while (in.hasNextLine())
            System.out.println(in.nextLine());
        s.close();
    }
}
