    import java.util.Scanner;

    public class persiapanuts8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

     
        final double PRICE_PER_ITEM = 20000;
        
       
        System.out.print("Masukkan jumlah barang: ");
        int quantity = input.nextInt();

      
        int discountSteps = quantity / 10; 
        double discountPercent = discountSteps * 5;

       
        if (discountPercent > 50) {
            discountPercent = 50;
        }

      
        double totalPrice = quantity * PRICE_PER_ITEM;

      
        double discountAmount = totalPrice * (discountPercent / 100);

        
        double finalPrice = totalPrice - discountAmount;

       
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("Jumlah barang     : " + quantity);
        System.out.println("Harga per barang  : Rp" + PRICE_PER_ITEM);
        System.out.println("Diskon            : " + discountPercent + "%");
        System.out.println("Total sebelum diskon : Rp" + totalPrice);
        System.out.println("Total setelah diskon  : Rp" + finalPrice);

        input.close();
    }
}


