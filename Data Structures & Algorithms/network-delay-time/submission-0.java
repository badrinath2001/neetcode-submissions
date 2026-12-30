class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        //1.Build the adjacency matrix
        List<List<int[]>> list = new ArrayList<>();
        for(int i=0;i<=n;i++){
            list.add(new ArrayList<>());
        }

        for(int[] t : times){
            int s = t[0];
            int d = t[1];
            int weight = t[2];
            list.get(s).add(new int[]{d,weight});
        }

        //distances
        int[] dist = new int[n+1];
        // for(int i=0;i<n;i++){
        //     dist[i] = Integer.MAX_VALUE;
        // }
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] =0;

        //Queue
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));

        pq.offer(new int[]{k,0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int node = curr[0];
            int currdist = curr[1];

            if(currdist > dist[node]){
                continue;
            }

            //relax
            for(int[] edge : list.get(node)){

                int neighbour = edge[0];
                int weight = edge[1];

                int newdist = currdist + weight;

                if(newdist < dist[neighbour]){
                    dist[neighbour] = newdist;
                    pq.offer(new int[]{neighbour, newdist});
                }
            }
        }

        //answer
        int ans = 0;
        for(int i=1;i<=n;i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }
            ans = Math.max(ans, dist[i]);
        }
        return ans;
    }
}
