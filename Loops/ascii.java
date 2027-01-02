/* Q: Print all lowercase alphabets from a to z along with their
   ASCII values using a loop.
   Example: Output: a 97, b 98, ... z 122 */

package Loops;

public class ascii {

 public static void main(String[] args) {
        for(char ch ='a'; ch<='z'; ch++){
            System.out.println(ch + " " +(ch+0));
        }
    }
}
