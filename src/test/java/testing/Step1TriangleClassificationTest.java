
package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Starter test suite for Step 1.
 *
 * In Step 1, students complete these tests to verify:
 * - Default, 1-param, and 3-param constructors
 * - isEquilateral(), isIsosceles(), and isScalene() classification
 * - Independent copy() cloning behavior
 *
 * @author mdixon (adapted by Sudan Pudasaini)
 */
@DisplayName("Step 1: Triangle Classification & Construction Tests")
public class Step1TriangleClassificationTest {

    @Test
    @DisplayName("Default constructor creates an equilateral triangle with sides 1, 1, 1")
    void testDefaultConstructor() {
        Triangle tri = new Triangle();

        assertTrue(tri.isEquilateral());
        assertFalse(tri.isScalene());
        assertFalse(tri.isIsosceles());

        assertEquals(1, tri.getSideA());
        assertEquals(1, tri.getSideB());
        assertEquals(1, tri.getSideC());
    }

    @Test
    @DisplayName("Single-length constructor creates an equilateral triangle")
    void testSingleLengthConstructor() {
        Triangle tri = new Triangle(10);

        assertTrue(tri.isEquilateral());
        assertFalse(tri.isScalene());
        assertFalse(tri.isIsosceles());

        assertEquals(10, tri.getSideA());
        assertEquals(10, tri.getSideB());
        assertEquals(10, tri.getSideC());
    }

    @Test
    @DisplayName("Three-argument constructor correctly classifies all triangle types")
    void testThreeArgumentConstructor() {
        Triangle triEqui = new Triangle(10, 10, 10);
        assertTrue(triEqui.isEquilateral());
        assertFalse(triEqui.isIsosceles());
        assertFalse(triEqui.isScalene());

        Triangle triIso = new Triangle(10, 10, 20);
        assertFalse(triIso.isEquilateral());
        assertTrue(triIso.isIsosceles());
        assertFalse(triIso.isScalene());

        Triangle triScalene = new Triangle(10, 20, 30);
        assertFalse(triScalene.isEquilateral());
        assertFalse(triScalene.isIsosceles());
        assertTrue(triScalene.isScalene());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 3",
            "3, 2, 1",
            "2, 3, 1"
    })
    @DisplayName("Scalene classification works regardless of side order")
    void testIsScalenePermutations(int a, int b, int c) {
        Triangle tri = new Triangle(a, b, c);

        assertTrue(tri.isScalene());
        assertFalse(tri.isEquilateral());
        assertFalse(tri.isIsosceles());
    }

    @Test
    @DisplayName("Isosceles classification handles all pairs of equal sides")
    void testIsIsoscelesPermutations() {
        Triangle triAB = new Triangle(10, 10, 20);
        assertTrue(triAB.isIsosceles());

        Triangle triBC = new Triangle(20, 10, 10);
        assertTrue(triBC.isIsosceles());

        Triangle triAC = new Triangle(10, 20, 10);
        assertTrue(triAC.isIsosceles());
    }

    @Test
    @DisplayName("copy() creates an independent clone")
    void testCopyIndependence() {
        Triangle original = new Triangle(5, 5, 5);
        Triangle cloned = original.copy();

        cloned.setSides(10, 20, 30);

        // Original must remain unchanged.
        assertEquals(5, original.getSideA());
        assertEquals(5, original.getSideB());
        assertEquals(5, original.getSideC());
        assertTrue(original.isEquilateral());

        // Clone must contain the updated sides.
        assertEquals(10, cloned.getSideA());
        assertEquals(20, cloned.getSideB());
        assertEquals(30, cloned.getSideC());
        assertTrue(cloned.isScalene());
    }
}
