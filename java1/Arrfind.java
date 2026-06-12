package java1;
import java.util.Scanner;

public class Arrfind {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find:");
        int num = sc.nextInt();

        boolean found = false;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == num) {
                found = true;
                break;
            }
        }

        if(found) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }
    }
}