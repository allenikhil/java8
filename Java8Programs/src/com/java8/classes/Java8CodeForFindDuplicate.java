package com.java8.classes;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Java8CodeForFindDuplicate {

	public static void main(String[] args) 
    {
		List<Integer> list = Arrays.asList(1,2,3,2,4,3,5);

		Set<Integer> duplicates =
		    list.stream()
		        .filter(e -> Collections.frequency(list, e) > 1)
		        .collect(Collectors.toSet());

		System.out.println(duplicates);
    }
}
