package java1;

public class Pattern1 {
	public static void main (String [] args) {
		int row,col;
		for(row=4;row>=1;row--) {
			for (col=1;col<=row;col++) {
				System.out.print("*");
			}
			System.out.println();
			}
	}

}
