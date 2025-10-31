package nl.blitz.oop.shapes;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for the Circle class.
 * Tests cover constructor validation, area calculations, perimeter calculations,
 * edge cases, boundary conditions, and polymorphic behavior.
 */
@DisplayName("Circle Tests")
class CircleTest {

    private static final double DELTA = 1e-10; // Precision for floating-point comparisons

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("should create Circle with valid positive radius")
        void shouldCreateCircleWithValidRadius() {
            assertDoesNotThrow(() -> new Circle(5.0));
        }

        @Test
        @DisplayName("should create Circle with very small positive radius")
        void shouldCreateCircleWithVerySmallRadius() {
            Circle circle = assertDoesNotThrow(() -> new Circle(0.0001));
            assertNotNull(circle);
        }

        @Test
        @DisplayName("should create Circle with very large radius")
        void shouldCreateCircleWithVeryLargeRadius() {
            Circle circle = assertDoesNotThrow(() -> new Circle(1e10));
            assertNotNull(circle);
        }

        @Test
        @DisplayName("should create Circle with Double.MAX_VALUE radius")
        void shouldCreateCircleWithMaxDoubleRadius() {
            Circle circle = assertDoesNotThrow(() -> new Circle(Double.MAX_VALUE));
            assertNotNull(circle);
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when radius is zero")
        void shouldThrowExceptionWhenRadiusIsZero() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Circle(0.0)
            );
            assertEquals("Radius must be positive", exception.getMessage());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when radius is negative")
        void shouldThrowExceptionWhenRadiusIsNegative() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Circle(-5.0)
            );
            assertEquals("Radius must be positive", exception.getMessage());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when radius is very small negative")
        void shouldThrowExceptionWhenRadiusIsVerySmallNegative() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Circle(-0.0001)
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -10.0, -100.0, -0.5, -Double.MIN_VALUE, -1e10})
        @DisplayName("should throw IllegalArgumentException for various negative radii")
        void shouldThrowExceptionForVariousNegativeRadii(double radius) {
            assertThrows(IllegalArgumentException.class, () -> new Circle(radius));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when radius is negative infinity")
        void shouldThrowExceptionWhenRadiusIsNegativeInfinity() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Circle(Double.NEGATIVE_INFINITY)
            );
        }

        @Test
        @DisplayName("should create Circle when radius is positive infinity")
        void shouldCreateCircleWhenRadiusIsPositiveInfinity() {
            // While mathematically questionable, the implementation allows it
            Circle circle = assertDoesNotThrow(() -> new Circle(Double.POSITIVE_INFINITY));
            assertNotNull(circle);
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when radius is NaN")
        void shouldThrowExceptionWhenRadiusIsNaN() {
            // NaN is not positive, so it should throw
            assertThrows(
                IllegalArgumentException.class,
                () -> new Circle(Double.NaN)
            );
        }
    }

    @Nested
    @DisplayName("Area Calculation Tests")
    class AreaTests {

        @Test
        @DisplayName("should calculate correct area for unit circle")
        void shouldCalculateAreaForUnitCircle() {
            Circle circle = new Circle(1.0);
            assertEquals(Math.PI, circle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct area for circle with radius 5")
        void shouldCalculateAreaForRadiusFive() {
            Circle circle = new Circle(5.0);
            double expectedArea = Math.PI * 25.0; // π * r²
            assertEquals(expectedArea, circle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct area for circle with radius 10")
        void shouldCalculateAreaForRadiusTen() {
            Circle circle = new Circle(10.0);
            double expectedArea = Math.PI * 100.0;
            assertEquals(expectedArea, circle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate area for very small circle")
        void shouldCalculateAreaForVerySmallCircle() {
            Circle circle = new Circle(0.001);
            double expectedArea = Math.PI * 0.001 * 0.001;
            assertEquals(expectedArea, circle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate area for very large circle")
        void shouldCalculateAreaForVeryLargeCircle() {
            Circle circle = new Circle(1e6);
            double expectedArea = Math.PI * 1e12;
            assertEquals(expectedArea, circle.area(), expectedArea * 1e-10);
        }

        @Test
        @DisplayName("should calculate area for circle with fractional radius")
        void shouldCalculateAreaForFractionalRadius() {
            Circle circle = new Circle(2.5);
            double expectedArea = Math.PI * 6.25;
            assertEquals(expectedArea, circle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate area for circle with irrational radius")
        void shouldCalculateAreaForIrrationalRadius() {
            Circle circle = new Circle(Math.sqrt(2));
            double expectedArea = Math.PI * 2.0; // π * (√2)²
            assertEquals(expectedArea, circle.area(), DELTA);
        }

        @ParameterizedTest
        @ValueSource(doubles = {1.0, 2.0, 3.0, 5.0, 7.5, 10.0, 100.0})
        @DisplayName("should calculate correct area for various radii")
        void shouldCalculateCorrectAreaForVariousRadii(double radius) {
            Circle circle = new Circle(radius);
            double expectedArea = Math.PI * radius * radius;
            assertEquals(expectedArea, circle.area(), DELTA);
        }

        @Test
        @DisplayName("area should always be positive for valid circles")
        void areaShouldAlwaysBePositive() {
            Circle circle = new Circle(5.0);
            assertTrue(circle.area() > 0);
        }

        @Test
        @DisplayName("area should be deterministic for same radius")
        void areaShouldBeDeterministic() {
            Circle circle1 = new Circle(7.0);
            Circle circle2 = new Circle(7.0);
            assertEquals(circle1.area(), circle2.area(), DELTA);
        }

        @Test
        @DisplayName("area should scale quadratically with radius")
        void areaShouldScaleQuadratically() {
            Circle circle1 = new Circle(2.0);
            Circle circle2 = new Circle(4.0);
            // Doubling radius should quadruple area
            assertEquals(4.0, circle2.area() / circle1.area(), DELTA);
        }
    }

    @Nested
    @DisplayName("Perimeter Calculation Tests")
    class PerimeterTests {

        @Test
        @DisplayName("should calculate correct perimeter for unit circle")
        void shouldCalculatePerimeterForUnitCircle() {
            Circle circle = new Circle(1.0);
            assertEquals(2.0 * Math.PI, circle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct perimeter for circle with radius 5")
        void shouldCalculatePerimeterForRadiusFive() {
            Circle circle = new Circle(5.0);
            double expectedPerimeter = 2.0 * Math.PI * 5.0;
            assertEquals(expectedPerimeter, circle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct perimeter for circle with radius 10")
        void shouldCalculatePerimeterForRadiusTen() {
            Circle circle = new Circle(10.0);
            double expectedPerimeter = 2.0 * Math.PI * 10.0;
            assertEquals(expectedPerimeter, circle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate perimeter for very small circle")
        void shouldCalculatePerimeterForVerySmallCircle() {
            Circle circle = new Circle(0.001);
            double expectedPerimeter = 2.0 * Math.PI * 0.001;
            assertEquals(expectedPerimeter, circle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate perimeter for very large circle")
        void shouldCalculatePerimeterForVeryLargeCircle() {
            Circle circle = new Circle(1e6);
            double expectedPerimeter = 2.0 * Math.PI * 1e6;
            assertEquals(expectedPerimeter, circle.perimeter(), expectedPerimeter * 1e-10);
        }

        @Test
        @DisplayName("should calculate perimeter for circle with fractional radius")
        void shouldCalculatePerimeterForFractionalRadius() {
            Circle circle = new Circle(3.5);
            double expectedPerimeter = 2.0 * Math.PI * 3.5;
            assertEquals(expectedPerimeter, circle.perimeter(), DELTA);
        }

        @ParameterizedTest
        @ValueSource(doubles = {0.5, 1.0, 2.0, 5.0, 10.0, 25.0, 100.0})
        @DisplayName("should calculate correct perimeter for various radii")
        void shouldCalculateCorrectPerimeterForVariousRadii(double radius) {
            Circle circle = new Circle(radius);
            double expectedPerimeter = 2.0 * Math.PI * radius;
            assertEquals(expectedPerimeter, circle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("perimeter should always be positive for valid circles")
        void perimeterShouldAlwaysBePositive() {
            Circle circle = new Circle(5.0);
            assertTrue(circle.perimeter() > 0);
        }

        @Test
        @DisplayName("perimeter should be deterministic for same radius")
        void perimeterShouldBeDeterministic() {
            Circle circle1 = new Circle(8.0);
            Circle circle2 = new Circle(8.0);
            assertEquals(circle1.perimeter(), circle2.perimeter(), DELTA);
        }

        @Test
        @DisplayName("perimeter should scale linearly with radius")
        void perimeterShouldScaleLinearly() {
            Circle circle1 = new Circle(3.0);
            Circle circle2 = new Circle(6.0);
            // Doubling radius should double perimeter
            assertEquals(2.0, circle2.perimeter() / circle1.perimeter(), DELTA);
        }
    }

    @Nested
    @DisplayName("Polymorphism and Shape Interface Tests")
    class PolymorphismTests {

        @Test
        @DisplayName("Circle should be an instance of Shape")
        void circleShouldBeInstanceOfShape() {
            Circle circle = new Circle(5.0);
            assertTrue(circle instanceof Shape);
        }

        @Test
        @DisplayName("should be able to use Circle as Shape reference")
        void shouldUseCircleAsShapeReference() {
            Shape shape = new Circle(5.0);
            assertNotNull(shape);
            assertEquals(Math.PI * 25.0, shape.area(), DELTA);
            assertEquals(2.0 * Math.PI * 5.0, shape.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should support polymorphic area calculation")
        void shouldSupportPolymorphicAreaCalculation() {
            Shape shape = new Circle(3.0);
            double area = shape.area();
            assertEquals(Math.PI * 9.0, area, DELTA);
        }

        @Test
        @DisplayName("should support polymorphic perimeter calculation")
        void shouldSupportPolymorphicPerimeterCalculation() {
            Shape shape = new Circle(4.0);
            double perimeter = shape.perimeter();
            assertEquals(2.0 * Math.PI * 4.0, perimeter, DELTA);
        }
    }

    @Nested
    @DisplayName("Mathematical Relationship Tests")
    class MathematicalRelationshipTests {

        @Test
        @DisplayName("should maintain relationship between area and perimeter")
        void shouldMaintainAreaPerimeterRelationship() {
            Circle circle = new Circle(5.0);
            double area = circle.area();
            double perimeter = circle.perimeter();
            // For a circle: Area = (Perimeter²) / (4π)
            double calculatedArea = (perimeter * perimeter) / (4.0 * Math.PI);
            assertEquals(area, calculatedArea, DELTA);
        }

        @Test
        @DisplayName("should satisfy isoperimetric inequality")
        void shouldSatisfyIsoperimetricInequality() {
            // Circle has the maximum area for a given perimeter
            // 4πA ≤ P² with equality for circles
            Circle circle = new Circle(5.0);
            double area = circle.area();
            double perimeter = circle.perimeter();
            double leftSide = 4.0 * Math.PI * area;
            double rightSide = perimeter * perimeter;
            assertEquals(leftSide, rightSide, DELTA);
        }

        @Test
        @DisplayName("should maintain correct ratio between circumference and diameter")
        void shouldMaintainCircumferenceDiameterRatio() {
            Circle circle = new Circle(7.0);
            double circumference = circle.perimeter();
            double diameter = 2.0 * 7.0;
            assertEquals(Math.PI, circumference / diameter, DELTA);
        }
    }

    @Nested
    @DisplayName("Edge Case and Boundary Tests")
    class EdgeCaseTests {

        @Test
        @DisplayName("should handle very small radius near machine epsilon")
        void shouldHandleVerySmallRadius() {
            Circle circle = new Circle(Double.MIN_VALUE);
            assertNotNull(circle);
            assertTrue(circle.area() >= 0);
            assertTrue(circle.perimeter() >= 0);
        }

        @Test
        @DisplayName("should handle radius of 1 correctly")
        void shouldHandleRadiusOne() {
            Circle circle = new Circle(1.0);
            assertEquals(Math.PI, circle.area(), DELTA);
            assertEquals(2.0 * Math.PI, circle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("multiple calculations should yield consistent results")
        void multipleCalculationsShouldBeConsistent() {
            Circle circle = new Circle(6.0);
            double area1 = circle.area();
            double area2 = circle.area();
            double perimeter1 = circle.perimeter();
            double perimeter2 = circle.perimeter();
            
            assertEquals(area1, area2, DELTA);
            assertEquals(perimeter1, perimeter2, DELTA);
        }

        @Test
        @DisplayName("should handle creation of multiple circles independently")
        void shouldHandleMultipleCirclesIndependently() {
            Circle circle1 = new Circle(3.0);
            Circle circle2 = new Circle(5.0);
            Circle circle3 = new Circle(7.0);
            
            assertEquals(Math.PI * 9.0, circle1.area(), DELTA);
            assertEquals(Math.PI * 25.0, circle2.area(), DELTA);
            assertEquals(Math.PI * 49.0, circle3.area(), DELTA);
        }
    }

    @Nested
    @DisplayName("Immutability Tests")
    class ImmutabilityTests {

        @Test
        @DisplayName("radius should be immutable after construction")
        void radiusShouldBeImmutable() {
            Circle circle = new Circle(5.0);
            double area1 = circle.area();
            double perimeter1 = circle.perimeter();
            
            // Call methods multiple times to ensure state doesn't change
            circle.area();
            circle.perimeter();
            circle.area();
            circle.perimeter();
            
            assertEquals(area1, circle.area(), DELTA);
            assertEquals(perimeter1, circle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("different instances should not affect each other")
        void differentInstancesShouldNotAffectEachOther() {
            Circle circle1 = new Circle(3.0);
            Circle circle2 = new Circle(5.0);
            
            double area1Before = circle1.area();
            double area2Before = circle2.area();
            
            // Access circle1 multiple times
            circle1.area();
            circle1.perimeter();
            
            // circle2 should remain unchanged
            assertEquals(area2Before, circle2.area(), DELTA);
            assertEquals(area1Before, circle1.area(), DELTA);
        }
    }
}