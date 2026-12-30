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
        q.add(new Tuple(0, src, 0));
        int[] ans = new int[n];
        Arrays.fill(ans, Integer.MAX_VALUE);
        ans[src] = 0;

        while(!q.isEmpty()){
            
            int stops = q.peek().first;
            int station = q.peek().second;
            int cost = q.peek().third;
            q.remove();
            if(stops > k) continue;

            for(Pair iter : adj.get(station)){
                
                int newstop = iter.first;
                int newcost = iter.second;

                if(cost + newcost < ans[newstop] && stops <= k){
                ans[newstop] = cost + newcost;
                q.add(new Tuple(stops + 1, newstop , newcost + cost));
                }
                
            }

        }
       
        if(ans[dst] == Integer.MAX_VALUE) return -1;

       return ans[dst];
        
    }
}