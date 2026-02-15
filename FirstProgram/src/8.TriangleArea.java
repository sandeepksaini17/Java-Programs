import java.util.Scanner;

 class TriangleArea {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to area\n");
        System.out.println("Please enter your base in cms: ");
        double base = input.nextDouble();
        System.out.println("Now, enter your perpendicular in cms:");
        double height = input.nextDouble();

        double area = 0.5 * base * height;
        System.out.println("the area of your triangle is: " + area +"cms2");
    }
}
