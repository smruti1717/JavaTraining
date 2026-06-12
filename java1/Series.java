package java1;

public class Series {
	public static void main(String [] args) {
		int a=0,b=1,c;
		int sum=0;
		System.out.print(a+" "+b+" ");
		for(int i=1;i<=8;i++) {
			c=a+b;
			a=b;
			b=c;
			sum=sum+c;
			System.out.print(c+" ");
		}
		System.out.println("\nsum is " +sum);
	}

}
