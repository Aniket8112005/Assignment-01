class Solution {
    public int maxSumCyclic(String s) {
        int n = s.length();
        String temp = s + s;

        int[] visited = new int[26];
        int left = 0;
        int sum = 0;
        int maxSum = 0;

        for (int right = 0; right < 2 * n; right++) {
            int idx = temp.charAt(right) - 'a';

            // Remove duplicates
            while (visited[idx] == 1) {
                int leftIdx = temp.charAt(left) - 'a';
                visited[leftIdx] = 0;
                sum -= (leftIdx + 1);
                left++;
            }

            // Add current character
            visited[idx] = 1;
            sum += (idx + 1);

            // Ensure window size <= n (cyclic constraint)
            if (right - left + 1 <= n) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();
        String s = "abcabc";
        System.out.println(obj.maxSumCyclic(s));
    }
}