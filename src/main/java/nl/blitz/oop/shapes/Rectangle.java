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
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        this.width = width;
        this.height = height;
    }
    
    /**
     * Calculates the area of this rectangle.
     * @return the area of the rectangle
     */
    @Override
    public double area() {
        throw new UnsupportedOperationException("TODO");
    }
    
    /**
     * Calculates the perimeter of this rectangle.
     * @return the perimeter of the rectangle
     */
    @Override
    public double perimeter() {
        throw new UnsupportedOperationException("TODO");
    }
}

