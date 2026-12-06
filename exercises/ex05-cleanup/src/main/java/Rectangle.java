public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width,double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle in place.
     * @param factor the scaling factor
     */
    public void scale(double factor) {
        this.width *= factor;
        this.height *= factor;
    }

    public boolean isLargerThan(Rectangle other) {
        return this.area() > other.area();
    }
}
