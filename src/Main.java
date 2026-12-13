public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("Oq", "Cobalt", 13500.0, true);
        Car car2 = new Car("Qora", "Tracker", 21000.0, false);
        System.out.println(car1.getInfo());
        System.out.println(car2.getInfo());

        System.out.println();

        RightTriangle triangle = new RightTriangle(3.0, 4.0, 5.0);
        System.out.println("Perimetr (double): " + triangle.calculatePerimeter(3.0, 4.0, 5.0));
        System.out.println("Yuza (double): " + triangle.calculateArea(3.0, 4.0));

        System.out.println("Perimetr (int): " + triangle.calculatePerimeter(6, 8, 10));
        System.out.println("Yuza (int): " + triangle.calculateArea(6, 8));

        System.out.println("Perimetr (float): " + triangle.calculatePerimeter(3.0f, 4.0f, 5.0f));
        System.out.println("Yuza (float): " + triangle.calculateArea(3.0f, 4.0f));

        System.out.println("Perimetr (long): " + triangle.calculatePerimeter(6L, 8L, 10L));
        System.out.println("Yuza (long): " + triangle.calculateArea(6L, 8L));

        System.out.println();

        Point point = new Point(2.5, -4.0, 10.2);
        System.out.println(point);
    }
}