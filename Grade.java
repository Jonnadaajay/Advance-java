import java.util.*;
class CalGrade
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks:");
        int marks = sc.nextInt();
        
        if (marks >= 90) {
            System.out.println("Honour");
        } else if (marks >= 80) {
            System.out.println("First Division");
        } else if (marks >= 70) {
            System.out.println("Second Division");
        } else if (marks >= 60) {
            System.out.println("Third Division");
        } else if (marks >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
            System.out.println("Better luck next time!");
        }
    }
}