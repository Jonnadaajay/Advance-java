
import java.util.*;

class Minimumofthreenum
{

    public static void main(String args[]) {
        int x, y, z;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();
        if (x < y && x < z) {
            System.out.println("Minimum number is: " + x);
        } else if (y < x && y < z) {
            System.out.println("Minimum number is: " + y);
        } else {
            System.out.println("Minimum number is: " + z);
        }
    }
}
