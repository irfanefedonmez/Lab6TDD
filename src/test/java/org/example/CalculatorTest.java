package org.example;

import org.example.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.ArithmeticException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

//TDD
public class CalculatorTest {
    Calculator calc;

    @BeforeEach
    public void setup()
    {
        calc = new Calculator();
    }
    @Test
    public void testAdd_Success()
    {
        assertEquals(4, calc.add(2,2));
    }
    @Test
    public void testAdd_Fail()
    {
       Exception ex = assertThrows(ArithmeticException.class, ()-> calc.add(Integer.MAX_VALUE,1));
       assertEquals("value out of range", ex.getMessage());
    }


    @Test
    public void testSubstract_Success()
    {
        assertEquals(5,calc.substract(10,5));
    }
    @Test
    public void testSubstract_Fail()
    {
        Exception ex = assertThrows(ArithmeticException.class, ()-> calc.substract(Integer.MIN_VALUE,1));
        assertEquals("value out of range", ex.getMessage());
    }



    @Test
    public void testMultiply_Success()
    {
        assertEquals(50,calc.multiply(5,10));
    }
    @Test
    public void testMultiply_Fail()
    {
        Exception ex = assertThrows(ArithmeticException.class, ()-> calc.multiply(Integer.MAX_VALUE,1));
        assertEquals("value out of range", ex.getMessage());
    }
    @Test
    public void testdivide_Success()
    {
        assertEquals(5,calc.divide(10,2));
    }
    @Test
    public void testdivide_Fail()
    {
        Exception ex = assertThrows(ArithmeticException.class, ()-> calc.divide(Integer.MAX_VALUE,0));
        assertEquals("value out of range", ex.getMessage());
    }




}
