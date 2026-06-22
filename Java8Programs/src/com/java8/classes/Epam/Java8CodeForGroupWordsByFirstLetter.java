package com.java8.classes.Epam;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Java8CodeForGroupWordsByFirstLetter {

	public static void main(String[] args) 
    {
	
		List<String> words= Arrays.asList("Apple","Ant","Ball","cat","dog");
		
		Map<Character, List<String>> gropOfWords= 
				words.stream()
				.collect(Collectors.groupingBy(
						word -> Character.toUpperCase(word.charAt(0))
				));
				
		System.out.println(gropOfWords);
		
		
    }
}
