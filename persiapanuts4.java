public class persiapanuts4 {
    public static void main(String[] args) {
        for (int x = 1; x <= 3; x++) {          
            for (int y = 1; y <= 8; y++) {      
                if (x % 2 == 1) {               
                    if (y % 2 == 1)
                        System.out.print("A");
                    else
                        System.out.print("B");
                } else {                        
                    if (y % 2 == 1)
                        System.out.print("B");
                    else
                        System.out.print("A");
                }

                if (y < 8) System.out.print(" "); 
            }
            System.out.println(); 
        }
    }
}