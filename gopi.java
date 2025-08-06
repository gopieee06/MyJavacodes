import java.util.Scanner;
class gopi
{
public static void main(String[]args)
{
int age,phno;
System.out.println("Enter you age: ");
System.out.println("Enter you phone no. : ");
Scanner sc = new Scanner(System.in);
age = sc.nextInt();
phno = sc.nextInt();
System.out.println(".\nMy age is " + age + ".\nMy phone number is " + phno);
}
}