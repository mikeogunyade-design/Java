public class Circle extends Shape{
    private float radius;
    public Circle(float r){
        this.radius = r;
    }

    @Override
    public float calculateArea() {
        float area = (float)Math.PI * this.radius * this.radius;
        return area;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle with radius=" + this.radius);
    }

    @Override
    public float calculatePerimeter() {
       float perimeter = (float) (2 * Math.PI * radius);
        return perimeter;
    }
}
