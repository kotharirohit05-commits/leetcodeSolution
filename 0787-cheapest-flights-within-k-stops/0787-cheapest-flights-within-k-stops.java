class Solution {

    class Tuple{
        int first;
        int second;
        int third;
        Tuple(int first, int second, int third){
            this.first = first;
            this.second = second;
            this.third = third;
        }
    }

    class Pair{
        int first;
        int second;
        Pair(int first, int second){
            this.first = first;
            this.second = second;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {


        List<List<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        
        for(int i = 0; i < flights.length; i++){
            adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));
        }

        Queue<Tuple> q = new LinkedList<>();
        q.add(new Tuple(0,src,0));
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        while(!q.isEmpty()){

            Tuple curr = q.remove();
            int stops = curr.first;
            int node = curr.second;
            int weight = curr.third;
            if(stops > k) continue;

            for(Pair iter : adj.get(node)){
                int nn = iter.first;
                int nw = iter.second;

                if(weight + nw < dist[nn] && stops <= k){
                    dist[nn] = weight + nw;
                    q.add(new Tuple(stops + 1, nn,weight + nw));
                }
            }

        }

        if(dist[dst] == Integer.MAX_VALUE){
            return -1;
        }
        return dist[dst];
        
    }
}