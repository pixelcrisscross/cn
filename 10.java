import java.util.Scanner;

class LeakyBucket {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter bucket size, output rate, seconds:");
        int size = in.nextInt(), rate = in.nextInt(), n = in.nextInt();
        int left = 0;

        System.out.println("Sec\tIn\tSent\tLeft\tDropped");
        for (int t = 1; t <= n || left > 0; t++) {
            int pkt = 0;
            if (t <= n) pkt = (int) (Math.random() * 9 + 1) * 10;
            int total = left + pkt;
            int drop = Math.max(0, total - size);     // overflow
            total = total - drop;
            int sent = Math.min(total, rate);         // leak
            left = total - sent;
            System.out.println(t + "\t" + pkt + "\t" + sent + "\t" + left + "\t" + drop);
        }
    }
}
