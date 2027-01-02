/* Q: Given a non-negative number represented as an array of digits
   (most significant digit first), add 1 to the number.
   Example: arr = [5, 6, 7, 8] -> Output: 5 6 7 9
   Example: arr = [9, 9, 9] -> Output: 1 0 0 0 */

package Arrays.Basics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class AddingOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No. of Element of Array :- ");
        int num = sc.nextInt();
        int[] arr = new int[num];

        System.out.print("Enter the elements of array(+ve Integers only) :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int carry = 1; // Initialize carry as 1 since we are adding 1
       
        ArrayList<Integer> arrNew = new ArrayList<>();
        for(int i = (arr.length-1); i>=0; i--){
            if(arr[i]+carry>9){
                arrNew.add(0);
                carry=1;
            }
            else{
                arrNew.add(arr[i]+carry);
                carry=0;
            }
          
        }
        if(carry!=0)
            arrNew.add(carry);

        Collections.reverse(arrNew);
        System.out.print(arrNew);
    } 
}