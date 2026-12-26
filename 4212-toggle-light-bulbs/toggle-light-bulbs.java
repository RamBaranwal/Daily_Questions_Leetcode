class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < bulbs.size(); i++){
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0) + 1);
        }
        List<Integer> res = new ArrayList<>(); 
        for(Integer key : map.keySet()){
            if(map.get(key) % 2 != 0){
                res.add(key);
            }
        }
        Collections.sort(res);
        return res;
    }
}