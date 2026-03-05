import java.util.Scanner;

public class laskin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number");
        double a = sc.nextDouble();
        System.out.println("Please enter a number");
        double b = sc.nextDouble();

        System.out.println("sum: "+addMe(a,b));
        System.out.println("subtract: "+subMe(a,b));
    }

    public static double addMe(double a, double b) {
    return a + b;
    }

    public static double subMe(double a, double b) {
        return a - b;
    }

}
