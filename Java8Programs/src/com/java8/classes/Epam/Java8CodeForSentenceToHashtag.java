package com.java8.classes.Epam;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Java8CodeForSentenceToHashtag {

	public static void main(String[] args) 
    {
	
		String sentence = "java stream api interview questions";

        String hashtag = "#" + Arrays.stream(sentence.trim().split("\\s+"))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                .collect(Collectors.joining());

        System.out.println(hashtag);		
		
    }
}
