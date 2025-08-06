import java.lang.*;
import java.util.Scanner;

class reverse{
    public static void main(String[] args){
	int r,n,rev=0;
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number : ");
	n = sc.nextInt();
int m = n;


	while ( n > 0){
	r = n % 10 ;
rev = rev * 10 + r;
	    n = n / 10 ;
	    }
	    System.out.println("Revese of given number " + m + " is " + rev);

			
}
}