class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[bulbs.size()];
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = bulbs.get(i);
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int x : arr){
            map.put(x , map.getOrDefault(x , 0) + 1);
        }
        ArrayList<Integer> res = new ArrayList<>();
        int k = 0;
        for(int x : map.keySet()){
            int freq = map.get(x);
            if(freq % 2 == 1){
                res.add(x);
            }
        }
        Collections.sort(res);
        return res;
        
    }
}