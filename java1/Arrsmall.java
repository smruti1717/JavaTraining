package java1;
import java.util.Scanner;
public class Arrsmall {
	
       public static void main(String[] args) {
	
	int arr[]=new int[8];
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter numbers:");
	
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();
	}
	int smallest= arr[0];
	for(int i=0;i<arr.length;i++) {
		if(arr[i]<smallest) {
			smallest=arr[i];
		}
	}
	System.out.println("Smallest num is: " + smallest);
	
	
	}
}
