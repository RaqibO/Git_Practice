package com.example.demo;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.stream.Stream;

public class StreamDemo {

	public static void main(String[] args) {
		Stream<String> pipeline = Stream.of("A", "B", "C")
		        .filter(s -> {
		            System.out.println("Filtering: " + s);
		            return true;
		        });

		System.out.println("Pipeline created!"); 
		// Output so far: ONLY "Pipeline created!" — filter hasn't run at all!

		pipeline.count(); // Terminal op triggers execution NOW
		
		
		Map<Integer,String> ht = new HashMap<>();
		
		//added new comment
	}

}
