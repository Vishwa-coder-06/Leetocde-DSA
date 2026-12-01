class Solution {
    public String complexNumberMultiply(String num1, String num2) {
        int pos1=num1.indexOf('+');
        int r1=Integer.parseInt(num1.substring(0,pos1));
        int i1=Integer.parseInt(num1.substring(pos1+1,num1.length()-1));

        int pos2=num2.indexOf('+');
        int r2=Integer.parseInt(num2.substring(0,pos2));
        int i2=Integer.parseInt(num2.substring(pos2+1,num2.length()-1));

        int real=r1*r2 - i1*i2;
        int img=r1*i2 + r2*i1;

        return real+"+"+img+"i";

        
    }
}