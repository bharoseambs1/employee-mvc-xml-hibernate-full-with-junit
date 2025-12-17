package com.example.junit.testclasses;

import com.example.junit.sourcecode.MathOperation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MathOperationTest {
    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        outContent.reset();
    }

    @Test
    void testGetAdditionPositive() {
        int result = MathOperation.getAddition(5, 10);
        assertEquals(15, result);
    }

   /* @Test
    void testGetAdditionWithZero() {
        int result = MathOperation.getAddition(0, 0);
        assertEquals(0, result);
    }*/

    @Test
    void testGetAdditionThrowsWhenNegative() {
        assertThrows(IllegalArgumentException.class, () -> MathOperation.getAddition(-1, 2));
    }

    @Test
    void testMainOutputs() {
        MathOperation.main(new String[0]);
        String output = outContent.toString();
        assertTrue(output.contains("MathOperation"));
        assertTrue(output.contains("Result: 15"));
    }
}
















/*
package com.example.junit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MathOperationTest {
    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        outContent.reset();
    }

    @Test
    void testGetAdditionPositive() throws Exception {
        Method m = MathOperation.class.getDeclaredMethod("getAddition", int.class, int.class);
        m.setAccessible(true);
        int result = (int) m.invoke(null, 5, 10);
        assertEquals(15, result);
    }

    @Test
    void testGetAdditionWithZero() throws Exception {
        Method m = MathOperation.class.getDeclaredMethod("getAddition", int.class, int.class);
        m.setAccessible(true);
        int result = (int) m.invoke(null, 0, 0);
        assertEquals(0, result);
    }

    @Test
    void testGetAdditionThrowsWhenNegative() throws Exception {
        Method m = MathOperation.class.getDeclaredMethod("getAddition", int.class, int.class);
        m.setAccessible(true);
        InvocationTargetException ite = assertThrows(InvocationTargetException.class, () -> m.invoke(null, -1, 2));
        assertTrue(ite.getCause() instanceof IllegalArgumentException);
    }

    @Test
    void testMainOutputs() {
        MathOperation.main(new String[0]);
        String output = outContent.toString();
        assertTrue(output.contains("MathOperation"));
        assertTrue(output.contains("Result: 15"));
    }
}*/
