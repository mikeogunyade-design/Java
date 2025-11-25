public class Rectangle extends Shape{
    private float width;
    private float height;

    public Rectangle(float w, float h) {
        this.width = w;
        this.height = h;
    }

    @Override
    public float calculateArea() {
        float area = this.width * this.height;
        return area;
    }

    @Override
    public void draw() {
       System.out.println("Drawing Rectangle with width= " + this.width + " height= " + this.height);
    }

    @Override
    public float calculatePerimeter() {
         float perimeter = 2 * (this.width + this.height);
         return perimeter;
    }
}
