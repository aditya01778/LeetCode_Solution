class Solution {
    private char[] a, b;
    private boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        visited = new boolean[a.length + 1][b.length + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == a.length && j == b.length) return diff == 0;

        // If we've been here before, it already failed
        if (visited[i][j][diff + 1000]) return false;
        visited[i][j][diff + 1000] = true;

        // Expand a number in s1: try every prefix of the digit run
        if (i < a.length && Character.isDigit(a[i])) {
            int num = 0;
            for (int k = i; k < a.length && Character.isDigit(a[k]); k++) {
                num = num * 10 + (a[k] - '0');
                if (dfs(k + 1, j, diff + num)) return true;
            }
        }

        // Expand a number in s2
        if (j < b.length && Character.isDigit(b[j])) {
            int num = 0;
            for (int k = j; k < b.length && Character.isDigit(b[k]); k++) {
                num = num * 10 + (b[k] - '0');
                if (dfs(i, k + 1, diff - num)) return true;
            }
        }

        boolean letterA = i < a.length && !Character.isDigit(a[i]);
        boolean letterB = j < b.length && !Character.isDigit(b[j]);

        if (diff > 0) {
            // s2 is behind: its letter matches a wildcard from s1
            return letterB && dfs(i, j + 1, diff - 1);
        }
        if (diff < 0) {
            // s1 is behind: its letter matches a wildcard from s2
            return letterA && dfs(i + 1, j, diff + 1);
        }
        // Aligned: both letters must be identical
        return letterA && letterB && a[i] == b[j] && dfs(i + 1, j + 1, 0);
    }
}