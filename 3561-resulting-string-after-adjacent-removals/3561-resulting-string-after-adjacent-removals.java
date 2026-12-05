class Solution {
    public String resultingString(String s) {
        char[] st=new char[s.length()];
        int top=-1;
        for(char ch:s.toCharArray()){
            if(top>=0 && (Math.abs(ch-st[top])==1 || Math.abs(ch-st[top])==25)){
                    top--;
            }
            else st[++top]=ch;
        }
        return new String(st,0,top+1);
    }
}