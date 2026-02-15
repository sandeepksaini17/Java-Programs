import java.util.Scanner;

 class SimpleInterest {
     public static void main(String[] args){
         Scanner input = new Scanner(System.in);
         System.out.println("Welcome to simple interest Calculator\n");
         System.out.println("Please enter your principle amount Rs:");
         int principle = input.nextInt();
         System.out.println("Now, tell me your rate of interest:");
         float rate = input.nextFloat();
         System.out.println("Now,tell me for how many years are you borrowing this money:");
         float years = input.nextFloat();
         System.out.println("your interest is: " + ((principle * rate * years) / 100));
     }
}
