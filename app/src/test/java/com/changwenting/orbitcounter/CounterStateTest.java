package com.changwenting.orbitcounter;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CounterStateTest {
    @Test public void increasesCounter() {
        CounterState state = new CounterState(0); state.increase(); assertEquals(1, state.getValue());
    }
    @Test public void decreasesCounter() {
        CounterState state = new CounterState(2); state.decrease(); assertEquals(1, state.getValue());
    }
    @Test public void cannotGoBelowZero() {
        CounterState state = new CounterState(0); state.decrease(); assertEquals(0, state.getValue());
    }
    @Test public void resetsCounter() {
        CounterState state = new CounterState(9); state.reset(); assertEquals(0, state.getValue());
    }
    @Test public void clampsInvalidInitialValue() {
        assertEquals(0, new CounterState(-5).getValue());
    }
    @Test public void preventsIntegerOverflow() {
        CounterState state = new CounterState(Integer.MAX_VALUE); state.increase();
        assertEquals(Integer.MAX_VALUE, state.getValue());
    }
    @Test public void restoresExistingCount() {
        assertEquals(23, new CounterState(23).getValue());
    }
}
