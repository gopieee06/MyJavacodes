import java.lang.*;
import java.util.Scanner;

class palindrome{
    public static void main(String[] args){
	int r,n,rev=0;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number : ");
	n = sc.nextInt();
int m = n;

	while ( n > 0){
	r = n % 10 ;
rev = rev * 10 + r ;
	    n = n / 10 ;
	    }
	 if ( rev == m){
   System.out.print("Given number " + m + " is a palindrome." );}

else{
System.out.println("Given number " + m + " is a palindrome." );}

			
}
}
