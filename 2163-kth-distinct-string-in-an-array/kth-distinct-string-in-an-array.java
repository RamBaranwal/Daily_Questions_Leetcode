class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> res = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            res.put(arr[i], res.getOrDefault(arr[i], 0) + 1);
        }
        System.out.println(res);
        for(int i = 0; i < arr.length; i++){
            if(res.get(arr[i]) == 1){
                k--;
                if(k == 0){
                    return arr[i]; 
                }
            }
        }
        return "";
    }
}