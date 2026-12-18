import java.util.*;

public class Reverse_array{


    public static void reverse(int numbers[]) {

        int start=0,end=numbers.length-1;

        while(start<end) {
            int temp = numbers[end];
            numbers[end] = numbers[start];
            numbers[start] = temp;

            start++;
            end--;
        }

    }


public static void main(String[] args) {

    int numbers[]= {12,13,34,45,89};
    reverse(numbers);

    for(int i =0;i <numbers.length ; i++) {
        System.out.print(numbers[i]+" ");

    }

    System.out.println();
    

}
}