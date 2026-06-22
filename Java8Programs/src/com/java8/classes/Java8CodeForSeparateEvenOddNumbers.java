package com.java8.classes;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class Java8CodeForSeparateEvenOddNumbers {

	public static void main(String[] args) {
		List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);

		Map<Boolean, List<Integer>> oddEvenNumbersMap = listOfIntegers.stream()
				.collect(Collectors.partitioningBy(i -> i % 2 == 0));

		Set<Entry<Boolean, List<Integer>>> entrySet = oddEvenNumbersMap.entrySet();

		// one way of printing
		System.out.println("--------------");
		System.out.println("Even Numbers");
		List<Integer> elist = oddEvenNumbersMap.get(true);
		for (int i : elist) {
			System.out.println(i);
		}
		System.out.println("--------------");
		System.out.println("Odd Numbers");
		List<Integer> olist = oddEvenNumbersMap.get(false);
		for (int i : olist) {
			System.out.println(i);
		}

		// second way of printing
		for (Entry<Boolean, List<Integer>> entry : entrySet) {
			System.out.println("--------------");
			if (entry.getKey()) {
				System.out.println("Even Numbers Using EntrySet");
			} else {
				System.out.println("Odd Numbers Using EntrySet");
			}
			System.out.println("--------------");
			List<Integer> list = entry.getValue();
			for (int i : list) {
				System.out.println(i);
			}
		}
	}
}
