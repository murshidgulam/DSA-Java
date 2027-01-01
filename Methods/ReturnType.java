/* Q: Write a method with int return type that prints a message and
   returns a value, then use the returned value in main.
   Example: murshid() returns 5 -> Output: My name is Murshid, then 10 */

package Methods;

public class ReturnType {

    public static int murshid(){
        System.out.println("My name is Murshid");
        return 5;
    }
    public static void main(String[] args) {
        int x = murshid();
        System.out.println(5+x);
    }

}
