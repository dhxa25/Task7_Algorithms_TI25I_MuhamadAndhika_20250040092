public class persiapanuts3 {
    public static void main(String[] args) { 
        int result = 6;
        int a = -4;
        System.out.print("\n" + result + " ");
        for ( int b = 5; b <=11; b+=2) {
            result +=a;
            System.out.print( result + " ");
            result +=b;
        System.out.print(result + " ");
        a -=2;
        }
    }
}
