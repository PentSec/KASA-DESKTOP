package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Hasher.java */
/* JADX INFO: loaded from: classes2.dex */
public interface e extends i {
    e a(int i11);

    e b(long l11);

    <T> e c(T instance, Funnel<? super T> funnel);

    e d(CharSequence charSequence);

    e e(byte[] bytes, int off, int len);

    e f(ByteBuffer bytes);

    e g(CharSequence charSequence, Charset charset);

    HashCode hash();
}
