class Solution {
    String inter(String w1,String w2){
        int[] hash=new int[26];
        for(int i=0;i<w1.length();i++) hash[w1.charAt(i)-'a']++;
        StringBuilder res=new StringBuilder();
        for(int i=0;i<w2.length();i++){
            if(hash[w2.charAt(i)-'a']>0)
              res.append(w2.charAt(i));
            hash[w2.charAt(i)-'a']--;
        }
        return res.toString();
    }
    public List<String> commonChars(String[] words) {
        if(words.length==1) return new ArrayList<>(Arrays.asList(words[0].split("")));
          String wd=words[0];
          for(int i=1;i<words.length;i++){
            wd=inter(wd,words[i]);
            if(wd.isEmpty()) return Collections.emptyList();
          }
          List<String>res=new ArrayList<>(wd.length());
          for(int i=0;i<wd.length();i++){
            res.add(String.valueOf(wd.charAt(i)));
          }
          return res;
        
    }
}