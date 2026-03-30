package com.google.common.hash;

/* JADX INFO: compiled from: HashFunction.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d {
    <T> HashCode hashObject(T instance, Funnel<? super T> funnel);

    e newHasher();
}
