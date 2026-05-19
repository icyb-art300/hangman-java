package org.example;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;


public class WordProvider {
    private final List<String> list;

    public WordProvider() {
           // list = getClass().getClassLoader().getResourceAsStream("1000_russian_nouns.txt");
            InputStream input =
                    getClass().getClassLoader().getResourceAsStream("1000_russian_nouns.txt");
            if (input == null) {
                System.out.println("Файл не найден");
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));

            list = reader.lines().toList();
    }

    public String getRandomWord(){
        Random rand = new Random();
        return list.get(rand.nextInt(list.size()));
    }
}
