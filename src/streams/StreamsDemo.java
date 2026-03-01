package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsDemo {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		Stream<Integer> pstream = numbers.parallelStream();
		
		pstream.forEach(n -> System.out.println(n + " processed by " + Thread.currentThread().getName()));
		
		
	Stream<Integer> stream = numbers.stream().filter(n -> n % 2 == 0);

	
	List<Integer> squareNumbers = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
	
	
	System.out.println(squareNumbers);





	}

}
