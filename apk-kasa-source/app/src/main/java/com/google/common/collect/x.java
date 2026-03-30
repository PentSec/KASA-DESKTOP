package com.google.common.collect;

/* JADX INFO: compiled from: ForwardingObject.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {
    protected x() {
    }

    protected abstract Object delegate();

    public String toString() {
        return delegate().toString();
    }
}
