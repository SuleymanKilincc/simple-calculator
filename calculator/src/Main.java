import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("enter the first number:");
        double A = input.nextDouble();
        System.out.println("enter the second number");
        double B = input.nextDouble();
        input.nextLine();
        System.out.println("select transactions. example:+,-,/,,*,**,%:");
        String transactions = input.nextLine();

        switch (transactions) {
            case "+":
                System.out.println(A + B);
                break;
            case "-":
                System.out.println(A - B);
                break;
            case "/":
                System.out.println(A / B);
                break;
            case "*":
                System.out.println(A * B);
                break;
            case "%":
                System.out.println(A % B);
                break;

        }
    }
}