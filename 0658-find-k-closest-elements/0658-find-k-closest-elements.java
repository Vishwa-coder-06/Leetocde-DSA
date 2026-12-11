class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->{
            long disA=Math.abs((long)a-x);
            long disB=Math.abs((long)b-x);
            if(disA!=disB) return Long.compare(disB,disA);
            return Integer.compare(b,a);
        });
        for(int num:arr){
            pq.offer(num);
            if(pq.size()>k) pq.poll();
        }
        List<Integer>res=new ArrayList<>(pq);
        Collections.sort(res);
        return res;
        
    }
}