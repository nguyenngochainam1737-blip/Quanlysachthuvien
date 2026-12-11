package bttuan10;

public class btap {
    public static void main(String[] args) {
        shape s1 = new Rectangle("red", 5, 4);
        shape s2 = new triangle("blue", 6, 3);
        System.out.println(s1);
        System.out.println("Area: " + s1.getArea());
        System.out.println(s2);
        System.out.println("Area: " + s2.getArea());
    }
}