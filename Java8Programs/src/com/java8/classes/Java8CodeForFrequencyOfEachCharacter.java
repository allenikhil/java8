package com.java8.classes;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8CodeForFrequencyOfEachCharacter {

	public static void main(String[] args) 
    {
        String inputString = "Java Concept Of The Day";
         
        Map<Character, Long> charCountMap = 
                    inputString.chars()
                                .mapToObj(c -> (char) c)
                                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
         
        System.out.println(charCountMap);
        

        int[] arr = {5, 2, 6, 3, 1, 4, 9,2,4,9};

               Map<Integer, Long> freqMap = Arrays.stream(arr)
                       .boxed()
                       .collect(Collectors.groupingBy(i->i, Collectors.counting()));

               freqMap.forEach((key, value) ->
                       System.out.println(key + " -> " + value));

    }
}
