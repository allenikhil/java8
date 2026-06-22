package com.java8.classes;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Java8CodeForSortArrayofCityNames {

	public static void main(String[] args) {
		String[] cities = { "Hyderabad", "Mumbai", "Delhi", "Chennai", "Bangalore","Hyderabad" };

		// Ascending Order
		List<String> sortedCities = Arrays.stream(cities).sorted().collect(Collectors.toList());

		System.out.println(sortedCities);

		// Descending Order
		List<String> sortedDesc = Arrays.stream(cities).sorted(Comparator.reverseOrder()).collect(Collectors.toList());

		System.out.println(sortedDesc);

		// Case‑Insensitive Sorting
		List<String> sortedIgnoreCase = Arrays.stream(cities).sorted(String.CASE_INSENSITIVE_ORDER)
				.collect(Collectors.toList());

		System.out.println(sortedIgnoreCase);

		// Remove duplicates + Sort

		List<String> uniqueSorted = Arrays.stream(cities).distinct().sorted().collect(Collectors.toList());

		System.out.println(uniqueSorted);

	}
}
