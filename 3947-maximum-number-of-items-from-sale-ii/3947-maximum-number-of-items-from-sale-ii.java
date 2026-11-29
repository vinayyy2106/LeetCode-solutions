class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int[] freq=new int[n+1];
        int cheapest_price=Integer.MAX_VALUE;
        for(int[] item:items){
            int fac=item[0];
            int price=item[1];
            freq[fac]++;
            cheapest_price=Math.min(cheapest_price,price);
        }
        int[] factor_count=new int[n+1];
        for(int i=1;i<=n;i++){
            for(int k=i;k<=n;k+=i){
                factor_count[i]+=freq[k];
            }
        }
        List<int[]> list = new ArrayList<>();
        for(int[] item:items){
            int fac=item[0];
            int price=item[1];
            int count=factor_count[fac]-1;//exclude the item itself
            if(count>0 && price<2*cheapest_price){
                list.add(new int[]{price,count});
            }
        }
        list.sort((a, b) -> Integer.compare(a[0], b[0]));
        int result=0;
        for(int[] arr:list){
            int p=arr[0];
            int count=arr[1];
            int minPurchases=Math.min(count,budget/p);
            budget-=(minPurchases*p);
            result+=2*minPurchases;
        }
        result+=(budget/cheapest_price);
        return result;
    }
}