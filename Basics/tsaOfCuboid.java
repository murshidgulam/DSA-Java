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
