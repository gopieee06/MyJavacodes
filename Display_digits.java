import java.lang.*;
import java.util.Scanner;

class Display_digits{
    public static void main(String[] args){
	int n,r;
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number : ");
	n = sc.nextInt();


	while ( n > 0){
	r = n % 10 ;
	    n = n / 10 ;
	    
	    System.out.println(r);
	}
			
}
}