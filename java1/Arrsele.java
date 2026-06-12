package java1;

public class Arrsele {
	
	static void selectsort(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			int minimunin=i;
			
			for(int j =i+1;j<arr.length;j++) {
				if(arr[minimunin]>arr[j]) {
					minimunin=j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[minimunin];
					arr[minimunin]=temp;
		}
		
	}
	
	   public static void main(String[] args) {
	        int arr[] = {5, 2, 3, 1, 7};

	        System.out.println("Unsorted Array:");
	        for (int item : arr) {
	            System.out.print(item + " ");
	        }

	        selectsort(arr);

	        System.out.println("\nSorted Array:");
	        for (int item : arr) {
	            System.out.print(item + " ");
	        }
	    }
	}
