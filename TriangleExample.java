
import java.lang.*;
import java.util.Scanner;

public class TriangleExample {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter any number : ");
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(rows-i);
            }
            System.out.println();
        }
    }
}
