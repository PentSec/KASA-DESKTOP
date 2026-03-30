package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes8.dex */
class q extends ByteArrayOutputStream {
    q() {
    }

    void a(org.bouncycastle.crypto.g gVar) {
        gVar.update(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count);
    }
}
