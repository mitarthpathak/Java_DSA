package study;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPI {
    //this is the basic example of how to use the streamAPI
    List<Integer> list1 = List.of(1,2,3,4,5,6,7);
    List<Integer> result = list1.stream()
            .filter(n -> n%2==0)
            .map(n -> n*n)
            .collect(Collectors.toList());
    //here just because we wanted to filter something from a big list we sorted it using the filter and then mapped
    //it in the result file

}
