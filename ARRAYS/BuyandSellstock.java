public class BuyandSellstock {
    
    public static int buyandsellStock(int Prices[]) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i= 0; i<Prices.length;i++){

            if(buyPrice<Prices[i]) {
             int profit = Prices[i] - buyPrice;
             maxProfit = Math.max(profit,maxProfit);

            }
            else{
                buyPrice = Prices[i];
            }
        }
    return maxProfit;
        

    }
    public static void main(String[]args){
       int Prices[] = {7, 6, 4, 3, 1};
       System.out.println(buyandsellStock(Prices));
    }
}
