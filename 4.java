import java.util.Scanner;

class CRC {
    static String remainder(String s) {
        String g = "10001000000100001";      // x^16+x^12+x^5+1
        char[] d = s.toCharArray();
        for (int i = 0; i <= d.length - 17; i++)
            if (d[i] == '1')
                for (int j = 0; j < 17; j++)  // XOR with g
                    d[i+j] = (d[i+j] == g.charAt(j)) ? '0' : '1';
        return String.valueOf(d).substring(d.length - 16);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter data bits:");
        String data = in.next();
        String code = data + remainder(data + "0000000000000000");
        System.out.println("CRC code: " + code);

        System.out.println("Enter received code:");
        String recv = in.next();
        if (remainder(recv).contains("1"))
            System.out.println("Error");
        else
            System.out.println("No Error");
    }
}
