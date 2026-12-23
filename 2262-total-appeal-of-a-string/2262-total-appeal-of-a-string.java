class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1); // -1 means not seen yet

        long total = 0;
        long curr = 0; // total appeal of substrings ending at i

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            curr += i - last[c];
            total += curr;
            last[c] = i;
        }

        return total;
    }
}