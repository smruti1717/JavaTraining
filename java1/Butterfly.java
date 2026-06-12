package java1;

public class Butterfly {
	public static void main(String[] args) {
		int row,col,space;
		for(row=1;row<=4;row++) {
			for(col=1;col<=row;col++) {
				System.out.print("*");
			}
			for(space=1;space<=2*(4-row);space++) {
				System.out.print(" ");
			}
			for(col=1;col<=row;col++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(row=4;row>=1;row--) {
			for(col=1;col<=row;col++) {
				System.out.print("*");
			}
			for(space=1;space<=2*(4-row);space++) {
				System.out.print(" ");
			}
			for(col=1;col<=row;col++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
	}
}	
