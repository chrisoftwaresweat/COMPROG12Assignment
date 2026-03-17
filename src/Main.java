import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        //input
        System.out.print("Enter the value of x: ");
        int x= scanner.nextInt();
        System.out.print("Enter the value of y: ");
        int y= scanner.nextInt();
        //output
        MyOwnMethods.sayHello();
        int sum= MyOwnMethods.addTwoNumber(x, y);
        System.out.printf("Sum of %d and %d is: %d", x, y, sum);

        scanner.close();
    }
}
