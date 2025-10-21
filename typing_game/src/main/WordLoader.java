package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
import java.util.stream.Collectors;

public class WordLoader {
	private List<String> words;
	
	public WordLoader(String filePath) {
		words = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                words.add(line.trim());
            }
        }catch (Exception e) {
        	e.printStackTrace();
        }
	}
	
	public String getWordByDifficulty(int level) {
	    int minLen = Math.min(3 + level, 10);
	    List<String> filtered = words.stream().filter(w -> w.length() >= minLen && w.length() <= minLen + 3).collect(Collectors.toList());

	    Random rand = new Random();
	    return filtered.get(rand.nextInt(filtered.size()));
	}
}
