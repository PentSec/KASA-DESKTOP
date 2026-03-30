package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: HandlerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: compiled from: HandlerWrapper.java */
    public interface a {
        void a();
    }

    a a(int what);

    boolean b(int what);

    a c(int what, @Nullable Object obj);

    void d(@Nullable Object token);

    a e(int what, int arg1, int arg2);

    boolean f(a message);

    a g(int what, int arg1, int arg2, @Nullable Object obj);

    boolean h(Runnable runnable);

    boolean i(int what);

    boolean j(int what, long uptimeMs);

    void k(int what);
}
