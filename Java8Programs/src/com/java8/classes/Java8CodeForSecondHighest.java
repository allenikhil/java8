package com.java8.classes;


import java.util.*;

public class Java8CodeForSecondHighest {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 4, 45, 99, 99);

        // Remove duplicates and sort in descending order
        TreeSet<Integer> uniqueNumbers = new TreeSet<>(numbers);
        System.out.println("uniqueNumbers: " + uniqueNumbers);
        

        // Get second highest -- one way
        Integer secondHighest = uniqueNumbers.lower(uniqueNumbers.last());
        System.out.println("First way - Second Highest: " + secondHighest);

        // second way
        List<Integer> sortedList = new ArrayList<>(uniqueNumbers);
        System.out.println("sortedList: " + sortedList);
        
        int secondHighest1 = sortedList.get(sortedList.size() - 2);
        System.out.println("Second way - Second Highest: " + secondHighest1);
        
        //third way
        
        int secondHighest2 = numbers.stream()
        		.distinct()
        		.sorted(Comparator.reverseOrder())
        		.skip(1)
        		.findFirst()
        		.orElseThrow(() -> new IllegalArgumentException("Need at least two distinct numbers"));
        
        System.out.println("Third way - Second Highest: " + secondHighest2);
        
        //fourth way
        
        Optional<Integer> secondHighest3 = numbers.stream()
        		.distinct()
        		.sorted(Comparator.reverseOrder())
        		.skip(1)
        		.findFirst();
        
        System.out.println("fourth way - Second Highest: " + secondHighest3);
        findManualWay(numbers);
    }
    
    public static void findManualWay(List<Integer> numbers)
    {

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int num : numbers) {
            if (num > highest) {
                secondHighest = highest;
                highest = num;
            } else if (num > secondHighest && num != highest) {
                secondHighest = num;
            }
        }

        System.out.println("FindManualWay - Second Highest: " + secondHighest);
 

    }
}
