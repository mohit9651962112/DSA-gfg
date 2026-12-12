class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();

        // Handle single vertex
        if (n == 1) {
            ans.add(0);
            return ans;
        }

        int[] degree = new int[n];
        Queue<Integer> q = new LinkedList<>();

        // Calculate degree and store leaf nodes
        for (int i = 0; i < n; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                q.offer(i);
            }
        }

        int remaining = n;

        // Remove leaves layer by layer
        while (remaining > 2) {
            int size = q.size();
            remaining -= size;

            for (int i = 0; i < size; i++) {
                int node = q.poll();

                for (int nbr : adj.get(node)) {
                    degree[nbr]--;

                    // Add newly formed leaf nodes
                    if (degree[nbr] == 1) {
                        q.offer(nbr);
                    }
                }
            }
        }

        // Remaining nodes are minimum height roots
        ans.addAll(q);

        return ans;
    }
}