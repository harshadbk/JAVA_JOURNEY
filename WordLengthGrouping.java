import java.util.*;

public class WordLengthGrouping {

    public static Map<Integer, List<String>> groupWordsByLength(List<String> words) {
        Map<Integer, List<String>> groupedWords = new HashMap<>();

        for (String word : words) {
            int length = word.length();
            if (!groupedWords.containsKey(length)) {
                groupedWords.put(length, new ArrayList<>());
            }
            groupedWords.get(length).add(word);
        }

        return groupedWords;
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList("ambati", "bairstow", "chehel", "djbravo", "eoin morgan", "finn allen");
        Map<Integer, List<String>> wordGroups = groupWordsByLength(words);

        for (Map.Entry<Integer, List<String>> entry : wordGroups.entrySet()) {
            System.out.println("Words with length " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
