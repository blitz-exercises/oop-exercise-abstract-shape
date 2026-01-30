package nl.blitz.oop.shapes;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for the Rectangle class.
 * Tests cover constructor validation, area calculations, perimeter calculations,
 * edge cases, boundary conditions, and polymorphic behavior.
 */
@DisplayName("Rectangle Tests")
class RectangleTest {

    private static final double DELTA = 1e-10; // Precision for floating-point comparisons

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("should create Rectangle with valid positive dimensions")
        void shouldCreateRectangleWithValidDimensions() {
            assertDoesNotThrow(() -> new Rectangle(5.0, 3.0));
        }

        @Test
        @DisplayName("should create Rectangle with equal width and height (square)")
        void shouldCreateSquare() {
            Rectangle rectangle = assertDoesNotThrow(() -> new Rectangle(5.0, 5.0));
            assertNotNull(rectangle);
        }

        @Test
        @DisplayName("should create Rectangle with very small positive dimensions")
        void shouldCreateRectangleWithVerySmallDimensions() {
            Rectangle rectangle = assertDoesNotThrow(() -> new Rectangle(0.0001, 0.0001));
            assertNotNull(rectangle);
        }

        @Test
        @DisplayName("should create Rectangle with very large dimensions")
        void shouldCreateRectangleWithVeryLargeDimensions() {
            Rectangle rectangle = assertDoesNotThrow(() -> new Rectangle(1e10, 1e10));
            assertNotNull(rectangle);
        }

        @Test
        @DisplayName("should create Rectangle with Double.MAX_VALUE dimensions")
        void shouldCreateRectangleWithMaxDoubleDimensions() {
            Rectangle rectangle = assertDoesNotThrow(() -> new Rectangle(Double.MAX_VALUE, Double.MAX_VALUE));
            assertNotNull(rectangle);
        }

        @Test
        @DisplayName("should create Rectangle with asymmetric dimensions")
        void shouldCreateRectangleWithAsymmetricDimensions() {
            Rectangle rectangle = assertDoesNotThrow(() -> new Rectangle(10.0, 2.0));
            assertNotNull(rectangle);
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when width is zero")
        void shouldThrowExceptionWhenWidthIsZero() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(0.0, 5.0)
            );
            assertEquals("Width must be positive", exception.getMessage());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when height is zero")
        void shouldThrowExceptionWhenHeightIsZero() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(5.0, 0.0)
            );
            assertEquals("Height must be positive", exception.getMessage());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when both dimensions are zero")
        void shouldThrowExceptionWhenBothDimensionsAreZero() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(0.0, 0.0)
            );
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when width is negative")
        void shouldThrowExceptionWhenWidthIsNegative() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(-5.0, 3.0)
            );
            assertEquals("Width must be positive", exception.getMessage());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when height is negative")
        void shouldThrowExceptionWhenHeightIsNegative() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(5.0, -3.0)
            );
            assertEquals("Height must be positive", exception.getMessage());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when both dimensions are negative")
        void shouldThrowExceptionWhenBothDimensionsAreNegative() {
            // Width is checked first, so width message should be thrown
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(-5.0, -3.0)
            );
            assertEquals("Width must be positive", exception.getMessage());
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -10.0, -100.0, -0.5, -Double.MIN_VALUE, -1e10})
        @DisplayName("should throw IllegalArgumentException for various negative widths")
        void shouldThrowExceptionForVariousNegativeWidths(double width) {
            assertThrows(IllegalArgumentException.class, () -> new Rectangle(width, 5.0));
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -10.0, -100.0, -0.5, -Double.MIN_VALUE, -1e10})
        @DisplayName("should throw IllegalArgumentException for various negative heights")
        void shouldThrowExceptionForVariousNegativeHeights(double height) {
            assertThrows(IllegalArgumentException.class, () -> new Rectangle(5.0, height));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when width is negative infinity")
        void shouldThrowExceptionWhenWidthIsNegativeInfinity() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(Double.NEGATIVE_INFINITY, 5.0)
            );
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when height is negative infinity")
        void shouldThrowExceptionWhenHeightIsNegativeInfinity() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(5.0, Double.NEGATIVE_INFINITY)
            );
        }

        @Test
        @DisplayName("should create Rectangle when width is positive infinity")
        void shouldCreateRectangleWhenWidthIsPositiveInfinity() {
            Rectangle rectangle = assertDoesNotThrow(() -> new Rectangle(Double.POSITIVE_INFINITY, 5.0));
            assertNotNull(rectangle);
        }

        @Test
        @DisplayName("should create Rectangle when height is positive infinity")
        void shouldCreateRectangleWhenHeightIsPositiveInfinity() {
            Rectangle rectangle = assertDoesNotThrow(() -> new Rectangle(5.0, Double.POSITIVE_INFINITY));
            assertNotNull(rectangle);
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when width is NaN")
        void shouldThrowExceptionWhenWidthIsNaN() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(Double.NaN, 5.0)
            );
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when height is NaN")
        void shouldThrowExceptionWhenHeightIsNaN() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangle(5.0, Double.NaN)
            );
        }
    }

    @Nested
    @DisplayName("Area Calculation Tests")
    class AreaTests {

        @Test
        @DisplayName("should calculate correct area for unit square")
        void shouldCalculateAreaForUnitSquare() {
            Rectangle rectangle = new Rectangle(1.0, 1.0);
            assertEquals(1.0, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct area for rectangle 5x3")
        void shouldCalculateAreaForRectangle5x3() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            assertEquals(15.0, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct area for rectangle 10x20")
        void shouldCalculateAreaForRectangle10x20() {
            Rectangle rectangle = new Rectangle(10.0, 20.0);
            assertEquals(200.0, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate area for very small rectangle")
        void shouldCalculateAreaForVerySmallRectangle() {
            Rectangle rectangle = new Rectangle(0.001, 0.002);
            assertEquals(0.000002, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate area for very large rectangle")
        void shouldCalculateAreaForVeryLargeRectangle() {
            Rectangle rectangle = new Rectangle(1e6, 1e6);
            assertEquals(1e12, rectangle.area(), 1e2);
        }

        @Test
        @DisplayName("should calculate area for rectangle with fractional dimensions")
        void shouldCalculateAreaForFractionalDimensions() {
            Rectangle rectangle = new Rectangle(2.5, 4.5);
            assertEquals(11.25, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate area for very narrow rectangle")
        void shouldCalculateAreaForNarrowRectangle() {
            Rectangle rectangle = new Rectangle(100.0, 0.01);
            assertEquals(1.0, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("should calculate area for very tall rectangle")
        void shouldCalculateAreaForTallRectangle() {
            Rectangle rectangle = new Rectangle(0.01, 100.0);
            assertEquals(1.0, rectangle.area(), DELTA);
        }

        @ParameterizedTest
        @CsvSource({
            "1.0, 1.0, 1.0",
            "2.0, 3.0, 6.0",
            "5.0, 5.0, 25.0",
            "10.0, 2.0, 20.0",
            "7.5, 4.0, 30.0",
            "100.0, 0.5, 50.0"
        })
        @DisplayName("should calculate correct area for various dimensions")
        void shouldCalculateCorrectAreaForVariousDimensions(double width, double height, double expectedArea) {
            Rectangle rectangle = new Rectangle(width, height);
            assertEquals(expectedArea, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("area should always be positive for valid rectangles")
        void areaShouldAlwaysBePositive() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            assertTrue(rectangle.area() > 0);
        }

        @Test
        @DisplayName("area should be deterministic for same dimensions")
        void areaShouldBeDeterministic() {
            Rectangle rectangle1 = new Rectangle(7.0, 4.0);
            Rectangle rectangle2 = new Rectangle(7.0, 4.0);
            assertEquals(rectangle1.area(), rectangle2.area(), DELTA);
        }

        @Test
        @DisplayName("area should be commutative (width x height = height x width)")
        void areaShouldBeCommutative() {
            Rectangle rectangle1 = new Rectangle(5.0, 3.0);
            Rectangle rectangle2 = new Rectangle(3.0, 5.0);
            assertEquals(rectangle1.area(), rectangle2.area(), DELTA);
        }

        @Test
        @DisplayName("area should scale linearly with each dimension")
        void areaShouldScaleLinearlyWithDimensions() {
            Rectangle rectangle1 = new Rectangle(2.0, 3.0);
            Rectangle rectangle2 = new Rectangle(4.0, 3.0);
            // Doubling width should double area
            assertEquals(2.0, rectangle2.area() / rectangle1.area(), DELTA);
        }

        @Test
        @DisplayName("area should scale quadratically when both dimensions double")
        void areaShouldScaleQuadraticallyWhenBothDimensionsDouble() {
            Rectangle rectangle1 = new Rectangle(2.0, 3.0);
            Rectangle rectangle2 = new Rectangle(4.0, 6.0);
            // Doubling both dimensions should quadruple area
            assertEquals(4.0, rectangle2.area() / rectangle1.area(), DELTA);
        }

        @Test
        @DisplayName("square area should equal side squared")
        void squareAreaShouldEqualSideSquared() {
            Rectangle square = new Rectangle(5.0, 5.0);
            assertEquals(25.0, square.area(), DELTA);
        }
    }

    @Nested
    @DisplayName("Perimeter Calculation Tests")
    class PerimeterTests {

        @Test
        @DisplayName("should calculate correct perimeter for unit square")
        void shouldCalculatePerimeterForUnitSquare() {
            Rectangle rectangle = new Rectangle(1.0, 1.0);
            assertEquals(4.0, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct perimeter for rectangle 5x3")
        void shouldCalculatePerimeterForRectangle5x3() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            assertEquals(16.0, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate correct perimeter for rectangle 10x20")
        void shouldCalculatePerimeterForRectangle10x20() {
            Rectangle rectangle = new Rectangle(10.0, 20.0);
            assertEquals(60.0, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate perimeter for very small rectangle")
        void shouldCalculatePerimeterForVerySmallRectangle() {
            Rectangle rectangle = new Rectangle(0.001, 0.002);
            assertEquals(0.006, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate perimeter for very large rectangle")
        void shouldCalculatePerimeterForVeryLargeRectangle() {
            Rectangle rectangle = new Rectangle(1e6, 1e6);
            assertEquals(4e6, rectangle.perimeter(), 1e-4);
        }

        @Test
        @DisplayName("should calculate perimeter for rectangle with fractional dimensions")
        void shouldCalculatePerimeterForFractionalDimensions() {
            Rectangle rectangle = new Rectangle(2.5, 4.5);
            assertEquals(14.0, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate perimeter for very narrow rectangle")
        void shouldCalculatePerimeterForNarrowRectangle() {
            Rectangle rectangle = new Rectangle(100.0, 0.01);
            assertEquals(200.02, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should calculate perimeter for very tall rectangle")
        void shouldCalculatePerimeterForTallRectangle() {
            Rectangle rectangle = new Rectangle(0.01, 100.0);
            assertEquals(200.02, rectangle.perimeter(), DELTA);
        }

        @ParameterizedTest
        @CsvSource({
            "1.0, 1.0, 4.0",
            "2.0, 3.0, 10.0",
            "5.0, 5.0, 20.0",
            "10.0, 2.0, 24.0",
            "7.5, 4.0, 23.0",
            "100.0, 0.5, 201.0"
        })
        @DisplayName("should calculate correct perimeter for various dimensions")
        void shouldCalculateCorrectPerimeterForVariousDimensions(double width, double height, double expectedPerimeter) {
            Rectangle rectangle = new Rectangle(width, height);
            assertEquals(expectedPerimeter, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("perimeter should always be positive for valid rectangles")
        void perimeterShouldAlwaysBePositive() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            assertTrue(rectangle.perimeter() > 0);
        }

        @Test
        @DisplayName("perimeter should be deterministic for same dimensions")
        void perimeterShouldBeDeterministic() {
            Rectangle rectangle1 = new Rectangle(8.0, 6.0);
            Rectangle rectangle2 = new Rectangle(8.0, 6.0);
            assertEquals(rectangle1.perimeter(), rectangle2.perimeter(), DELTA);
        }

        @Test
        @DisplayName("perimeter should be commutative (same for width x height and height x width)")
        void perimeterShouldBeCommutative() {
            Rectangle rectangle1 = new Rectangle(5.0, 3.0);
            Rectangle rectangle2 = new Rectangle(3.0, 5.0);
            assertEquals(rectangle1.perimeter(), rectangle2.perimeter(), DELTA);
        }

        @Test
        @DisplayName("perimeter should equal 4 times side length for squares")
        void perimeterShouldEqualFourTimesSideForSquares() {
            Rectangle square = new Rectangle(5.0, 5.0);
            assertEquals(20.0, square.perimeter(), DELTA);
        }

        @Test
        @DisplayName("perimeter should scale linearly with dimensions")
        void perimeterShouldScaleLinearlyWithDimensions() {
            Rectangle rectangle1 = new Rectangle(2.0, 3.0);
            Rectangle rectangle2 = new Rectangle(4.0, 6.0);
            // Doubling both dimensions should double perimeter
            assertEquals(2.0, rectangle2.perimeter() / rectangle1.perimeter(), DELTA);
        }

        @Test
        @DisplayName("perimeter should satisfy formula 2(w + h)")
        void perimeterShouldSatisfyFormula() {
            Rectangle rectangle = new Rectangle(7.0, 4.0);
            assertEquals(2.0 * (7.0 + 4.0), rectangle.perimeter(), DELTA);
        }
    }

    @Nested
    @DisplayName("Polymorphism and Shape Interface Tests")
    class PolymorphismTests {

        @Test
        @DisplayName("Rectangle should be an instance of Shape")
        void rectangleShouldBeInstanceOfShape() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            assertTrue(rectangle instanceof Shape);
        }

        @Test
        @DisplayName("should be able to use Rectangle as Shape reference")
        void shouldUseRectangleAsShapeReference() {
            Shape shape = new Rectangle(5.0, 3.0);
            assertNotNull(shape);
            assertEquals(15.0, shape.area(), DELTA);
            assertEquals(16.0, shape.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should support polymorphic area calculation")
        void shouldSupportPolymorphicAreaCalculation() {
            Shape shape = new Rectangle(4.0, 6.0);
            double area = shape.area();
            assertEquals(24.0, area, DELTA);
        }

        @Test
        @DisplayName("should support polymorphic perimeter calculation")
        void shouldSupportPolymorphicPerimeterCalculation() {
            Shape shape = new Rectangle(4.0, 6.0);
            double perimeter = shape.perimeter();
            assertEquals(20.0, perimeter, DELTA);
        }
    }

    @Nested
    @DisplayName("Mathematical Relationship Tests")
    class MathematicalRelationshipTests {

        @Test
        @DisplayName("should maintain relationship between area and dimensions")
        void shouldMaintainAreaDimensionsRelationship() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            double area = rectangle.area();
            assertEquals(5.0 * 3.0, area, DELTA);
        }

        @Test
        @DisplayName("should maintain relationship between perimeter and dimensions")
        void shouldMaintainPerimeterDimensionsRelationship() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            double perimeter = rectangle.perimeter();
            assertEquals(2.0 * (5.0 + 3.0), perimeter, DELTA);
        }

        @Test
        @DisplayName("square should satisfy special case properties")
        void squareShouldSatisfySpecialProperties() {
            Rectangle square = new Rectangle(5.0, 5.0);
            // For a square: perimeter = 4 * side, area = side²
            assertEquals(20.0, square.perimeter(), DELTA);
            assertEquals(25.0, square.area(), DELTA);
        }

        @Test
        @DisplayName("should satisfy isoperimetric inequality for rectangles")
        void shouldSatisfyIsoperimetricInequality() {
            // For rectangles: 4πA ≤ P²
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            double area = rectangle.area();
            double perimeter = rectangle.perimeter();
            double leftSide = 4.0 * Math.PI * area;
            double rightSide = perimeter * perimeter;
            assertTrue(leftSide <= rightSide);
        }

        @Test
        @DisplayName("area divided by perimeter should have correct units")
        void areaPerimeterRatioShouldHaveCorrectUnits() {
            Rectangle rectangle = new Rectangle(10.0, 5.0);
            double ratio = rectangle.area() / rectangle.perimeter();
            // ratio should be approximately half the harmonic mean of dimensions
            assertTrue(ratio > 0);
        }
    }

    @Nested
    @DisplayName("Edge Case and Boundary Tests")
    class EdgeCaseTests {

        @Test
        @DisplayName("should handle very small dimensions near machine epsilon")
        void shouldHandleVerySmallDimensions() {
            Rectangle rectangle = new Rectangle(Double.MIN_VALUE, Double.MIN_VALUE);
            assertNotNull(rectangle);
            assertTrue(rectangle.area() >= 0);
            assertTrue(rectangle.perimeter() >= 0);
        }

        @Test
        @DisplayName("should handle dimensions of 1 correctly")
        void shouldHandleDimensionsOne() {
            Rectangle rectangle = new Rectangle(1.0, 1.0);
            assertEquals(1.0, rectangle.area(), DELTA);
            assertEquals(4.0, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("multiple calculations should yield consistent results")
        void multipleCalculationsShouldBeConsistent() {
            Rectangle rectangle = new Rectangle(6.0, 4.0);
            double area1 = rectangle.area();
            double area2 = rectangle.area();
            double perimeter1 = rectangle.perimeter();
            double perimeter2 = rectangle.perimeter();
            
            assertEquals(area1, area2, DELTA);
            assertEquals(perimeter1, perimeter2, DELTA);
        }

        @Test
        @DisplayName("should handle creation of multiple rectangles independently")
        void shouldHandleMultipleRectanglesIndependently() {
            Rectangle rectangle1 = new Rectangle(3.0, 4.0);
            Rectangle rectangle2 = new Rectangle(5.0, 6.0);
            Rectangle rectangle3 = new Rectangle(7.0, 8.0);
            
            assertEquals(12.0, rectangle1.area(), DELTA);
            assertEquals(30.0, rectangle2.area(), DELTA);
            assertEquals(56.0, rectangle3.area(), DELTA);
        }

        @Test
        @DisplayName("should handle extreme aspect ratios")
        void shouldHandleExtremeAspectRatios() {
            Rectangle rectangle = new Rectangle(1000.0, 0.001);
            assertEquals(1.0, rectangle.area(), DELTA);
            assertEquals(2000.002, rectangle.perimeter(), DELTA);
        }
    }

    @Nested
    @DisplayName("Immutability Tests")
    class ImmutabilityTests {

        @Test
        @DisplayName("dimensions should be immutable after construction")
        void dimensionsShouldBeImmutable() {
            Rectangle rectangle = new Rectangle(5.0, 3.0);
            double area1 = rectangle.area();
            double perimeter1 = rectangle.perimeter();
            
            // Call methods multiple times to ensure state doesn't change
            rectangle.area();
            rectangle.perimeter();
            rectangle.area();
            rectangle.perimeter();
            
            assertEquals(area1, rectangle.area(), DELTA);
            assertEquals(perimeter1, rectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("different instances should not affect each other")
        void differentInstancesShouldNotAffectEachOther() {
            Rectangle rectangle1 = new Rectangle(3.0, 4.0);
            Rectangle rectangle2 = new Rectangle(5.0, 6.0);
            
            double area1Before = rectangle1.area();
            double area2Before = rectangle2.area();
            
            // Access rectangle1 multiple times
            rectangle1.area();
            rectangle1.perimeter();
            
            // rectangle2 should remain unchanged
            assertEquals(area2Before, rectangle2.area(), DELTA);
            assertEquals(area1Before, rectangle1.area(), DELTA);
        }
    }

    @Nested
    @DisplayName("Special Rectangle Types Tests")
    class SpecialRectangleTypesTests {

        @Test
        @DisplayName("should correctly handle golden rectangle")
        void shouldHandleGoldenRectangle() {
            double goldenRatio = (1.0 + Math.sqrt(5.0)) / 2.0;
            Rectangle goldenRectangle = new Rectangle(goldenRatio, 1.0);
            assertNotNull(goldenRectangle);
            assertEquals(goldenRatio, goldenRectangle.area(), DELTA);
        }

        @Test
        @DisplayName("should correctly handle unit rectangle")
        void shouldHandleUnitRectangle() {
            Rectangle unitRectangle = new Rectangle(1.0, 1.0);
            assertEquals(1.0, unitRectangle.area(), DELTA);
            assertEquals(4.0, unitRectangle.perimeter(), DELTA);
        }

        @Test
        @DisplayName("should correctly handle A4-like proportions")
        void shouldHandleA4Proportions() {
            // A4 ratio is approximately 1:√2
            Rectangle a4Rectangle = new Rectangle(Math.sqrt(2), 1.0);
            assertNotNull(a4Rectangle);
            assertTrue(a4Rectangle.area() > 1.4 && a4Rectangle.area() < 1.5);
        }
    }
}