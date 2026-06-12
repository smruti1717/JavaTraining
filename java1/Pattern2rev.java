package java1;

public class Pattern2rev {
	public static void main(String [] args) {
		int row,col,space;
		for(row=4;row>=1;row--) {
			for(space=1;space<=4-row;space++) {
				System.out.print("");
			}
			for(col=1;col<=row;col++) {
				System.out.print("*");
			}
		     			System.out.println();
			}
	    }
}
