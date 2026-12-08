class Solution {
    int xorsum=0;
    public void backtrack(int idx,int[] nums,ArrayList<Integer>sub){
        if(idx==nums.length){
            int xor=0;
            for(int i=0;i<sub.size();i++){
                xor^=sub.get(i);
            }
            xorsum+=xor;
            return;
        }
        sub.add(nums[idx]);
        backtrack(idx+1,nums,sub);

        sub.remove(sub.size()-1);
        backtrack(idx+1,nums,sub);
    }
    public int subsetXORSum(int[] nums) {
        backtrack(0,nums,new ArrayList<>());
        return xorsum;
    }
}