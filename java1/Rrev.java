package java1;
import java.util.Scanner;
public class Rrev {
	
    static int digit=0;
      
    static int biggestdigit(int num) {
    	int digit=num%10;
    	if(num==0) {
			return 0;
		}
		else {
			if(digit>biggestdigit(num/10)) {
				return digit;
			}
			else {
				return biggestdigit(num/10);
			}
		}
    }
    	public static void main(String [] args) {
    		Scanner sc=new Scanner(System.in);
    		System.out.println("enter no:");
    		int num=sc.nextInt();
    		int result=biggestdigit(num);
    		System.out.println("biggest digit is "+result);
    		
    	}
    }
     
   


  
