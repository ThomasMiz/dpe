package edu.itba.class2.stack;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ValueStackNode<T> implements StackNode<T> {
    private final T value;
    private final StackNode<T> next;

    @Override
    public T getValue() {
        return value;
    }

    @Override
    public StackNode<T> getNext() {
        return next;
    }

    @Override
    public int getLevel() {
        return next.getLevel() + 1;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}
