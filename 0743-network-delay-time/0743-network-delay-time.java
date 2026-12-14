class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
       HashMap<Integer,List<int[]>> adjList=new HashMap<>();
       for(int i=1;i<=n;i++) adjList.put(i,new ArrayList<>());

       for(int[] edges:times){
        int u=edges[0];
        int v=edges[1];
        int w=edges[2];
        adjList.get(u).add(new int[]{v,w});
       }

       int[] dist= new int[n+1];
       Arrays.fill(dist,Integer.MAX_VALUE);
       PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->a[1]-b[1]);
       dist[k]=0;
       pq.offer(new int[]{k,0});

       while(!pq.isEmpty()){
        int[] curr=pq.poll();
        int node=curr[0];
        int cost=curr[1];
        if(dist[node]<cost) continue;
        List<int[]>neigh=adjList.get(node);
        for(int[] nei:neigh){
            int newcost=cost+nei[1];
            if(newcost<dist[nei[0]]){
                dist[nei[0]]=newcost;
                pq.offer(new int[]{nei[0],newcost});
            }
        }
       }
       int totaltime=0;
       for(int i=1;i<=n;i++) totaltime=Math.max(totaltime,dist[i]);
       return totaltime==Integer.MAX_VALUE?-1:totaltime;


    }
}