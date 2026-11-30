class Cashier {
    int n;
    int discount;
    int[] prod;
    int[] prc;
    int customer = 1;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        prod = new int[products.length];
        prc = new int[prices.length];

        for(int i = 0; i < products.length; i++){
            prod[i] = products[i];
        }

        for(int i = 0; i < prices.length; i++){
            prc[i] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0.0;

        for(int i = 0; i < product.length; i++){
            for(int j = 0; j < prod.length; j++){
                if(product[i] == prod[j]){
                    total += prc[j] * amount[i];
                    break;
                }
            }
        }

        if(customer % n == 0){
            double discountAmount = total * discount / 100.0;
            total = total - discountAmount;
        }

        customer++;

        return total;
    }
}
