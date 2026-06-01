import java.util.*;

public class UberSurgeSegmentTree {

    static class SegTreeLazy {

        long[] tree;
        long[] lazy;
        int n;

        SegTreeLazy(int n) {
            this.n = n;
            tree = new long[4 * n];
            lazy = new long[4 * n];
        }

        void pushDown(int node) {

            if (lazy[node] != 0) {

                tree[2 * node] += lazy[node];
                lazy[2 * node] += lazy[node];

                tree[2 * node + 1] += lazy[node];
                lazy[2 * node + 1] += lazy[node];

                lazy[node] = 0;
            }
        }

        // Range Add Update
        void updateRange(int node,
                         int lo,
                         int hi,
                         int l,
                         int r,
                         long delta) {

            // No Overlap
            if (r < lo || hi < l) {
                return;
            }

            // Full Overlap
            if (l <= lo && hi <= r) {
                tree[node] += delta;
                lazy[node] += delta;
                return;
            }

            // Partial Overlap
            pushDown(node);

            int mid = (lo + hi) / 2;

            updateRange(2 * node,
                    lo,
                    mid,
                    l,
                    r,
                    delta);

            updateRange(2 * node + 1,
                    mid + 1,
                    hi,
                    l,
                    r,
                    delta);

            tree[node] = Math.max(
                    tree[2 * node],
                    tree[2 * node + 1]);
        }

        // Range Maximum Query
        long queryMax(int node,
                      int lo,
                      int hi,
                      int l,
                      int r) {

            if (r < lo || hi < l)
                return Long.MIN_VALUE;

            if (l <= lo && hi <= r)
                return tree[node];

            pushDown(node);

            int mid = (lo + hi) / 2;

            long left =
                    queryMax(2 * node,
                            lo,
                            mid,
                            l,
                            r);

            long right =
                    queryMax(2 * node + 1,
                            mid + 1,
                            hi,
                            l,
                            r);

            return Math.max(left, right);
        }

        void printArray() {

            System.out.println("\nZone Multipliers:");

            for (int i = 0; i < n; i++) {

                long value =
                        queryMax(1, 0, n - 1, i, i);

                System.out.print(value + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int n = 16;

        SegTreeLazy st = new SegTreeLazy(n);

        // Initial multiplier = 1.0
        st.updateRange(1, 0, n - 1, 0, 15, 1);

        System.out.println("Initial State");
        st.printArray();

        // Operation 1
        System.out.println("\nUpdate [3,9] += 5");
        st.updateRange(1, 0, n - 1, 3, 9, 5);
        st.printArray();

        // Operation 2
        System.out.println("\nUpdate [7,14] += 3");
        st.updateRange(1, 0, n - 1, 7, 14, 3);
        st.printArray();

        // Query 1
        long ans1 =
                st.queryMax(1, 0, n - 1, 0, 15);

        System.out.println(
                "\nQuery Max [0,15] = " + ans1);

        // Operation 4
        System.out.println("\nUpdate [2,6] += 7");
        st.updateRange(1, 0, n - 1, 2, 6, 7);
        st.printArray();

        // Query 2
        long ans2 =
                st.queryMax(1, 0, n - 1, 4, 10);

        System.out.println(
                "\nQuery Max [4,10] = " + ans2);
    }
}