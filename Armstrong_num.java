import java.lang.*;
import java.util.*;

class Armstrong_num {
    public static void main(String[] args){
	int n , sum = 0 , r ;
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the value of n : ");
	n = sc.nextInt();
	int m = n ;	

	while ( n > 0){
	    r = n % 10 ;
	    n = n / 10 ;
	    sum = sum + (r*r*r) ;
	}
		if (sum == m){
			System.out.println("It is an Armstrong number.");
		}
		else{
			System.out.println("It not is an Armstrong number.");
		}
			
}
}