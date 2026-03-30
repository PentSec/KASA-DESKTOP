package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: SimpleOutputBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a<h> f4431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public ByteBuffer f4432b;

    public h(f.a<h> owner) {
        this.f4431a = owner;
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f4432b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public ByteBuffer f(long timeUs, int size) {
        this.timeUs = timeUs;
        ByteBuffer byteBuffer = this.f4432b;
        if (byteBuffer == null || byteBuffer.capacity() < size) {
            this.f4432b = ByteBuffer.allocateDirect(size).order(ByteOrder.nativeOrder());
        }
        this.f4432b.position(0);
        this.f4432b.limit(size);
        return this.f4432b;
    }

    @Override // com.google.android.exoplayer2.decoder.f
    public void release() {
        this.f4431a.a(this);
    }
}
