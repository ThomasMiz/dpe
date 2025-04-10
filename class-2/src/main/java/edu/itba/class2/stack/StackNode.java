package edu.itba.class2.stack;

public interface StackNode<T> {
    T getValue();

    StackNode<T> getNext();

    int getLevel();

    boolean isEmpty();
}
