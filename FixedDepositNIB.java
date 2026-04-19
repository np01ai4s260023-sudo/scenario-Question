public class FixedDepositNIB {
    public static void main(String[] args) {
        double[][] fdData = {
            {10000, 8,  1},
            {25000, 9,  2},
            {50000, 10, 3},
            {75000, 11, 4},
            {100000, 12, 5}
        };
        double minDeposit = 1000;
        double maxYears   = 5;
        double feeRate    = 0.005;
        System.out.println("====================================================");
        System.out.println("       Nepal Investment Bank - FD Calculator        ");
        System.out.println("====================================================");
        int i = 0;
        while (i < fdData.length) {

            double P           = fdData[i][0];
            double annualRate  = fdData[i][1];
            double years       = fdData[i][2];

            if (P < minDeposit) {
                System.out.println("FD " + (i+1) + ": Invalid - Minimum deposit is Rs. 1000");
                i++;
                continue;
            }
            if (years > maxYears) {
                System.out.println("FD " + (i+1) + ": Invalid - Maximum duration is 5 years");
                i++;
                continue;
            }
            double monthlyRate = annualRate / 100 / 12;
            int    months      = (int)(years * 12);
            double A   = P * Math.pow(1 + monthlyRate, months);
            double fee = A * feeRate;
            double finalAmount = A - fee;

            System.out.println("\nFD #" + (i + 1));
            System.out.println("  Principal       : Rs. " + P);
            System.out.println("  Annual Rate     : " + annualRate + "%");
            System.out.println("  Duration        : " + (int)years + " year(s) (" + months + " months)");
            System.out.printf ("  Maturity Amount : Rs. %.2f%n", A);
            System.out.printf ("  Processing Fee  : Rs. %.2f%n", fee);
            System.out.printf ("  Final Amount    : Rs. %.2f%n", finalAmount);
            System.out.println("----------------------------------------------------");

            i++;
        }
    }
}