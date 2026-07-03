    class Solution {
        public int longestConsecutive(int[] nums) {
            HashSet<Integer> hs = new HashSet<>();
            int max = 0;
            for(int n : nums){
                hs.add(n);
            }
            for(int n : nums){
                if(!hs.contains(n-1)){
                    int c = n;
                    int l = 1;
                    while(hs.contains(c+1)){
                        c++;
                        l++;
                    }
                max = Math.max(max,l);
                }
            }
    return max;
    }
}