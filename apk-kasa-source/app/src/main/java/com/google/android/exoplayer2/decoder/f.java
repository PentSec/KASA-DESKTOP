package com.google.android.exoplayer2.decoder;

/* JADX INFO: compiled from: OutputBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends com.google.android.exoplayer2.decoder.a {
    public int skippedOutputBufferCount;
    public long timeUs;

    /* JADX INFO: compiled from: OutputBuffer.java */
    public interface a<S extends f> {
        void a(S outputBuffer);
    }

    public abstract void release();
}
