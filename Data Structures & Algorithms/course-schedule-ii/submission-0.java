class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        //1.Build adj list
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            list.add(new ArrayList<>());
        }
        for(int[] p : prerequisites){
            int pre = p[1];
            int c = p[0];
            list.get(pre).add(c);
        }

        //2.Find indgree
        int[] in = new int[numCourses];
        for(int[] p : prerequisites){
            int c = p[0];
            in[c]++;
        }

        //3.Add 0 indegree to queue
        Queue<Integer> q = new ArrayDeque<>();

        for(int i=0;i<numCourses;i++){
            if(in[i] == 0){
                q.offer(i);
            }
        }
        //4.Loop
        int[] res = new int[numCourses];
        int index = 0;
        while(!q.isEmpty()){

            int node = q.poll();
            res[index++] = node;

            for(int n : list.get(node)){
                in[n]--;
                if(in[n] == 0){
                    q.offer(n);
                }
            }
        }
        //5 If cycle
        if(index != numCourses){
            return new int[0];
        }
        return res;

    }
}