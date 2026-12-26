class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean[] light = new boolean[101];

        for(int i = 0; i < bulbs.size(); i ++) {
            int index = bulbs.get(i);
            light[index] = !light[index];
        }

        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i <= 100; i++){
            if(light[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}