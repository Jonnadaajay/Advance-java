
import java.util.*;

class Minimum {

    public static void main(String args[]) {
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        a = sc.nextInt();
        b = sc.nextInt();
        if (a < b) {
            System.out.println("samll number is:" + a);
        } else {
            System.out.println("Samll number is:" + b);
        }
    }
}
