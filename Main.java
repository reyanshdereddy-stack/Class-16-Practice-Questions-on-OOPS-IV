interface Shape {
    double getArea();
}
public class Rectangle implements Shape {
    private double width;
    private double length;
    public Rectangle(double width, double length){
        this.width = width;
        this.length = length;
    }
    @Override
    public double getArea(){
        return width * length;
    }
}
public class Circle implements Shape {
    private double radius;
    public Circle(double radius){
        this.radius = radius;
    }
    @Override
    public double getArea(){
        return Math.PI * radius * radius;
    }
}
public class AreaCalculator {
public double sumAreas(Shape[] shapes){
    public double sumTotal = 0;
}
for(Shape shape : shapes){
    sumTotal += shape.getArea();
}

}
public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle(2,4);
        shapes[1] = new Circle(3);
        AreaCalculator ac = new AreaCalculator();
        double TotalArea = ac.sumAreas(shapes);
        System.out.println(TotalArea);
    }
}


