import java.lang.*;
import java.util.Scanner;

class fibonancii{

   public static void main(String[] args){
	int a = 0, b = 1, c;

	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number of terms : ");
	int num = sc.nextInt();

	for (int i = 0 ; i <= num ; i++){
		System.out.println(a);
		c = a + b;
		a = b;
		b = c;
	}
   }
}