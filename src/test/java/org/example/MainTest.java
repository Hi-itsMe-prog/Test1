package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMult1() {
        assertEquals(15, Main.mult1(5, 3));
        assertEquals(0, Main.mult1(0, 5));
        assertEquals(-15, Main.mult1(-5, 3));
    }

    @Test
    void testMult2() {
        assertEquals(15, Main.mult2(5, 3));
        assertEquals(0, Main.mult2(0, 5));
        assertEquals(-15, Main.mult2(-5, 3));
    }

    @Test
    void testMult3() {
        assertEquals(15, Main.mult3(5, 3));
        assertEquals(0, Main.mult3(0, 5));
        assertEquals(-15, Main.mult3(-5, 3));
    }

    @Test
    void testMult4() {
        assertEquals(15, Main.mult4(5, 3));
        assertEquals(0, Main.mult4(0, 5));
        assertEquals(-15, Main.mult4(-5, 3));
    }

    @Test
    void testMult5() {
        assertEquals(15, Main.mult5(5, 3));
        assertEquals(0, Main.mult5(0, 5));
        assertEquals(-15, Main.mult5(-5, 3));
    }

    @Test
    void testMult6() {
        assertEquals(15, Main.mult6(5, 3));
        assertEquals(0, Main.mult6(0, 5));
        assertEquals(-15, Main.mult6(-5, 3));
    }

    @Test
    void testMult7() {
        assertEquals(15, Main.mult7(5, 3));
        assertEquals(0, Main.mult7(0, 5));
        assertEquals(-15, Main.mult7(-5, 3));
    }
}