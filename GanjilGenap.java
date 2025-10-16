public class GanjilGenap {
    public static void main(String[] args) {
        System.out.println("=== Bilangan Ganjil dan Genap (0–20) ===");

        System.out.print("Bilangan Genap: ");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0)
                System.out.print(i + " ");
        }

        System.out.print("\nBilangan Ganjil: ");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 != 0)
                System.out.print(i + " ");
        }

        System.out.println();
    }
}
