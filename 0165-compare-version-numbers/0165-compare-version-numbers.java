class Solution {
    public int compareVersion(String version1, String version2) {
        int n1=version1.length();
        int n2=version2.length();
        int i=0;
        int j=0;
        while(i<n1 || j<n2){
            int ver1=0;
            while(i<n1 && version1.charAt(i)!='.'){
                ver1=ver1*10+(version1.charAt(i)-'0');
                i++;
            }
            int ver2=0;
            while(j<n2 && version2.charAt(j)!='.'){
                ver2=ver2*10+(version2.charAt(j)-'0');
                j++;
            }
            System.out.println("v1:"+ver1+",v2:"+ver2);
            if(ver1>ver2) return 1;
            if(ver1<ver2) return-1;
            if(i<n1 && version1.charAt(i)=='.') i++;
            if(j<n2 && version2.charAt(j)=='.') j++;

        }
        return 0;
    }
}