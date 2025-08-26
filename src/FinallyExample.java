public class FinallyExample {
    public static void main(String[] args) {
        try {
            int x = 10 / 0;  // may cause exception
        } catch (Exception e) {
            System.out.println("Exception caught");
        } finally {
            System.out.println("Finally always executes");
        }
    }
}
