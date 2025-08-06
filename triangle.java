import java.util.Scanner;

class Triangle {
    public static void main(String[] args) {

        float base, height, area;
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter the base of the triangle: ");
        base = sc.nextFloat();

        System.out.print("\nEnter the height of the triangle: ");
        height = sc.nextFloat();

        area = 0.5f * base * height;
  
        System.out.println("The area of the triangle is: " + area);
    }
}
