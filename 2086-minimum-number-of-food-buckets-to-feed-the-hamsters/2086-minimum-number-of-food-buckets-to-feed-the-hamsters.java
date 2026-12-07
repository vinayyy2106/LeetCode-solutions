class Solution {
    public int minimumBuckets(String hamsters) {
        int i=0;
        int n=hamsters.length();
        int minFoodCount=0;
        while(i<n){
            if(hamsters.charAt(i)=='H'){
                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    minFoodCount++;
                    i+=3;
                }else if(i-1>=0 && hamsters.charAt(i-1)=='.'){
                    i+=1;
                    minFoodCount++;
                }else{
                    return -1;
                }
            }else{
                i++;
            }
        }
        return minFoodCount;
    }
}