package com.java8.classes.Epam;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class Java8CodeForSecondHighestLengthWord {

	public static void main(String[] args) 
    {
	
		String sentence = "Java SpringBoot Microservices Kafka AWS Lambda abcbefghik";

		//this logic is for string
        Optional<String> secondLongest = Arrays.stream(sentence.split("\\s+"))
                .distinct()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .skip(1)
                .findFirst();

        secondLongest.ifPresent(System.out::println);
        

        //this logic is for length
        Optional<Integer> secondHighestLength = Arrays.stream(sentence.split("\\s+"))
                .map(String::length)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        secondHighestLength.ifPresent(System.out::println);
        
    }
}
