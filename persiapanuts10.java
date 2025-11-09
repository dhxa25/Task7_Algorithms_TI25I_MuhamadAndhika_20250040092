import java.util.ArrayList;
import java.util.Scanner;

public class persiapanuts10 {
    
    static ArrayList<String> usernames = new ArrayList<>();
    static ArrayList<String> passwords = new ArrayList<>();

    public static void main(String[] args) {
       
        passwords.add("12345");

        usernames.add("andi");
        passwords.add("qwerty");

        usernames.add("sari");
        passwords.add("abcde");

        usernames.add("dika");
        passwords.add("pass123");

        usernames.add("nina");
        passwords.add("login123");

      
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan username: ");
        String user = input.nextLine();

        System.out.print("Masukkan password: ");
        String pass = input.nextLine();

        
        boolean valid = false;

        for (int i = 0; i < usernames.size(); i++) {
            if (user.equals(usernames.get(i)) && pass.equals(passwords.get(i))) {
                valid = true;
                break;
            }
        }

        
        if (valid) {
            System.out.println("Username dan password valid, Anda dapat login ke dashboard.");
        } else {
            System.out.println("Username dan password salah.");
        }

        input.close();
    }
}
