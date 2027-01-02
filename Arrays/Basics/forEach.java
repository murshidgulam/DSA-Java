/* Q: Print all elements of an array using a for-each loop.
   Example: arr = {3, 7, 5, 9, 1} -> Output: 3 7 5 9 1 */

package Arrays.Basics;

public class forEach {
    public static void main(String[] args) {
        int[] arr = {3,7,5,9,1};
        for(int ele : arr){
            System.out.print(ele+ " ");
        }
    }

}
