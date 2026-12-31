class Solution {
    public int findCenter(int[][] edges) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int[] x : edges){
            int u = x[0];
            int v = x[1];
            map.put(u, map.getOrDefault(u, 0) + 1);
            map.put(v, map.getOrDefault(v, 0) + 1);
        }

        for(int f : map.keySet()){
            int freq = map.get(f);
            if(freq == edges.length ){
                return f;
            }
        }

        return -1;

    }
}