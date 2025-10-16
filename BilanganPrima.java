public class BilanganPrima {
    public static void main(String[] args) {
        System.out.println("=== Bilangan Prima dan Bukan (0–20) ===");

        for (int i = 0; i <= 20; i++) {
            if (i < 2) {
                System.out.println(i + " bukan bilangan prima");
                continue;
            }
            boolean prima = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima)
                System.out.println(i + " adalah bilangan prima");
            else
                System.out.println(i + " bukan bilangan prima");
        }
    }
}
