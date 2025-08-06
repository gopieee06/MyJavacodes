import java.lang.*;
import java.util.Scanner;

class factorial{
    public static void main(String[] args){
	int n,fact = 1;
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter any number: ");
	n = sc.nextInt();

	for (int i = 1 ; i <= n ; i++){
	    fact = fact * i;
	}
		System.out.println("\nFactrial of " + n + "  is " + fact);	
}
}