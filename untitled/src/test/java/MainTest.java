package org.example;

import org.junit.jupiter.api.Test;

import static org.example.Main.main;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testYearsUntilHundred() {
        assertEquals(30, Main.calculateYearsUntil100(70));
        assertEquals(70, Main.calculateYearsUntil100(30));
        assertEquals(100, Main.calculateYearsUntil100(0));
        assertEquals(-10, Main.calculateYearsUntil100(110));
        assertEquals(110, Main.calculateYearsUntil100(-10));


    }


}

/*
The test class mirrors the name of the class being tested (with Test at the
end) - CHECK
The test method name clearly describes what is being tested - CHECK
The test can run independently and doesn’t rely on other tests - CHECK
There is at least one test for the normal (“happy path”) case - CHECK
There is at least one test for an edge case or unusual input - CHECK
The test uses appropriate assertions to verify behavior - CHECK
*/
