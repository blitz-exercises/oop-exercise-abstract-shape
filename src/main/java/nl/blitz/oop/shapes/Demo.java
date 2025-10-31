package nl.blitz.oop.shapes;

import java.util.ArrayList;
import java.util.List;

/**
 * Demo class for demonstrating polymorphism with shapes.
 * Students must implement the logic to create shapes and compute totals.
 * 
 * TODO: Students will:
 * 1) Create a List<Shape> containing multiple Circle and Rectangle instances
 * 2) Iterate through the list and compute total area using polymorphism
 * 3) Iterate through the list and compute total perimeter using polymorphism
 * 4) Use polymorphism - do NOT use instanceof checks
 * 5) (Optional) Print the results once implementations are complete
 */
public class Demo {
    
    /**
     * Main method placeholder.
     * Students will implement the logic here once Circle and Rectangle
     * methods are complete.
     */
    public static void main(String[] args) {
        // Create a List<Shape> with multiple shapes
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5.0));
        shapes.add(new Rectangle(3.0, 4.0));
        shapes.add(new Circle(2.0));
        shapes.add(new Rectangle(6.0, 7.0));
        
        // MISTAKE: Using instanceof checks instead of polymorphism (violates no instanceof rule)
        double totalArea = 0.0;
        double totalPerimeter = 0.0;
        
        for (Shape shape : shapes) {
            if (shape instanceof Circle) {
                Circle circle = (Circle) shape;
                totalArea += circle.area();
                totalPerimeter += circle.perimeter();
            } else if (shape instanceof Rectangle) {
                Rectangle rectangle = (Rectangle) shape;
                totalArea += rectangle.area();
                totalPerimeter += rectangle.perimeter();
            }
        }
        
        // Print results
        System.out.println("Total area: " + totalArea);
        System.out.println("Total perimeter: " + totalPerimeter);
    }
}

