import java.util.Scanner;

public class persiapanuts2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Age Group Program ===");
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if (age < 13) {
            System.out.println("You are a Child.");
        } else if (age >= 13 && age <= 19) {
            System.out.println("You are a Teen.");
        } else if (age >= 20 && age <= 60) {
            System.out.println("You are an Adult.");
        } else {
            System.out.println("You are Old.");
        }

        input.close();
    }
}

