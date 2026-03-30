package io.netty.util;

/* JADX INFO: loaded from: classes7.dex */
public interface Attribute<T> {
    boolean compareAndSet(T t11, T t12);

    T get();

    @Deprecated
    T getAndRemove();

    T getAndSet(T t11);

    AttributeKey<T> key();

    @Deprecated
    void remove();

    void set(T t11);

    T setIfAbsent(T t11);
}
