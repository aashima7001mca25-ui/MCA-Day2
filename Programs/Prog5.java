
import java.util.Scanner;

public class Prog5 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
 System.out.print("Enter a number: ");
 double num = sc.nextDouble();
double square = num * num;
double cube = num * num * num;
System.out.println("Square of " + num + " is: " + square);
System.out.println("Cube of " + num + " is: " + cube);

        sc.close();
    }
}