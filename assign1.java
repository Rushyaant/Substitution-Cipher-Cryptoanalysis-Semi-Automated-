import java.io.*;
import java.nio.file.*;
import java.util.*;

public class assign1 {

    public static void main(String[] args) throws IOException {

        if (args.length != 1) {
            System.out.println("Usage: java assign1 <ciphertext-file>");
            return;
        }

        Path filePath = Paths.get(args[0]);

        long[] letterFreq = new long[26];
        long totalLetters = 0;

        Map<String, Integer> oneLetter = new HashMap<>();
        Map<String, Integer> twoLetter = new HashMap<>();
        Map<String, Integer> threeLetter = new HashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {

            String word;

            while ((word = reader.readLine()) != null) {

                word = word.trim().toUpperCase();
                if (word.isEmpty()) continue;

                for (int i = 0; i < word.length(); i++) {
                    char c = word.charAt(i);
                    if (c >= 'A' && c <= 'Z') {
                        letterFreq[c - 'A']++;
                        totalLetters++;
                    }
                }

                if (word.length() == 1)
                    oneLetter.put(word, oneLetter.getOrDefault(word, 0) + 1);

                if (word.length() == 2)
                    twoLetter.put(word, twoLetter.getOrDefault(word, 0) + 1);

                if (word.length() == 3)
                    threeLetter.put(word, threeLetter.getOrDefault(word, 0) + 1);
            }
        }

        printLetterFrequency(letterFreq, totalLetters);
        printTopWords(oneLetter, 10, "1-letter words");
        printTopWords(twoLetter, 15, "2-letter words");
        printTopWords(threeLetter, 15, "3-letter words");
    }

    private static void printLetterFrequency(long[] freq, long total) {

        System.out.println("\n----Letter Counts----");
        System.out.println("Letter -> Count -> Percentage");

        List<Character> letters = new ArrayList<>();
        for (char c = 'A'; c <= 'Z'; c++)
            letters.add(c);

        letters.sort((a, b) ->
                Long.compare(freq[b - 'A'], freq[a - 'A']));

        for (char c : letters) {
            long count = freq[c - 'A'];
            double percent = (total == 0) ? 0 : (count * 100.0 / total);
            System.out.printf("%c -> %d, in percentage (%.4f%%)%n", c, count, percent);
        }
    }

    private static void printTopWords(Map<String, Integer> map, int limit, String title) {

        System.out.println("\n    Top " + title + "    ");

        map.entrySet()
                .stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .limit(limit)
                .forEach(e ->
                        System.out.println(e.getKey() + " == " + e.getValue()));
    }
}

