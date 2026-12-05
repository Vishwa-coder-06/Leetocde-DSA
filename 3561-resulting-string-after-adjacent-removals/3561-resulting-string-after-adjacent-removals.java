class Solution {
    public String resultingString(String s) {
        int n=s.length();
        Stack<Character>st=new Stack<>();
        int i=0;
        while(i<n){
            if(!st.isEmpty()){
                int diff=Math.abs(st.peek()-s.charAt(i));
                if(diff==1 || diff==25){
                    st.pop();
                    i++;
                    continue;
                }
            }
            st.push(s.charAt(i));
            i++;
        }
        StringBuilder sb=new StringBuilder("");
        while(!st.isEmpty()) sb.append(st.pop());
        return sb.reverse().toString();
    }
}