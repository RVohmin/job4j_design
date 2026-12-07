package ru.job4j.list;

import org.junit.jupiter.api.Test;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimpleArrayTest2 {

    @Test
    public void whenAddThenGet() {
        SimpleArray<String> array = new SimpleArray<>();
        array.add("first");
        String rsl = array.getByIndex(0);
        assertEquals("first", rsl);
    }

    @Test
    public void whenAddThenIt() {
        SimpleArray<String> array = new SimpleArray<>();
        array.add("first");
        String rsl = array.iterator().next();
        assertEquals("first", rsl);
    }

    @Test
    public void whenGetEmpty() {
        assertThrows(NoSuchElementException.class, () -> {
            SimpleArray<String> array = new SimpleArray<>();
            array.getByIndex(0);
        });
    }

    @Test
    public void whenGetOutBound() {
        assertThrows(NoSuchElementException.class, () -> {
            SimpleArray<String> array = new SimpleArray<>();
            array.add("first");
            array.getByIndex(1);
        });
    }

    @Test
    public void whenGetEmptyFromIt() {
        assertThrows(NoSuchElementException.class, () -> {
            SimpleArray<String> array = new SimpleArray<>();
            array.iterator().next();
        });
    }

    @Test
    public void whenCorruptedIt() {
        assertThrows(ConcurrentModificationException.class, () -> {
            SimpleArray<String> array = new SimpleArray<>();
            array.add("first");
            Iterator<String> it = array.iterator();
            array.add("second");
            it.next();
        });
    }
}
