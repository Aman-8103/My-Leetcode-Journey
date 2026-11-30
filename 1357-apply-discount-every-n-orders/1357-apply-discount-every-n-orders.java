class Cashier {
    private final int n;
    private final double discountMultiplier;
    private int customerCount;
    private final int[] pricesMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        // Pre-calculate the multiplier once instead of on every nth call
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.customerCount = 0;
        
        // Problem constraint: 1 <= products[i] <= 200
        this.pricesMap = new int[201];
        for (int i = 0; i < products.length; i++) {
            pricesMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        // Use an integer accumulator to avoid floating-point math inside the loop
        int totalBill = 0;
        
        for (int i = 0; i < product.length; i++) {
            totalBill += pricesMap[product[i]] * amount[i];
        }
        
        // Reset counter instead of using the modulo (%) operator
        if (++customerCount == n) {
            customerCount = 0;
            return totalBill * discountMultiplier;
        }
        
        return totalBill;
    }
}
