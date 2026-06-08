public class Circle extends Shape {
    private double radius;
    private final double pi =3.14;
    public Circle(double radius){
        this.radius = radius;
    }
    @Override
    public double area(){
        return radius*radius*pi;
    }
}
