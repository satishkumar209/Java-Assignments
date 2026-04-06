import java.util.*;

class SumofEven{
 public static void main(String[] args){
 List<Integer> numbers= Arrays.asList(1,2,3,4,5,6,8);

 Integer sumEven = numbers.stream()
	.reduce(0,(sum, num)->
	   {
		if(num%2==0){
		sum+= num;
		}

		return sum;
	   
	   });

 	System.out.println(sumEven);
 }
}