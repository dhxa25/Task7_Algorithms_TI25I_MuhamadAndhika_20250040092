import java.util.Scanner;

public class persiapanuts7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

       
        System.out.print("Input : ");
        String name = input.nextLine();

        name = name.toUpperCase();

        System.out.println("Output:");
        
        for (int i = 1; i <= name.length(); i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(name.charAt(j));
                if (j < i - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println(); 
        }

        input.close();
    }
}
