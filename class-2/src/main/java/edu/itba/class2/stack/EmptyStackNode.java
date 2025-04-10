package edu.itba.class2.stack;

public class EmptyStackNode<T> implements StackNode<T> {

    @Override
    public T getValue() {
        throw new EmptyStackException();
    }

    @Override
    public StackNode<T> getNext() {
        throw new EmptyStackException();
    }

    @Override
    public int getLevel() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }
}
