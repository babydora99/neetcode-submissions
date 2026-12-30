//String + Array + Math
class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0")||num2.equals("0")){
            return "0";
        }
        int m=num1.length();
        int n=num2.length();

        int[] res=new int[m+n];

        //multiply each digit
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                int digit1=num1.charAt(i)-'0';
                int digit2=num2.charAt(j)-'0';

                int prod=digit1*digit2+res[i+j+1];

                res[i+j+1]=prod%10;
                res[i+j]+=prod/10;
            }
        }
        //convert the array into string
        StringBuilder sb=new StringBuilder();
        for(int digit:res){
            if(sb.length()==0 && digit==0){
                continue;
            }
            sb.append(digit);
        }
        return sb.toString();
    }
}
