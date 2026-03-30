package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: classes.dex */
public abstract class PrimitiveArrayBuilder<T> {
    protected Node<T> _bufferHead;
    protected Node<T> _bufferTail;
    protected int _bufferedEntryCount;
    protected T _freeBuffer;

    static final class Node<T> {
        final T _data;
        final int _dataLength;
        Node<T> _next;

        public Node(T t11, int i11) {
            this._data = t11;
            this._dataLength = i11;
        }

        public int copyData(T t11, int i11) {
            System.arraycopy(this._data, 0, t11, i11, this._dataLength);
            return i11 + this._dataLength;
        }

        public T getData() {
            return this._data;
        }

        public void linkNext(Node<T> node) {
            if (this._next != null) {
                throw new IllegalStateException();
            }
            this._next = node;
        }

        public Node<T> next() {
            return this._next;
        }
    }

    protected PrimitiveArrayBuilder() {
    }

    protected abstract T _constructArray(int i11);

    protected void _reset() {
        Node<T> node = this._bufferTail;
        if (node != null) {
            this._freeBuffer = node.getData();
        }
        this._bufferTail = null;
        this._bufferHead = null;
        this._bufferedEntryCount = 0;
    }

    public final T appendCompletedChunk(T t11, int i11) {
        Node<T> node = new Node<>(t11, i11);
        if (this._bufferHead == null) {
            this._bufferTail = node;
            this._bufferHead = node;
        } else {
            this._bufferTail.linkNext(node);
            this._bufferTail = node;
        }
        this._bufferedEntryCount += i11;
        return _constructArray(i11 < 16384 ? i11 + i11 : i11 + (i11 >> 2));
    }

    public int bufferedSize() {
        return this._bufferedEntryCount;
    }

    public T completeAndClearBuffer(T t11, int i11) {
        int i12 = this._bufferedEntryCount + i11;
        T t_constructArray = _constructArray(i12);
        int iCopyData = 0;
        for (Node<T> next = this._bufferHead; next != null; next = next.next()) {
            iCopyData = next.copyData(t_constructArray, iCopyData);
        }
        System.arraycopy(t11, 0, t_constructArray, iCopyData, i11);
        int i13 = iCopyData + i11;
        if (i13 == i12) {
            return t_constructArray;
        }
        throw new IllegalStateException("Should have gotten " + i12 + " entries, got " + i13);
    }

    public T resetAndStart() {
        _reset();
        T t11 = this._freeBuffer;
        return t11 == null ? _constructArray(12) : t11;
    }
}
