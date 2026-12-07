class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length, count = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') continue;

            // Already fed by a bucket on the left
            if (i > 0 && s[i - 1] == 'B') continue;

            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B';      // prefer right: may feed next hamster too
                count++;
            } else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';      // fallback: place on left
                count++;
            } else {
                return -1;           // no space on either side
            }
        }
        return count;
    }
}