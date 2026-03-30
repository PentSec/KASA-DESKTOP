package com.tplinkra.network.transport.tcp;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface Framer {
    byte[] a() throws IOException;

    void b(byte[] bArr, OutputStream outputStream) throws IOException;
}
