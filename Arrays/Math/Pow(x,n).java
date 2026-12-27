class Solution {
    public double myPow(double x, int n) {
        if(n==0){
            return 1.0;
        }
        if(n<0){
            if(n==Integer.MIN_VALUE){
                return 1.0/(x*myPow(x,-(n+1)));
            }
            return 1.0/myPow(x,-n);
        }
        double half=myPow(x,n/2);
        double halfPowSq=half*half;
        if(n%2!=0){
            halfPowSq=x*halfPowSq;
        }
        return halfPowSq;
    }
}