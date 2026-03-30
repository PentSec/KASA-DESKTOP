package org.apache.commons.collections4;

import java.util.ArrayList;
import java.util.EmptyStackException;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class ArrayStack<E> extends ArrayList<E> {
    private static final long serialVersionUID = 2130079159931574599L;

    public ArrayStack() {
    }

    public boolean empty() {
        return isEmpty();
    }

    public E peek() throws EmptyStackException {
        int size = size();
        if (size > 0) {
            return get(size - 1);
        }
        throw new EmptyStackException();
    }

    public E pop() throws EmptyStackException {
        int size = size();
        if (size > 0) {
            return remove(size - 1);
        }
        throw new EmptyStackException();
    }

    public E push(E e11) {
        add(e11);
        return e11;
    }

    public int search(Object obj) {
        int i11 = 1;
        int size = size() - 1;
        while (size >= 0) {
            E e11 = get(size);
            if ((obj == null && e11 == null) || (obj != null && obj.equals(e11))) {
                return i11;
            }
            size--;
            i11++;
        }
        return -1;
    }

    public ArrayStack(int i11) {
        super(i11);
    }

    public E peek(int i11) throws EmptyStackException {
        int size = (size() - i11) - 1;
        if (size >= 0) {
            return get(size);
        }
        throw new EmptyStackException();
    }
}
