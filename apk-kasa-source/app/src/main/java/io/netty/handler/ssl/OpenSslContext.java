package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import java.security.cert.Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class OpenSslContext extends ReferenceCountedOpenSslContext {
    OpenSslContext(Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, ApplicationProtocolConfig applicationProtocolConfig, long j11, long j12, int i11, Certificate[] certificateArr, ClientAuth clientAuth, String[] strArr, boolean z11, boolean z12) throws SSLException {
        super(iterable, cipherSuiteFilter, applicationProtocolConfig, j11, j12, i11, certificateArr, clientAuth, strArr, z11, z12, false);
    }

    protected final void finalize() throws Throwable {
        super.finalize();
        OpenSsl.releaseIfNeeded(this);
    }

    @Override // io.netty.handler.ssl.ReferenceCountedOpenSslContext
    final SSLEngine newEngine0(ByteBufAllocator byteBufAllocator, String str, int i11, boolean z11) {
        return new OpenSslEngine(this, byteBufAllocator, str, i11, z11);
    }

    OpenSslContext(Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, OpenSslApplicationProtocolNegotiator openSslApplicationProtocolNegotiator, long j11, long j12, int i11, Certificate[] certificateArr, ClientAuth clientAuth, String[] strArr, boolean z11, boolean z12) throws SSLException {
        super(iterable, cipherSuiteFilter, openSslApplicationProtocolNegotiator, j11, j12, i11, certificateArr, clientAuth, strArr, z11, z12, false);
    }
}
