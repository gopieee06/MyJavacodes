import java.util.Scanner;
class TernaryOP{
public static void main(String[] args)
{
int a,b;
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number : ");
a = sc.nextInt();
System.out.println("Enter a number : ");
b = sc.nextInt();
int max = (a>b)?a:b;
System.out.println("Maximum is "+max);
}
}