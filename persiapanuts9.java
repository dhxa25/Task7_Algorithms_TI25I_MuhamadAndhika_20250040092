import java.util.Scanner;

public class persiapanuts9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kata atau kalimat: ");
        String text = input.nextLine();

        
        String cleaned = text.toLowerCase().replaceAll("[^a-z0-9]", "");

        String reversed = new StringBuilder(cleaned).reverse().toString();

       
        if (cleaned.equals(reversed)) {
            System.out.println(text + " adalah palindrome.");
        } else {
            System.out.println(text + " bukan palindrome.");
        }

        input.close();
    }
}
