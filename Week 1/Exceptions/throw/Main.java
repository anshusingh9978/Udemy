import java.lang.ArithmeticException;



public class Main {
    public static void main(String[] args) {
        int age=-5;

        if (age<0){
            throw new ArithmeticException("age cant be ngative");
        }

        System.out.println("AGE IS"+age);
    }
    
}
