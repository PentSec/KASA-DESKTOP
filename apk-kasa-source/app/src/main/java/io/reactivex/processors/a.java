package io.reactivex.processors;

import ze0.h;
import ze0.k;

/* JADX INFO: compiled from: FlowableProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T> extends h<T> implements uk0.b, k<T> {
    public final a<T> N() {
        return this instanceof b ? this : new b(this);
    }
}
