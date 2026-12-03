class Solution {
    public int trap(int[] arr) 
    {
         int n = arr.length;

        if (n == 0) {
            return 0;
        }

        ArrayList<Integer> Lmax = new ArrayList<>();
        ArrayList<Integer> Rmax = new ArrayList<>();

        // Initialize Lmax and Rmax with n elements
        for (int i = 0; i < n; i++) {
            Lmax.add(0);
            Rmax.add(0);
        }

        // Left maximum
        Lmax.set(0, arr[0]);

        for (int i = 1; i < n; i++) {
            Lmax.set(i, Math.max(Lmax.get(i - 1), arr[i]));
        }

        // Right maximum
        Rmax.set(n - 1, arr[n - 1]);

        for (int i = n - 2; i >= 0; i--) {
            Rmax.set(i, Math.max(Rmax.get(i + 1), arr[i]));
        }

        // Calculate trapped water
        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans += Math.min(Lmax.get(i), Rmax.get(i)) - arr[i];
        }

        return ans;
    }
}