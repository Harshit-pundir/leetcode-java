class Cashier {
    int n;
    int discount;
    int customer = 1;

    HashMap<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for(int i = 0; i < products.length; i++){
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0.0;

        for(int i = 0; i < product.length; i++){
            total += map.get(product[i]) * amount[i];
        }

        if(customer % n == 0){
            total = total - (total * discount / 100.0);
        }

        customer++;

        return total;
    }
}
