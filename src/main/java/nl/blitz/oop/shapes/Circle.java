package nl.blitz.oop.shapes;

/**
 * Represents a circle shape.
 * Students must implement validation, area(), and perimeter().
 */
public class Circle extends Shape {
    
    private final double radius;
    
    /**
     * Creates a new Circle with the given radius.
     * @param radius the radius of the circle (must be positive)
     * @throws IllegalArgumentException if radius is not positive
     */
    public Circle(double radius) {
        // TODO: Student implements validation here
        // Validate that radius > 0, throw IllegalArgumentException if not
        this.radius = radius;

        if (radius < 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
    }
    
    /**
     * Calculates the area of this circle.
     * @return the area of the circle
     */
    @Override
    public double area() {
        return Math.pow(Math.PI, radius);
    }
    
    /**
     * Calculates the perimeter (circumference) of this circle.
     * @return the perimeter of the circle
     */
    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

