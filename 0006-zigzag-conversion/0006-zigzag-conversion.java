class Solution {
    public String convert(String s, int numRows) {
        if(numRows<=1 || numRows>=s.length()) return s;
        StringBuilder[] rows=new StringBuilder[numRows];
        for(int i=0;i<numRows;i++){
            rows[i]=new StringBuilder();
        }

        int curr=0;
        boolean towardsdown=false;
        for(int i=0;i<s.length();i++){
            rows[curr].append(s.charAt(i));
            if(curr==0 || curr==numRows-1){
                towardsdown=!towardsdown;
            }
            curr+=towardsdown?1:-1;
        }
        StringBuilder res=new StringBuilder(s.length());
        for(StringBuilder row:rows){
            res.append(row);
        }
        return res.toString();
        
    }
}