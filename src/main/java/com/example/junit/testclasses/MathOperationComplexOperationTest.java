// java
package com.example.junit.testclasses;

import com.example.junit.sourcecode.MathOperation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MathOperationComplexOperationTest {

    @Test
    void testSumNormalVerboseAddsSmallSumAndArgs() {
        String res = MathOperation.complexOperation(2, 3, "SUM", true);
        assertTrue(res.contains("non-negative;"), "should mark non-negative inputs");
        assertTrue(res.contains("sum=5;"), "should contain sum result");
        assertTrue(res.contains("small-sum;"), "verbose SUM should append small-sum");
        assertTrue(res.contains("a=2;"), "verbose should include a");
        assertTrue(res.contains("b=3;"), "verbose should include b");
    }

    @Test
    void testSumOverflowVerboseShowsOverflowAndLongSum() {
        long expected = (long) Integer.MAX_VALUE + 1L;
        String res = MathOperation.complexOperation(Integer.MAX_VALUE, 1, "SUM", true);
        assertTrue(res.contains("overflow;"), "should detect overflow");
        assertTrue(res.contains("sum=" + expected + ";"), "should include long sum when overflow and verbose");
    }

    @Test
    void testDiffEqualAndDiffValue() {
        String res = MathOperation.complexOperation(5, 5, "DIFF", false);
        assertTrue(res.contains("equal;"), "equal branch for DIFF");
        assertTrue(res.contains("diff=0;"), "diff value should be appended");
    }

    @Test
    void testDiffAGreater() {
        String res = MathOperation.complexOperation(10, 3, "DIFF", false);
        assertTrue(res.contains("a-greater;"), "a > b branch");
        assertTrue(res.contains("diff=7;"));
    }

    @Test
    void testDiffBGreater() {
        String res = MathOperation.complexOperation(2, 8, "DIFF", false);
        assertTrue(res.contains("b-greater;"), "b > a branch");
        assertTrue(res.contains("diff=-6;"));
    }

    @Test
    void testMulZeroProductAndProductValue() {
        String res = MathOperation.complexOperation(0, 10, "MUL", false);
        assertTrue(res.contains("zero-product;"), "zero-product branch");
        assertTrue(res.contains("product=0;"));
    }

    @Test
    void testMulLargeProductFlag() {
        String res = MathOperation.complexOperation(2000, 1000, "MUL", false);
        assertTrue(res.contains("large-product;"), "large-product for huge products");
        assertTrue(res.contains("product=2000000;"));
    }

    @Test
    void testDivNotExactIncludesNotExact() {
        String res = MathOperation.complexOperation(7, 3, "DIV", false);
        assertTrue(res.contains("quotient=2;"), "quotient should be 2");
        assertTrue(res.contains("remainder=1;"), "remainder should be 1");
        assertTrue(res.contains("not-exact;"), "non-zero remainder should append not-exact");
    }

    @Test
    void testDivByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> MathOperation.complexOperation(5, 0, "DIV", false));
    }

    @Test
    void testCompareSameAndDifferent() {
        String same = MathOperation.complexOperation(4, 4, "COMPARE", false);
        assertTrue(same.contains("same;"));
        String less = MathOperation.complexOperation(2, 5, "COMPARE", false);
        assertTrue(less.contains("a< b;") || less.contains("a< b;")); // ensure one of the expected markers present
    }

    @Test
    void testParityCases() {
        String bothEven = MathOperation.complexOperation(4, 8, "PARITY", false);
        assertTrue(bothEven.contains("both-even;"));
        String bothOdd = MathOperation.complexOperation(3, 7, "PARITY", false);
        assertTrue(bothOdd.contains("both-odd;"));
        String mixed = MathOperation.complexOperation(2, 3, "PARITY", false);
        assertTrue(mixed.contains("mixed-parity;"));
    }

    @Test
    void testModeNullAndUnsupportedMode() {
        assertThrows(IllegalArgumentException.class, () -> MathOperation.complexOperation(1, 1, null, false));
        assertThrows(IllegalArgumentException.class, () -> MathOperation.complexOperation(1, 1, "UNKNOWN", false));
    }

    @Test
    void testNegativeClassificationAndMinValuePresent() {
        String oneNegative = MathOperation.complexOperation(-1, 5, "SUM", false);
        assertTrue(oneNegative.contains("one-negative;"));
        String minPresent = MathOperation.complexOperation(Integer.MIN_VALUE, 0, "SUM", false);
        assertTrue(minPresent.contains("min-value-present;"));
    }

    @Test
    void testMulNonZeroProductAndProductValue() {
        String res = MathOperation.complexOperation(20, 20, "MUL", true);
        //assertTrue(res.contains("non-negative;"), "non zero-product branch");
        assertNotNull(res);
        assertTrue(res.contains("non-negative;"));
        assertEquals("non-negative;product=400;a=20;b=20;", res);
        assertTrue(true);
      //  assertTrue(res.contains("product=0;"));

        //"non-negative;product=400;a=20;b=20;"
    }

    @Test
    void testSumBothNegativeProductAndProductValue() {
        String res = MathOperation.complexOperation(-1, -20, "sum", true);
        assertNotNull(res);
        assertTrue(res.contains("both-negative;"));
        assertEquals("both-negative;sum=-21;a=-1;b=-20;small-sum;", res);
        assertTrue(true);
        //both-negative;sum=-21;a=-1;b=-20;small-sum;
        //System.out.println(res);
    }
}