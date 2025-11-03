package nl.blitz.oop.shapes;

/**
 * Represents a rectangle shape.
 * Students must implement validation, area(), and perimeter().
 */
public class Rectangle extends Shape {
    
    private final double width;
    private final double height;
    
    /**
     * Creates a new Rectangle with the given width and height.
     * @param width the width of the rectangle (must be positive)
     * @param height the height of the rectangle (must be positive)
     * @throws IllegalArgumentException if width or height is not positive
     */
    public Rectangle(double width, double height) {
        // TODO: Student implements validation here
        // Validate that width > 0 and height > 0, throw IllegalArgumentException if not
        this.width = width;
        this.height = height;

        if (width < 0 || height < 0) {
            throw new IllegalArgumentException("width/height must be positive");
        }
    }
    
    /**
     * Calculates the area of this rectangle.
     * @return the area of the rectangle
     */
    @Override
    public double area() {
        return width * height;
    }
    
    /**
     * Calculates the perimeter of this rectangle.
     * @return the perimeter of the rectangle
     */
    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
}

