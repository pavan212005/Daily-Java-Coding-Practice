package methods;
public class EvenOdd {
    public static String evenOdd(int number) {
        if (number % 2 == 0) {  
            return "even";
        } else {
            return "odd";
        }
    }

    public static void main(String[] args) {
        System.out.println(evenOdd(4));
        System.out.println(evenOdd(7)); 
        System.out.println("even number: "+evenOdd(13));
    }
}
