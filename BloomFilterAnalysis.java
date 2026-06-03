public class BloomFilterAnalysis {

    public static void main(String[] args) {

        double n = 1000000.0;
        double m = 10000000.0;
        double k = 7.0;

        double fpr = Math.pow(
                (1 - Math.exp((-k * n) / m)), k);

        double optimalK = (m / n) * Math.log(2);

        System.out.println("Number of Keys (n)      : " + (long)n);
        System.out.println("Bit Array Size (m)      : " + (long)m);
        System.out.println("Hash Functions (k)      : " + (long)k);

        System.out.printf("\nFalse Positive Rate : %.4f\n", fpr);
        System.out.printf("FPR Percentage      : %.2f%%\n", fpr * 100);

        System.out.printf("\nOptimal k           : %.2f\n", optimalK);

        System.out.println("\nConclusion:");
        System.out.println("Bloom Filter avoids unnecessary SSTable disk reads.");
        System.out.println("False negatives are impossible.");
        System.out.println("k ≈ 7 minimizes the false positive rate.");
    }
}
