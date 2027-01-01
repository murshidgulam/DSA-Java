/* Q: Find the total surface area of a cuboid with length 2, breadth 3
   and height 4 using TSA = 2(lb + bh + lh).
   Example: l = 2, b = 3, h = 4 -> Output: TSA of cuboid = 52.0 */

package Basics;

public class tsaOfCuboid {
public static void main(String[] args) {
    double length = 2;
    double breadth = 3;
    double height = 4;

    double tsa = 2 *(length*breadth + breadth*height + length*height);
    System.out.println("TSA of cuboid = " + tsa);
}
}
