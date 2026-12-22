class Solution {
    public String customSortString(String order, String s) {
        int[] hash=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hash[ch-'a']++;
        }
        StringBuilder sb=new StringBuilder();
        for(char c:order.toCharArray()){
            int len=hash[c-'a'];
            while(len-->0){
                sb.append(c);
            }
            hash[c-'a']=0;
        }
        for(int i=0;i<26;i++){
            if(hash[i]>0){
                int len=hash[i];
                while(len-->0){
                    sb.append((char)('a'+i));
                }
                hash[i]=0;
            }
        }
        return sb.toString();
        
    }
}