package com.changwenting.orbitcounter;

/** Non-negative, overflow-safe counter, independent of Android runtime. */
public final class CounterState {
    private int value;
    public CounterState(int initialValue) { value = Math.max(0, initialValue); }
    public int getValue() { return value; }
    public void increase() { if (value < Integer.MAX_VALUE) value++; }
    public void decrease() { if (value > 0) value--; }
    public void reset() { value = 0; }
}
