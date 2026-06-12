package java1;

public class Diamond {
    public static void main(String[] args) {
        int row, col, space;

  
        for(row = 1; row <= 4; row++) {
            for(space = 1; space <= 4 - row; space++) {
                System.out.print(" ");
            }
            for(col = 1; col <= 2 * row - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for(row = 3; row >= 1; row--) {
            for(space = 1; space <= 4 - row; space++) {
                System.out.print(" ");
            }
            for(col = 1; col <= 2 * row - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}