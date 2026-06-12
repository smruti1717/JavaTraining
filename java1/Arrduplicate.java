package java1;

public class Arrduplicate {
	public static void main(String [] args) {
		int arr[]= {10,10,20,30,40};
		
		int i=0;
		int j=1;
		
		while(j<arr.length) {
			if (arr[i] !=arr[j]) {
	              i++;
	                arr[i] = arr[j];
	            }
	            j++;
	        }

	        for (int k = 0; k <= i; k++) {
	            System.out.print(arr[k] + " ");
	        }
	    }
	}