import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq); // ascending, unused letters (0) come first

        int deletions = 0;
        // keep the k largest counts, delete the rest
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }
        return deletions;
    }
}