
class Solution {

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    static class LiChaoTree {

        long[] xs;
        Line[] tree;
        int n;

        LiChaoTree(long[] xs) {
            this.xs = xs;
            this.n = xs.length;
            this.tree = new Line[4 * n];
        }

        void add(Line line) {
            insert(1, 0, n - 1, line);
        }

        void insert(int node, int l, int r, Line line) {

            if (tree[node] == null) {
                tree[node] = line;
                return;
            }

            int mid = (l + r) / 2;

            if (line.get(xs[mid]) < tree[node].get(xs[mid])) {
                Line temp = tree[node];
                tree[node] = line;
                line = temp;
            }

            if (l == r) return;

            if (line.get(xs[l]) < tree[node].get(xs[l])) {
                insert(node * 2, l, mid, line);
            } 
            else if (line.get(xs[r]) < tree[node].get(xs[r])) {
                insert(node * 2 + 1, mid + 1, r, line);
            }
        }

        long query(int index) {
            return query(1, 0, n - 1, index);
        }

        long query(int node, int l, int r, int index) {

            long ans = Long.MAX_VALUE / 4;

            if (tree[node] != null) {
                ans = tree[node].get(xs[index]);
            }

            if (l == r) return ans;

            int mid = (l + r) / 2;

            if (index <= mid) {
                return Math.min(ans,
                    query(node * 2, l, mid, index));
            } 
            else {
                return Math.min(ans,
                    query(node * 2 + 1, mid + 1, r, index));
            }
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] p = new long[n];
        long[] q = new long[n];

        p[0] = nums[0];
        q[0] = cost[0];

        for (int i = 1; i < n; i++) {
            p[i] = p[i - 1] + nums[i];
            q[i] = q[i - 1] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n];
        long answer = INF;

        for (int i = 1; i <= n; i++) {

            int size = n - i + 1;

            long[] xs = new long[size];

            for (int j = 0; j < size; j++) {
                int r = i - 1 + j;
                xs[j] = p[r] + (long) k * i;
            }

            LiChaoTree cht = new LiChaoTree(xs);

            if (i == 1) {
                cht.add(new Line(0, 0));
            } else {
                int t = i - 2;
                cht.add(new Line(-q[t], prev[t]));
            }

            long[] curr = new long[n];

            for (int r = i - 1; r < n; r++) {

                int index = r - (i - 1);

                long x = xs[index];

                curr[r] = x * q[r] + cht.query(index);

                if (i > 1 && r < n - 1) {
                    cht.add(new Line(-q[r], prev[r]));
                }
            }

            answer = Math.min(answer, curr[n - 1]);

            prev = curr;
        }

        return answer;
    }
}
