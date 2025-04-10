package edu.itba.class2.stack;

public class Stack<T> {
    private StackNode<T> top;

    public Stack() {
        top = new EmptyStackNode<>();
    }

    public void push(T value) {
        top = new ValueStackNode<>(value, top);
    }

    public T pop() {
        T value = top.getValue();
        top = top.getNext();
        return value;
    }

    public T top() {
        return top.getValue();
    }

    public int size() {
        return top.getLevel();
    }

    public boolean isEmpty() {
        return top.isEmpty();
    }
}
