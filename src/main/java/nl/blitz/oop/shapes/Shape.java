package nl.blitz.oop.shapes;

/**
 * Abstract base class representing a geometric shape.
 * Students must implement concrete subclasses that provide
 * implementations for area() and perimeter().
 */
public abstract class Shape {
    
    /**
     * Calculates the area of this shape.
     * @return the area of the shape
     */
    public abstract double area();
    
    /**
     * Calculates the perimeter of this shape.
     * @return the perimeter of the shape
     */
    public abstract double perimeter();
    
    /**
     * Provides a simple description of the shape.
     * TODO: Students may optionally implement this method
     * to provide meaningful descriptions.
     */
    public String describe() {
        throw new UnsupportedOperationException("TODO");
    }
}

