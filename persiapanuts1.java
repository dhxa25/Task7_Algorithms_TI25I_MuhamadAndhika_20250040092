import java.util.Scanner;

public class persiapanuts1 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();
        System.out.print("Enter c: ");
        int c = sc.nextInt();
        System.out.print("Enter d: ");
        int d = sc.nextInt();

        int largest = a;
        String name = "a";

        if (b > largest ) {
            largest = b;
            name = "b";
        }
        if (c > largest) {
                largest = c;
                name = "c";
            }
             if (d > largest) {
                largest = d;
                name = "d";
            }    
             System.out.println("largest number is " + name + " " + largest);
                sc.close();
    }
    
}
