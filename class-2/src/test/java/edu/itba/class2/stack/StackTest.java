package edu.itba.class2.stack;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StackTest {

    @Test
    public void anEmptyStackShouldThrowExceptionWhenPopped() {
        final Stack<Integer> stack = new Stack<>();

        assertThrows(EmptyStackException.class, stack::pop);
    }

    @Test
    public void anEmptyStackShouldThrowExceptionWhenTopped() {
        final Stack<Integer> stack = new Stack<>();

        assertThrows(EmptyStackException.class, stack::top);
    }

    @Test
    public void anEmptyStackShouldBeEmpty() {
        final Stack<Integer> stack = new Stack<>();

        assertThat(stack.isEmpty(), is(true));
    }

    @Test
    public void anNonEmptyStackShouldNotBeEmpty() {
        final Stack<Integer> stack = new Stack<>();

        stack.push(123);
        assertThat(stack.isEmpty(), is(false));
    }

    @Test
    public void pushingAnElementShouldAllowYouToPopIt() {
        final Stack<Integer> stack = new Stack<>();

        stack.push(123);
        int popped = stack.pop();

        assertThat(popped, is(123));
    }

    @Test
    public void pushingAnElementShouldAllowYouToTopItManyTimes() {
        final Stack<Integer> stack = new Stack<>();

        stack.push(123);
        int top = stack.top();
        int topAgain = stack.top();

        assertThat(top, is(123));
        assertThat(topAgain, is(123));
    }

    @Test
    public void poppingShouldAlwaysReturnTheLastElement() {
        final Stack<Integer> stack = new Stack<>();

        stack.push(111);
        stack.push(123);
        int top = stack.top();
        int topAgain = stack.top();

        assertThat(top, is(123));
        assertThat(topAgain, is(123));
    }

    @Test
    public void emptyStackHasSizeZero() {
        final Stack<Integer> stack = new Stack<>();
        assertThat(stack.size(), is(0));
    }

    @Test
    public void stackWithOneElementHasSizeOne() {
        final Stack<Integer> stack = new Stack<>();
        stack.push(123);
        assertThat(stack.size(), is(1));
    }

    @Test
    public void stackWithThreeElementsHasSizeThree() {
        final Stack<Integer> stack = new Stack<>();
        stack.push(1234);
        stack.push(4567);
        stack.push(1234);

        assertThat(stack.size(), is(3));
    }

    @Test
    public void testEverythingLmao() {
        final Stack<String> stack = new Stack<>();

        assertThat(stack.isEmpty(), is(true));
        assertThat(stack.size(), is(0));
        assertThrows(EmptyStackException.class, stack::pop);
        assertThrows(EmptyStackException.class, stack::top);

        stack.push("hello");

        assertThat(stack.isEmpty(), is(false));
        assertThat(stack.size(), is(1));
        assertThat(stack.top(), is("hello"));

        stack.push("world!");

        assertThat(stack.isEmpty(), is(false));
        assertThat(stack.size(), is(2));
        assertThat(stack.top(), is("world!"));

        assertThat(stack.pop(), is("world!"));

        assertThat(stack.isEmpty(), is(false));
        assertThat(stack.size(), is(1));
        assertThat(stack.top(), is("hello"));

        assertThat(stack.pop(), is("hello"));

        assertThat(stack.isEmpty(), is(true));
        assertThat(stack.size(), is(0));
        assertThrows(EmptyStackException.class, stack::pop);
        assertThrows(EmptyStackException.class, stack::top);
    }
}
