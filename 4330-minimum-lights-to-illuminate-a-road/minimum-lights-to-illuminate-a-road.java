class Solution {
    public int minLights(int[] lights) {
        int count = 0;
        int n = lights.length;
        int[] diff = new int[n + 1];
        boolean[] visible = new boolean[n];
        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int active = 0;
        // System.out.println(Arrays.toString(diff));
        for(int i = 0; i < n; i++){
            active += diff[i];
            visible[i] = active > 0;
            // System.out.println(active);
        }
        for(int i = 0; i < n; i++){
            if(!visible[i]){
                if(((i + 1) <= (n - 1)) && ((i + 2) <= (n - 1)) && (visible[i + 1] == false) && (visible[i + 2] == false)){
                    count++;
                    visible[i] = true;
                    visible[i + 1] = true;
                    visible[i + 2] = true;
                }
                else if(i + 1 <= n - 1 && visible[i + 1] == false){
                    count++;
                    visible[i] = true;
                    visible[i + 1] = true;
                }
                else if(i == n - 1 && visible[i] == false){
                    count++;
                    visible[i] = true;
                }
                else if(!visible[i]){
                    count++;
                    visible[i] = true;
                }
            }
        }
        return count;
    }
}