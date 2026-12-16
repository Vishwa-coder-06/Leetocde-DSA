class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if(numerator==0) return "0";
        StringBuilder sb=new StringBuilder();
        if(numerator<0 || denominator<0) sb.append('-');
        if(sb.length()>0 && numerator<0 && denominator<0) sb.deleteCharAt(0);
        long nume=Math.abs((long)numerator);
        long deno=Math.abs((long)denominator);
        sb.append(nume/deno);
        long rem=nume%deno;
        if(rem==0) return sb.toString();
        sb.append('.');
        Map<Long,Integer> remidx=new HashMap<>();
        while(rem!=0){
            if(remidx.containsKey(rem)){
                int idx=remidx.get(rem);
                sb.insert(idx,'(');
                sb.append(')');
                break;
            }
            remidx.put(rem,sb.length());
            rem*=10;
            sb.append(rem/deno);
            rem%=deno;
        }
        return sb.toString();
    }
}