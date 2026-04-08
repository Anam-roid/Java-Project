/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package calculator1;


/**
 *
 * @author Student
 */

import org.junit.Test;
import static org.junit.Assert.*;
public class Calculator1TestTest{
@Test
public void testAdd() {
Calculator1 calc = new Calculator1();
assertEquals(5, calc.add(5, 0));
}
@Test
public void testDivide() {
Calculator1 calc = new Calculator1();
assertEquals(5, calc.divide(100, 20));
}
@Test(expected = ArithmeticException.class)
public void testDivideByZero() {
Calculator1 calc = new Calculator1();
calc.divide(10, 0);
}
}