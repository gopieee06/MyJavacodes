import java.util.Scanner;

class sum_of_num{
    public static void main(String[] args){
	int n,sum = 0;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter sum of numbers: ");
	n = sc.nextInt();

	for (int i = 0 ; i <= n ; i++){
	    sum += i;
	}
		System.out.println("The sum of " + n + " numebers is " + sum);	
}
}