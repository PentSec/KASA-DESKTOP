package io.netty.util.internal;

import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
public interface PriorityQueue<T> extends Queue<T> {
    void clearIgnoringIndexes();

    boolean containsTyped(T t11);

    void priorityChanged(T t11);

    boolean removeTyped(T t11);
}
