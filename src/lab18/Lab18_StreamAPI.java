package lab18;

import java.util.*;
import java.util.stream.*;

public class Lab18_StreamAPI {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 12, 8, 12, 3, 20, 15, 8, 1, 10);
        System.out.println("Original list: " + nums);

        // filter - keep even numbers
        System.out.println("filter (even)    : " + nums.stream().filter(n -> n % 2 == 0).collect(Collectors.toList()));

        // map - square each number
        System.out.println("map (square)     : " + nums.stream().map(n -> n * n).collect(Collectors.toList()));

        // sorted
        System.out.println("sorted           : " + nums.stream().sorted().collect(Collectors.toList()));

        // distinct
        System.out.println("distinct         : " + nums.stream().distinct().collect(Collectors.toList()));

        // limit and skip
        System.out.println("limit(3)         : " + nums.stream().limit(3).collect(Collectors.toList()));
        System.out.println("skip(7)          : " + nums.stream().skip(7).collect(Collectors.toList()));

        // count
        System.out.println("count            : " + nums.stream().count());

        // min and max
        System.out.println("min              : " + nums.stream().min(Integer::compare).get());
        System.out.println("max              : " + nums.stream().max(Integer::compare).get());

        // findFirst
        System.out.println("findFirst (>10)  : " + nums.stream().filter(n -> n > 10).findFirst().get());

        // anyMatch
        System.out.println("anyMatch (>19)   : " + nums.stream().anyMatch(n -> n > 19));

        // reduce - sum of all numbers
        System.out.println("reduce (sum)     : " + nums.stream().reduce(0, (a, b) -> a + b));

        // Comparison with a conventional loop: sum of even numbers
        int sumLoop = 0;
        for (int n : nums) {
            if (n % 2 == 0) sumLoop += n;
        }
        int sumStream = nums.stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();
        System.out.println("\nSum of even numbers using loop   : " + sumLoop);
        System.out.println("Sum of even numbers using stream : " + sumStream);
    }
}
