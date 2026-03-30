package com.google.common.hash;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: AbstractHasher.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class b implements e {
    b() {
    }

    @Override // com.google.common.hash.e
    public <T> e c(T instance, Funnel<? super T> funnel) {
        funnel.funnel(instance, this);
        return this;
    }

    @Override // com.google.common.hash.e
    public e d(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            i(charSequence.charAt(i11));
        }
        return this;
    }

    @Override // com.google.common.hash.e
    public abstract e e(byte[] bytes, int off, int len);

    @Override // com.google.common.hash.e
    public e g(CharSequence charSequence, Charset charset) {
        return h(charSequence.toString().getBytes(charset));
    }

    public e h(byte[] bytes) {
        return e(bytes, 0, bytes.length);
    }

    public abstract e i(char c11);
}
