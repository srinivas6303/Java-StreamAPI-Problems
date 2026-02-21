package Problems;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Move All Zeros to End (Maintain Order)
//
//Input:
//        [1, 0, -3, 0, 5, -2, 0, 8, 0, -1]
//Output:
//        [1, -3, 5, -2, 8, -1, 0, 0, 0, 0]

public class Problem47 {
    public static void main(String[] args) {
        List<Integer> list=List.of(1, 0, -3, 0, 5, -2, 0, 8, 0, -1);

        List<Integer> ans= Stream.concat(
                list.stream().filter(n->n!=0),
                list.stream().filter(n->n==0)
        ).collect(Collectors.toList());

        System.out.println(ans);
    }
}
