import java.io.*;
import java.net.*;
import java.util.Scanner;

class TCPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(4000);
        System.out.println("Server ready");
        Socket s = ss.accept();

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        File f = new File(in.nextLine());        // file name from client

        if (f.exists()) {
            Scanner file = new Scanner(f);
            while (file.hasNextLine())
                out.println(file.nextLine());
        } else
            out.println("File not found");

        s.close();
        ss.close();
    }
}
