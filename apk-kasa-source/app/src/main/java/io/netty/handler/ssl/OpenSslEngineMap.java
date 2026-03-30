package io.netty.handler.ssl;

/* JADX INFO: loaded from: classes7.dex */
interface OpenSslEngineMap {
    void add(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine);

    ReferenceCountedOpenSslEngine get(long j11);

    ReferenceCountedOpenSslEngine remove(long j11);
}
