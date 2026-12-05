package leetcode;

import java.util.*;

public class FizzBuzz {
    public static void main(String[] args){

        int n=4;
        int length = n;
        int count = 0;
        List<Integer> nums = new ArrayList<>(n);
        List<String> ans = new ArrayList<>(n);
        for (int i=0; i < n; i++){
            if ( i%3==0 && i%5==0){
                ans.set(i,"FizzBuzz");
            }
            else if ( i%3==0){
                ans.set(i,"Fizz");
            }
            else if ( i%5==0){
                ans.set(i,"Buzz");
            }
            else {
                ans.set(i,i);
            }
        }
    }
}
