class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // 1. Find endWord's node index (returns -1 if missing)
        int endIndex = wordList.indexOf(endWord);
        if (endIndex == -1) {
            return 0;
        }

        // Put all words in one list: indices 0..n-1 are wordList, index n is beginWord
        List<String> words = new ArrayList<>(wordList);
        words.add(beginWord);
        int totalNodes = words.size();
        int startIndex = totalNodes - 1;

        // 2. Build adjacency list for words instead of 26 characters
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < totalNodes; i++) {
            adj.add(new ArrayList<>());
        }

        // Connect any two words that differ by exact 1 character
        for (int i = 0; i < totalNodes; i++) {
            for (int j = i + 1; j < totalNodes; j++) {
                if (diffByOne(words.get(i), words.get(j))) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        // 3. Same BFS logic, starting from beginWord's index with distance = 1
        int[] dis = new int[totalNodes];
        Arrays.fill(dis, Integer.MAX_VALUE);
        Queue<Integer> q = new LinkedList<>();
        
        q.add(startIndex);
        dis[startIndex] = 1;

        while (!q.isEmpty()) {
            int node = q.poll();
            int distance = dis[node];

            for (int adjacentNode : adj.get(node)) {
                if (dis[adjacentNode] > distance + 1) {
                    dis[adjacentNode] = distance + 1;
                    q.add(adjacentNode);
                }
            }
        }

        // 4. Return shortest word-sequence length to endWord
        return dis[endIndex] == Integer.MAX_VALUE ? 0 : dis[endIndex];
    }

    private boolean diffByOne(String s1, String s2) {
        int diff = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                diff++;
                if (diff > 1) return false;
            }
        }
        return diff == 1;
    }
}