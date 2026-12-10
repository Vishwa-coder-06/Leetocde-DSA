class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totdiff=0;
        int tank=0;
        int start=0;
        for(int i=0;i<gas.length;i++){
            int curr=gas[i]-cost[i];
            totdiff+=curr;
            tank+=curr;
            if(tank<0){
                start=i+1;
                tank=0;
            }
           // System.out.println("curr:"+curr+",totdiff:"+totdiff+",tank:"+tank+",start:"+start);
        }
        return totdiff>=0?start:-1;
    }
}