import java.lang.*;
import java.util.Scanner;

class Prime{

    public static void main(String[] args){
	int i = 1 , count = 0;
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a number : ");
	int num = sc.nextInt();
	
	while( i <= num )
		{
	if (num % i == 0)
		count++ ;
		i++ ;
	}

        if(count == 2){
		System.out.println("Given number " + num +" is a prime number.");
	}
	else{
		System.out.println("Given number " + num + " is not a prime number.");
	}
    }
}
