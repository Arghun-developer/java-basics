public class NumberErrorHandling {
    void main() {
        try {
            int number = Integer.parseInt("ten");
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format. " + e.getMessage());
        }
    }
}
