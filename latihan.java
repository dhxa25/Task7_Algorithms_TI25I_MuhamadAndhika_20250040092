import java.util.Scanner;

public class latihan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println(" Age Group ");
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if (age < 13) {
            System.out.print(" mane budak leutik ");
        } else if (age > 13 && age < 19) {
            System.out.print(" kamu masuk ranah remaja ");
        } else if (age > 20 && age < 60) {
            System.out.print("mane bujangan otw kawin ");
        } else if (age == 60) {
            System.out.print(" otw bau taneh ");
        }
        
        input.close();
    }
    
}
