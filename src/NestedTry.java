public class NestedTry {
    public static void main(String[] args) {
        try {
            try {
                int x = 10 / 0;   // ArithmeticException
            } catch (ArithmeticException e) {
                System.out.println("Inner: Division by zero");
            }

            try {
                String s = null;
                System.out.println(s.length()); // NullPointerException
            } catch (NullPointerException e) {
                System.out.println("Inner: Null value accessed");
            }
        } catch (Exception e) {
            System.out.println("Outer: General exception");
        }
    }
}

