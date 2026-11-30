class Cashier {
     int discount,start,end;
     HashMap<Integer,Integer>mp;
    public Cashier(int n, int discount, int[] products, int[] prices) {
       this.discount = discount;
       start=0;
       end =n;
       mp = new HashMap<>();
       for(int i=0;i<products.length;i++)
       {
        mp.put(products[i],prices[i]);
       }
    }
    
    public double getBill(int[] product, int[] amount) {
        double ans =0.0;
        for(int i=0;i<product.length;i++)
        {
            ans+=(mp.get(product[i])*amount[i]);
        }
        if(start==end-1)
        {
            ans = ans*((100-discount)/100.0);
        }
        start=(start+1)%end;
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */