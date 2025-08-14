package com.dev.stringreferencedatatype;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemoveDuplicates {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read sentence
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        // Split sentence into words
        String[] words = sentence.split("\\s+");

        LinkedHashSet<String> uniqueWords = new LinkedHashSet<>();

        for (String word : words) {
            uniqueWords.add(word.toLowerCase()); // ignore case
        }

        // Print result
        System.out.println("Sentence after removing duplicates:");
        for (String w : uniqueWords) {
            System.out.print(w + " ");
        }

        sc.close();
    }
}
