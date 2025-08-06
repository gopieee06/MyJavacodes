import java.lang.*;
import java.util.Scanner;

class Distance{
	public static void main(String[] args){
		int x1,x2,y1,y2;
		double distance;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter x coordinate of 1st point : ");
		x1 = sc.nextInt();
		System.out.println("Enter y coordinate of 1st point : ");
		y1 = sc.nextInt();
		System.out.println("Enter x coordinate of 2st point : ");
		x2 = sc.nextInt();
		System.out.println("Enter y coordinate of 2st point : ");
		y2 = sc.nextInt();

		distance = Math.sqrt(Math.pow(x2-x1,2) + Math.pow(y2-y1,2));
		System.out.println("The distance between two points is "+distance);
	}
}