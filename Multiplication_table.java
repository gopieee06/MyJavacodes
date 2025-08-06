import java.util.Scanner;

class Multiplication_table{
    public static void main(String[] args){
	int n;
	Scanner sc = new Scanner(System.in);
	System.out.println("\nEnter the numbers: ");
	n = sc.nextInt();

	for (int i = 1 ; i <= 10 ; i++){
	    System.out.println(n + "x" + i + " = " + n*i);	
	}
}
}