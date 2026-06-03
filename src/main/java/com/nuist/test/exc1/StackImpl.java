package com.nuist.test.exc1;

import java.util.LinkedList;

public class StackImpl<E> implements  Stack{
    private LinkedList<E> stack;
    public StackImpl(){
        stack = new LinkedList<>();
    }
    @Override
    public Object peekLast() {
        return stack.peekLast();
    }

    @Override
    public Object pollLast() {
        return stack.pollLast();
    }

    @Override
    public void push(Object o) {
        stack.addLast((E) o);
    }
}
