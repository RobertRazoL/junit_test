package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void testAddition() {
        assertEquals(5,calc.add(2,3));
    }

    @Test
    void testDivision() {
        assertEquals(2,calc.divide(10,5));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class,()->calc.divide(10,0));
    }
    
    @Test
    void testSubtraction(){
        assertEquals(4,calc.subtraction(5,1));
    }

    @Test
    void testMultiplication(){
        assertEquals(20,calc.multiplication(10,2));
    }
    
    


}