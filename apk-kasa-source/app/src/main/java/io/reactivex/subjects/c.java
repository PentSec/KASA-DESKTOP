package io.reactivex.subjects;

import ze0.q;
import ze0.v;

/* JADX INFO: compiled from: Subject.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c<T> extends q<T> implements v<T> {
    public abstract boolean t1();

    public abstract boolean u1();

    public final c<T> v1() {
        return this instanceof b ? this : new b(this);
    }
}
