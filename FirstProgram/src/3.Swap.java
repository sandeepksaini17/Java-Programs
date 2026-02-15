import java.util.*;
import java.util.Scanner;
class Swap {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of A :");
        int a = input.nextInt();
        System.out.print("Enter the value of B :");
        int b = input.nextInt();

        int c = a;
        a = b;
        b = c;
        System.out.println("The Swapped value here...");
        System.out.println("The Swapped value of A : " + a);
        System.out.println("The Swapped value of B : " + b);
    }
}
