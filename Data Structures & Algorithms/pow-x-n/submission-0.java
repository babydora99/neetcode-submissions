//Binary Exponentiation (Fast Power)
class Solution {
    public double myPow(double x, int n) {
        long power=n;
        if(power<0){
            x=1/x;
            power=-power;
        }
        double res=1.0;
        while(power>0){
            //if power is odd
            if(power%2==1){
                res=res*x;
            }
            //square the base
            x*=x;
            //divide power by 2
            power/=2;
        }
        return res;
    }
}
