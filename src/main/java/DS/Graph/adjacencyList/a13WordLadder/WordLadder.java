package DS.Graph.adjacencyList.a13WordLadder;

import java.util.*;

public class WordLadder {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) return 0;          // endWord must be in the list

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        words.remove(beginWord);
        int steps = 1;                                   // counts words, so the start word is 1

        while (!queue.isEmpty()) {
            int size = queue.size();                     // everything in the queue is one level
            for (int k = 0; k < size; k++) {
                String word = queue.poll();
                if (word.equals(endWord)) return steps;

                char[] chars = word.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[i] = c;
                        String next = new String(chars);
                        if (words.remove(next)) {        // in the list and not seen yet
                            queue.offer(next);
                        }
                    }
                    chars[i] = original;                 // undo before changing the next position
                }
            }
            steps++;
        }
        return 0;                                        // endWord was never reached
    }
}