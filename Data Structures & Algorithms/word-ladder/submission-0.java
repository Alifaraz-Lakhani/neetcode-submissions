class Solution {
    public int ladderLength(String beginWord, String endWord,
                            List<String> wordList) {

        Set<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) return 0;

        Deque<String> q = new ArrayDeque<>();
        q.offerLast(beginWord);
        words.remove(beginWord);

        int level = 1;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                String curr = q.pollFirst();

                if (curr.equals(endWord)) return level;

                char[] chars = curr.toCharArray();

                for (int k = 0; k < chars.length; k++) {
                    char original = chars[k];

                    for (char j = 'a'; j <= 'z'; j++) {
                        if (j == original) continue;

                        chars[k] = j;
                        String candidate = new String(chars);

                        if (words.remove(candidate)) {
                            q.offerLast(candidate);
                        }
                    }

                    chars[k] = original;
                }
            }

            level++;
        }

        return 0;
    }
}