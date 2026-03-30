package com.google.android.exoplayer2.mediacodec;

import androidx.annotation.IntRange;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BatchBuffer.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends DecoderInputBuffer {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4851i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4852k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4853o;

    public i() {
        super(2);
        this.f4853o = 32;
    }

    private boolean p(DecoderInputBuffer buffer) {
        ByteBuffer byteBuffer;
        if (!u()) {
            return true;
        }
        if (this.f4852k >= this.f4853o || buffer.isDecodeOnly() != isDecodeOnly()) {
            return false;
        }
        ByteBuffer byteBuffer2 = buffer.f4383b;
        return byteBuffer2 == null || (byteBuffer = this.f4383b) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer, com.google.android.exoplayer2.decoder.a
    public void clear() {
        super.clear();
        this.f4852k = 0;
    }

    public boolean n(DecoderInputBuffer buffer) {
        com.google.android.exoplayer2.util.a.a(!buffer.i());
        com.google.android.exoplayer2.util.a.a(!buffer.hasSupplementalData());
        com.google.android.exoplayer2.util.a.a(!buffer.isEndOfStream());
        if (!p(buffer)) {
            return false;
        }
        int i11 = this.f4852k;
        this.f4852k = i11 + 1;
        if (i11 == 0) {
            this.f4385d = buffer.f4385d;
            if (buffer.isKeyFrame()) {
                setFlags(1);
            }
        }
        if (buffer.isDecodeOnly()) {
            setFlags(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = buffer.f4383b;
        if (byteBuffer != null) {
            g(byteBuffer.remaining());
            this.f4383b.put(byteBuffer);
        }
        this.f4851i = buffer.f4385d;
        return true;
    }

    public long q() {
        return this.f4385d;
    }

    public long r() {
        return this.f4851i;
    }

    public int t() {
        return this.f4852k;
    }

    public boolean u() {
        return this.f4852k > 0;
    }

    public void v(@IntRange(from = 1) int maxSampleCount) {
        com.google.android.exoplayer2.util.a.a(maxSampleCount > 0);
        this.f4853o = maxSampleCount;
    }
}
