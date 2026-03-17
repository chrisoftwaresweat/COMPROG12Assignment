import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        //input
        System.out.print("Enter the value of x: ");
        int f= scanner.nextInt();
        System.out.print("Enter the value of y: ");
        int s= scanner.nextInt();
        //output
        MyOwnMethods.sayHello();
        int sum= MyOwnMethods.addTwoNumber(f, s);
        System.out.printf("sum is: %d", sum);

        scanner.close();
    }
}
