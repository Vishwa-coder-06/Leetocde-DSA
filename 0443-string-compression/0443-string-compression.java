class Solution {
    void rev(char[] chars,int i,int j){
        while(i<j){
            char temp=chars[i];
            chars[i]=chars[j];
            chars[j]=temp;
            i++;
            j--;
        }
    }
    public int compress(char[] chars) {
        int n=chars.length;
        if(n==0) return 0;
        int l=0,r=0;
        while(r<n){
            char ch=chars[r];
            int cnt=0;
            while(r<n && chars[r]==ch){
                r++;
                cnt++;
            }
            chars[l++]=ch;
            if(cnt>1){
                int st=l;
                while(cnt>0){
                    chars[l++]=(char)((cnt%10)+'0');
                    cnt/=10;
                }
                rev(chars,st,l-1);
            }
        }
        return l;
    }
}