import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight of gold in air (grams): ");
        double weightAir = sc.nextDouble();

        System.out.print("Enter weight of gold in water (grams): ");
        double weightWater = sc.nextDouble();

        double density = weightAir / (weightAir - weightWater);

        double purityPercent = (density / 19.3) * 100;
        double karat = (purityPercent / 100) * 24;

        System.out.println("\n--- GOLD ACCURACY REPORT ---");
        System.out.printf("Calculated Density: %.2f\n", density);
        System.out.printf("Estimated Purity: %.2f%%\n", purityPercent);
        System.out.printf("Estimated Karat: %.2fK\n", karat);

        if (karat >= 22) {
            System.out.println("Gold Quality: High (22K or above)");
        } else if (karat >= 18) {
            System.out.println("Gold Quality: Medium (18K)");
        } else {
            System.out.println("Gold Quality: Low");
        }
    }
}
