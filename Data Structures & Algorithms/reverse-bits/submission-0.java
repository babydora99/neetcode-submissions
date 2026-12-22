class Solution {
    public int reverseBits(int n) {
        int res=0;
        for(int i=0;i<32;i++){
            //extract the last bit
            int bit=(n&1);
            //shift res left
            res=(res<<1)|bit;
            //move to next bit
            n=n>>>1;
        }
        return res;
    }
}
