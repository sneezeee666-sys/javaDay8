package com.nuist.test.exc1;

//栈 先进后出 FI FO
//从尾取 从尾加 从未查看
public interface Stack<E> {
     E  pollLast();
     void push(E e);
     E peekLast();
}
