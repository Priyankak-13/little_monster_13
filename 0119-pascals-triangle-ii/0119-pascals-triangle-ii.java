class Solution {
    public List<Integer> getRow(int rowIndex) {

        int n = rowIndex + 1;
        
        long ans = 1;

        List<Integer> result = new ArrayList<>();

        result.add((int) ans);

        for(int i = 1; i < n; i++) {

            ans = ans * (n - i);
            ans = ans / i;

            result.add((int) ans);
        }
        return result;
    }
}