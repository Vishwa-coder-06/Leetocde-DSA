class Solution {
    void backtrack(char[] chars,int idx,List<String>res){
        if(idx==chars.length){
            res.add(new String(chars));
            return;
        }

        char org=chars[idx];
        if(Character.isLetter(org)){
            chars[idx]=Character.toLowerCase(org);
            backtrack(chars,idx+1,res);
            chars[idx]=Character.toUpperCase(org);
            backtrack(chars,idx+1,res);

            chars[idx]=org;
        }
        else{
            backtrack(chars,idx+1,res);
        }

    }
    public List<String> letterCasePermutation(String s) {
        List<String>res=new ArrayList<>();
        backtrack(s.toCharArray(),0,res);
        return res;
    }
}