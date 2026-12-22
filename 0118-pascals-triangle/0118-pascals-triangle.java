class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> ans = new ArrayList<>();

        for (int n = 1; n <= numRows; n++) {

            List<Integer> row = new ArrayList<>();
            long res = 1;

            row.add(1);

            for (int i = 1; i < n; i++) {
                res = res * (n - i);
                res = res / i;

                row.add((int) res);
            }

            ans.add(row);
        }

        return ans;
    }
}