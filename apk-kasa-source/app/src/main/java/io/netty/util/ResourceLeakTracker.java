package io.netty.util;

/* JADX INFO: loaded from: classes7.dex */
public interface ResourceLeakTracker<T> {
    boolean close(T t11);

    void record();

    void record(Object obj);
}
