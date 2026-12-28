class Solution {
    public String minRemoveToMakeValid(String s) {
        int n=s.length();
        boolean[] rem=new boolean[n];
        Deque<Integer> open=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='(') open.push(i);
            else if(ch==')'){
                if(!open.isEmpty()){
                    open.pop();
                }
                else rem[i]=true;
            }
        }
        while(!open.isEmpty()){
            rem[open.pop()]=true;
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<n;i++){
            if(!rem[i]) res.append(s.charAt(i));
        }
        return res.toString();
    }
}