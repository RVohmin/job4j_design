package ru.job4j.list;

import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ForwardLinkedTest {
    @Test
    public void whenDeleteFirst() {
        assertThrows(NoSuchElementException.class, () -> {
            ForwardLinked<Integer> linked = new ForwardLinked<>();
            linked.add(1);
            linked.deleteFirst();
            linked.iterator().next();
        });
    }

    @Test
    public void whenDeleteEmptyLinked() {
        assertThrows(NoSuchElementException.class, () -> {
            ForwardLinked<Integer> linked = new ForwardLinked<>();
            linked.deleteFirst();
        });
    }

    @Test
    public void whenMultiDelete() {
        ForwardLinked<Integer> linked = new ForwardLinked<>();
        linked.add(1);
        linked.add(2);
        linked.add(3);
        linked.deleteFirst();
        Iterator<Integer> it = linked.iterator();
        assertThat(it.next(), is(2));
    }

}
