class Cashier {
    
    int price[];
    int n;
    int discount;
    int c=0;
    int products[];
    int store[];
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.price=prices;
        this.discount=discount;
        this.products=products;
         store=new int[201];
        for(int i=0;i<products.length;i++)
        {
            store[products[i]]=prices[i];
        }
    }
    
    
    public double getBill(int[] product, int[] amount) {
        double ans=0;
        c++;
        for(int i=0;i<product.length;i++)
        {
          
            ans+=(amount[i]*store[product[i]]);
        }
        if(c%n==0)
        {
            ans=ans*(100-discount)/100;
        }
        return ans;

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */