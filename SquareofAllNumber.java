// 11. Product of squares of all numbers

import java.util.*;

public class SquareofAllNumber{
 
 public static void main(String[] args){
  List<Integer> li = Arrays.asList(2, 4, 6);
   int ans = li.stream()
	.map(x-> x*x).reduce(1,(a,b)-> a*b);

	System.out.println(ans);
}

}