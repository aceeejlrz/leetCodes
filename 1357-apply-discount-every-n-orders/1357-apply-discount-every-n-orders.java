class Cashier {

    private final int n;
    private final int discount;
    private final int[] priceById = new int[201]; // product ID -> price
    private int customerCount = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            priceById[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double bill = 0;

        for (int j = 0; j < product.length; j++) {
            bill += amount[j] * priceById[product[j]];
        }

        if (customerCount % n == 0) { // every nth customer gets the discount
            bill = bill * (100 - discount) / 100;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */