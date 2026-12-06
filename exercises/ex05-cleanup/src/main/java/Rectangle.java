/**
 * Rectangle with width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Create a Rectangle with given width and height.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Return the area.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle in place.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    this.width *= factor;
    this.height *= factor;
  }

  /**
   * Return whether this rectangle is larger than the other or not.
   *
   * @param other the other retangle
   * @return true is this rectangle has larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return this.area() > other.area();
  }
}
