package com.java8.classes.Epam;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Java8CodeForValidIntegers {

	public static void main(String[] args) 
    {
	
		List<String> words= Arrays.asList("12Apple","Ant-09","Ball","18","cat","dog","32");
		
		List<Integer> validateInteger=words.stream()
				.filter(s-> s.matches("-?\\d+"))
				.map(Integer::parseInt)
				.collect(Collectors.toList());
				
		System.out.println(validateInteger);
		
		
    }
}
