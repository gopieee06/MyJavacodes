import java.lang.*;
import java.util.*;
class practice{
	public static void main(String[] args){
	int[] arr;
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the size of array : ");
	int num = sc.nextInt();
	for(int i=0;i<num;i++){
		System.out.print("Enter value to be inserted : ");
		arr[i] = sc.nextInt();
		System.out.println(arr[i]);

	}
	}
}