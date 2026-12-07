package ru.job4j.test1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FreezeStrTest {
    @Test
    public void whenEq() {
        assertTrue(FreezeStr.eq("Hello", "Hlloe"));
    }

    @Test
    public void whenNotEq() {
        assertFalse(FreezeStr.eq("Hello", "Halle"));
    }

    @Test
    public void whenNotMultiEq() {
        assertFalse(FreezeStr.eq("heloo", "hello"));
    }

}
