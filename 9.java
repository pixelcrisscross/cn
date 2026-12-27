import java.math.BigInteger;
import java.util.Scanner;

class RSA {
    public static void main(String[] args) {
        BigInteger p = BigInteger.valueOf(61), q = BigInteger.valueOf(53);
        BigInteger n = p.multiply(q);                              // 3233
        BigInteger phi = p.subtract(BigInteger.ONE)
                          .multiply(q.subtract(BigInteger.ONE));   // 3120
        BigInteger e = BigInteger.valueOf(17);
        BigInteger d = e.modInverse(phi);                          // 2753

        System.out.println("Enter the plain text:");
        String text = new Scanner(System.in).nextLine();
        String cipher = "", plain = "";

        for (char ch : text.toCharArray()) {
            BigInteger c = BigInteger.valueOf(ch).modPow(e, n);    // encrypt
            BigInteger m = c.modPow(d, n);                         // decrypt
            cipher += c + " ";
            plain += (char) m.intValue();
        }
        System.out.println("Encrypted: " + cipher);
        System.out.println("Decrypted: " + plain);
    }
}
