public class RightTriangle {
    private double sideA;
    private double sideB;
    private double hypotenuse;

    public RightTriangle() {
    }

    public RightTriangle(double sideA, double sideB, double hypotenuse) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.hypotenuse = hypotenuse;
    }

    public double getSideA() {
        return sideA;
    }

    public void setSideA(double sideA) {
        this.sideA = sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public void setSideB(double sideB) {
        this.sideB = sideB;
    }

    public double getHypotenuse() {
        return hypotenuse;
    }

    public void setHypotenuse(double hypotenuse) {
        this.hypotenuse = hypotenuse;
    }

    // Yuza (Area) - int, double, float, long uchun overloaded metodlar
    public int calculateArea(int a, int b) {
        return (a * b) / 2;
    }

    public double calculateArea(double a, double b) {
        return (a * b) / 2.0;
    }

    public float calculateArea(float a, float b) {
        return (a * b) / 2.0f;
    }

    public long calculateArea(long a, long b) {
        return (a * b) / 2L;
    }

    // Perimetr (Perimeter) - int, double, float, long uchun overloaded metodlar
    public int calculatePerimeter(int a, int b, int c) {
        return a + b + c;
    }

    public double calculatePerimeter(double a, double b, double c) {
        return a + b + c;
    }

    public float calculatePerimeter(float a, float b, float c) {
        return a + b + c;
    }

    public long calculatePerimeter(long a, long b, long c) {
        return a + b + c;
    }
}