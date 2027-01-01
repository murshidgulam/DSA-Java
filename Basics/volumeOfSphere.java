/* Q: Find the volume of a sphere with radius 3 using
   volume = (4/3) * 3.14 * r * r * r.
   Example: radius = 3 -> Output: Volume of Sphere = 113.04 */

package Basics;

public class volumeOfSphere {
 public static void main(String[] args){
    double radius = 3;
    double volume = (4.0/3.0) * 3.14 * radius * radius * radius;
    System.out.println("Volume of Sphere = " + volume);
 }
}
