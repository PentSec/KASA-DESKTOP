package com.google.common.hash;

import com.google.common.base.l;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: AbstractStreamingHasher.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f7860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7862c;

    protected c(int chunkSize) {
        this(chunkSize, chunkSize);
    }

    private void k() {
        g.a(this.f7860a);
        while (this.f7860a.remaining() >= this.f7862c) {
            m(this.f7860a);
        }
        this.f7860a.compact();
    }

    private void l() {
        if (this.f7860a.remaining() < 8) {
            k();
        }
    }

    private e o(ByteBuffer readBuffer) {
        if (readBuffer.remaining() <= this.f7860a.remaining()) {
            this.f7860a.put(readBuffer);
            l();
            return this;
        }
        int iPosition = this.f7861b - this.f7860a.position();
        for (int i11 = 0; i11 < iPosition; i11++) {
            this.f7860a.put(readBuffer.get());
        }
        k();
        while (readBuffer.remaining() >= this.f7862c) {
            m(readBuffer);
        }
        this.f7860a.put(readBuffer);
        return this;
    }

    @Override // com.google.common.hash.e
    public final e a(int i11) {
        this.f7860a.putInt(i11);
        l();
        return this;
    }

    @Override // com.google.common.hash.e
    public final e b(long l11) {
        this.f7860a.putLong(l11);
        l();
        return this;
    }

    @Override // com.google.common.hash.b, com.google.common.hash.e
    public final e e(byte[] bytes, int off, int len) {
        return o(ByteBuffer.wrap(bytes, off, len).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // com.google.common.hash.e
    public final e f(ByteBuffer readBuffer) {
        ByteOrder byteOrderOrder = readBuffer.order();
        try {
            readBuffer.order(ByteOrder.LITTLE_ENDIAN);
            return o(readBuffer);
        } finally {
            readBuffer.order(byteOrderOrder);
        }
    }

    @Override // com.google.common.hash.e
    public final HashCode hash() {
        k();
        g.a(this.f7860a);
        if (this.f7860a.remaining() > 0) {
            n(this.f7860a);
            ByteBuffer byteBuffer = this.f7860a;
            g.b(byteBuffer, byteBuffer.limit());
        }
        return j();
    }

    @Override // com.google.common.hash.b
    public final e i(char c11) {
        this.f7860a.putChar(c11);
        l();
        return this;
    }

    protected abstract HashCode j();

    protected abstract void m(ByteBuffer bb2);

    protected abstract void n(ByteBuffer bb2);

    protected c(int chunkSize, int bufferSize) {
        l.d(bufferSize % chunkSize == 0);
        this.f7860a = ByteBuffer.allocate(bufferSize + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f7861b = bufferSize;
        this.f7862c = chunkSize;
    }
}
