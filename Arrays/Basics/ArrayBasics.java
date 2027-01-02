/* Q: Declare an array, access an element by its index, update it,
   and create another array of size 4 using new.
   Example: x = {1, 2, 3, 4, 5, 6} -> prints 1, then after x[0] = 10 prints 10 */

package Arrays.Basics;

public class ArrayBasics {
    public static void main(String[] args) {
        int[] x = {1,2,3,4,5,6};
        // Indexing start from 0
        System.out.println(x[0]); // Accessing the value of an index

        //Updating the value of an index - Mutable
        x[0] = 10;
        System.out.println(x[0] );  

        int[] arr = new int[4]; // Array of size 4 | index- 0 to 3
        arr[0] = 9;
        arr[1] = 6;
        arr[2] = 4;
        arr[3] = 8; 
    }
}
