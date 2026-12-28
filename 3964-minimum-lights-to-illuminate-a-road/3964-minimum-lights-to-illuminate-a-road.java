class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] arr = new int[n + 1];

        for(int i = 0; i < n; i++){
            
            if(lights[i] != 0){
                int fi = Math.max(0, i - lights[i]);
                int li = Math.min(n-1, i + lights[i]);
                arr[fi] += 1;
                arr[li + 1] +=  -1;
                
            }
        }
        
        int[] ps = new int[n+1];
        ps[0] = arr[0];
        for(int i = 1; i < n + 1; i++){
            ps[i] = ps[i-1] + arr[i];
        }

        int ans = 0;

        for(int i = 0; i < n ; i++){
            if(ps[i] == 0) {
                ans++;
                i += 2;
            }
        }

        return ans;

    }
}