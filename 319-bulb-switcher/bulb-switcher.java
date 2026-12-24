class Solution {
    public int bulbSwitch(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        int i = 1;
        int j = 1;
        while(i <= n){
            list.add(i);
            i += (j + 2);
            j += 2;
        }
        return list.size();
    }
}