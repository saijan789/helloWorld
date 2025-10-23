public class Fibanocci {

    // 💡 New method to return the series as a String (easy to test)
    public static String generateSeries(int n) {
        if (n <= 0) {
            return "";
        }
        if (n == 1) {
            return "0";
        }

        int n1 = 0;
        int n2 = 1;

        StringBuilder sb = new StringBuilder();
        sb.append(n1).append(", ").append(n2);

        for (int i = 2; i < n; i++) {
            int n3 = n1 + n2;
            sb.append(", ").append(n3);
            n1 = n2;
            n2 = n3;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int n = 10; // The number of terms to generate

        System.out.println("Fibonacci Series up to " + n + " terms:");

        // The main method now calls the testable method
        System.out.println(generateSeries(n));
    }
}