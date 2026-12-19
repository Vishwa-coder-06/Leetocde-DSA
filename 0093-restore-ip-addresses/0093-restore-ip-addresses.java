class Solution {
    List<String>res=new ArrayList<>();
    String str="";
    public void backtrack(int idx,int dc,StringBuilder sb){
        if(dc==4){
            if(idx==str.length()) res.add(sb.toString());
            return;
        }
        for(int len=1;len<=3;len++){
            if(idx+len>str.length()) break;
            String sub=str.substring(idx,idx+len);
            if(isValid(sub)){
                int prevlen=sb.length();
                sb.append(sub);
                if(dc<3)sb.append(".");
                backtrack(idx+len,dc+1,sb);
                sb.setLength(prevlen);
            }
        }
    }
    public boolean isValid(String sg){
        if(sg.charAt(0)=='0' && sg.length()>1) return false;
        int value=Integer.parseInt(sg);
        return value>=0 && value<=255;
    }
    public List<String> restoreIpAddresses(String s) {
        if(s.length()<4 || s.length()>12) return res;
        str=s;
        backtrack(0,0,new StringBuilder());
        return res;
    }
}