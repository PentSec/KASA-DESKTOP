package com.google.common.hash;

import com.google.common.base.l;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: AbstractHashFunction.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a implements d {
    a() {
    }

    public HashCode hashBytes(byte[] input) {
        return hashBytes(input, 0, input.length);
    }

    public HashCode hashInt(int input) {
        return newHasher(4).a(input).hash();
    }

    public HashCode hashLong(long input) {
        return newHasher(8).b(input).hash();
    }

    @Override // com.google.common.hash.d
    public <T> HashCode hashObject(T instance, Funnel<? super T> funnel) {
        return newHasher().c(instance, funnel).hash();
    }

    public HashCode hashString(CharSequence input, Charset charset) {
        return newHasher().g(input, charset).hash();
    }

    public HashCode hashUnencodedChars(CharSequence input) {
        return newHasher(input.length() * 2).d(input).hash();
    }

    public e newHasher(int expectedInputSize) {
        l.f(expectedInputSize >= 0, "expectedInputSize must be >= 0 but was %s", expectedInputSize);
        return newHasher();
    }

    public HashCode hashBytes(byte[] input, int off, int len) {
        l.v(off, off + len, input.length);
        return newHasher(len).e(input, off, len).hash();
    }

    public HashCode hashBytes(ByteBuffer input) {
        return newHasher(input.remaining()).f(input).hash();
    }
}
