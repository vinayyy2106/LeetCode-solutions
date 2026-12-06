class Solution {
    private long ab, bc, ac, abc;

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        ab=lcm(a,b);
        bc=lcm(b,c);
        ac=lcm(a,c);
        abc=lcm(ab,c);
        long l = 1, r = 2_000_000_000L, result = r;
        while(l<=r){
            long mid=l+(r-l)/2;
            if(findCount(mid,a,b,c)>=n){
                result=mid;
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return (int)result;

    }
    public long findCount(long mid,long a,long b,long c){
        long c1=mid/a;
        long c2=mid/b;
        long c3=mid/c;
        return (c1+c2+c3)-(mid/ac)-(mid/bc)-(mid/ab)+(mid/abc);
    }
}