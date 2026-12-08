class Solution {
    public void backtrack(int[] nums,List<Integer>sub,List<List<Integer>>res){
        if(sub.size()==nums.length){
            res.add(new ArrayList<>(sub));
        }
        else {
            for(int i=0;i<nums.length;i++){
                if(sub.contains(nums[i])) continue;
                sub.add(nums[i]);
                backtrack(nums,sub,res);
                sub.remove(sub.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        backtrack(nums,new ArrayList<>(),res);
        return res;
    }
}