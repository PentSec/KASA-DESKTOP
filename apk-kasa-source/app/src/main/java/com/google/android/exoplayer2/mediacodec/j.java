package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.k0;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: C2Mp3TimestampTracker.java */
/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f4854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4856c;

    j() {
    }

    private long a(Format format) {
        return (this.f4854a * 1000000) / ((long) format.P);
    }

    public void b() {
        this.f4854a = 0L;
        this.f4855b = 0L;
        this.f4856c = false;
    }

    public long c(Format format, DecoderInputBuffer buffer) {
        if (this.f4856c) {
            return buffer.f4385d;
        }
        ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(buffer.f4383b);
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = (i11 << 8) | (byteBuffer.get(i12) & 255);
        }
        int iM = k0.m(i11);
        if (iM == -1) {
            this.f4856c = true;
            com.google.android.exoplayer2.util.s.h("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return buffer.f4385d;
        }
        if (this.f4854a != 0) {
            long jA = a(format);
            this.f4854a += (long) iM;
            return this.f4855b + jA;
        }
        long j11 = buffer.f4385d;
        this.f4855b = j11;
        this.f4854a = ((long) iM) - 529;
        return j11;
    }
}
