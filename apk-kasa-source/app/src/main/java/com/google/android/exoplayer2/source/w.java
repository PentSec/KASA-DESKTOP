package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: SequenceableLoader.java */
/* JADX INFO: loaded from: classes.dex */
public interface w {

    /* JADX INFO: compiled from: SequenceableLoader.java */
    public interface a<T extends w> {
        void m(T source);
    }

    boolean a();

    boolean c(long positionUs);

    long d();

    void e(long positionUs);

    long f();
}
