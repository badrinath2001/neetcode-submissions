class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        //sort the given intervals
        Arrays.sort(intervals, (a,b)->(a[0]-b[0]));

        int n = intervals.length;
        int res = 0;

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i=1;i<n;i++){
            int s = intervals[i][0];
            int e = intervals[i][1];

            if(s < end){
                res++;
                end = Math.min(e,end);
            }
            else{
                start = s;
                end = e;
            }
        }
        return res;
    }
}
