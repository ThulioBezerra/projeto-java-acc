package classes;
import java.util.Scanner;

public class Scan {
    private Scanner scanner;

    public Scan() {
        scanner = new Scanner(System.in);
    }

    public int nextInt() {
        return Integer.parseInt(scanner.next());
    }
    public double nextDouble() {
        return Double.parseDouble(scanner.next());
    }
    public float nextFloat() {
        return Float.parseFloat(scanner.next());
    }
    public String nextLine() {
        return scanner.next();
    }

    public void close() {
        scanner.close();
    }
}
