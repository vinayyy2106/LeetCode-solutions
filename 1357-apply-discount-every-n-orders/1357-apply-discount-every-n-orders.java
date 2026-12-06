class Cashier {
    int i=0;
    int n;
    int[] products;
    int[] prices;
    int discount;
    Map<Integer,Integer> mp=new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.products=products;
        this.prices=prices;
        this.discount=discount;
        for(int i=0;i<products.length;i++){
            mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double total=0;
        i+=1;
        if(i%n==0){
            total=getTotal(product,amount);
            total=total*(100-discount)/100.0;
        }else{
            total=getTotal(product,amount);
        }
        return total;
    }
    public double getTotal(int[] product,int[] amount){
        double total=0;
        for(int i=0;i<product.length;i++){
            total+=(mp.get(product[i]) * amount[i]);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */