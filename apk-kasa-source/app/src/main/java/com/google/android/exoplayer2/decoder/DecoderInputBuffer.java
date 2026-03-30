package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class DecoderInputBuffer extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public ByteBuffer f4383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ByteBuffer f4386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4388g;

    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public InsufficientCapacityException(int currentCapacity, int requiredCapacity) {
            StringBuilder sb2 = new StringBuilder(44);
            sb2.append("Buffer too small (");
            sb2.append(currentCapacity);
            sb2.append(" < ");
            sb2.append(requiredCapacity);
            sb2.append(")");
            super(sb2.toString());
            this.currentCapacity = currentCapacity;
            this.requiredCapacity = requiredCapacity;
        }
    }

    public DecoderInputBuffer(int bufferReplacementMode) {
        this(bufferReplacementMode, 0);
    }

    private ByteBuffer f(int requiredCapacity) {
        int i11 = this.f4387f;
        if (i11 == 1) {
            return ByteBuffer.allocate(requiredCapacity);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(requiredCapacity);
        }
        ByteBuffer byteBuffer = this.f4383b;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), requiredCapacity);
    }

    public static DecoderInputBuffer k() {
        return new DecoderInputBuffer(0);
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f4383b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f4386e;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f4384c = false;
    }

    public void g(int length) {
        int i11 = length + this.f4388g;
        ByteBuffer byteBuffer = this.f4383b;
        if (byteBuffer == null) {
            this.f4383b = f(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f4383b = byteBuffer;
            return;
        }
        ByteBuffer byteBufferF = f(i12);
        byteBufferF.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferF.put(byteBuffer);
        }
        this.f4383b = byteBufferF;
    }

    public final void h() {
        ByteBuffer byteBuffer = this.f4383b;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f4386e;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean i() {
        return getFlag(1073741824);
    }

    public void l(int length) {
        ByteBuffer byteBuffer = this.f4386e;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            this.f4386e = ByteBuffer.allocate(length);
        } else {
            this.f4386e.clear();
        }
    }

    public DecoderInputBuffer(int bufferReplacementMode, int paddingSize) {
        this.f4382a = new b();
        this.f4387f = bufferReplacementMode;
        this.f4388g = paddingSize;
    }
}
