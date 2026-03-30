package com.google.mlkit.common.sdkinternal;

import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t extends ThreadLocal<Deque<Runnable>> {
    t() {
    }

    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Deque<Runnable> initialValue() {
        return new ArrayDeque();
    }
}
