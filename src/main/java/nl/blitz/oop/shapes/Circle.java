package nl.blitz.oop.shapes;

/**
 * Represents a circle shape.
 * Students must implement validation, area(), and perimeter().
 */
public class Circle extends Shape {
    
    // MISTAKE: Field should be private but is public (violates encapsulation rule)
    public final double radius;
    
    /**
     * Creates a new Circle with the given radius.
     * @param radius the radius of the circle (must be positive)
     * @throws IllegalArgumentException if radius is not positive
     */
    public Circle(double radius) {
        // Validate that radius > 0, throw IllegalArgumentException if not
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.radius = radius;
    }
    
    /**
     * Calculates the area of this circle.
     * @return the area of the circle
     */
    @Override
    public double area() {
        return Math.PI * radius * radius;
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

