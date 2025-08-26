public class MultipleCatch {
    public static void main(String[] args) {
        try {
            int x = 10 / 0;   // ArithmeticException
            String s = null;
            System.out.println(s.length()); // NullPointerException
        }
        catch (ArithmeticException e) {
            System.out.println("Can't divide by zero!");
        }
        catch (NullPointerException e) {
            System.out.println("Null value accessed!");
        }
        catch (Exception e) {
            System.out.println("Other Exception: " + e);
        }
    }
}

