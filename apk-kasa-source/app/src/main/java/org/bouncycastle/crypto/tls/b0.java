package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected short f85057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected short f85058b;

    public b0(short s11, short s12) {
        if (!i1.T(s11)) {
            throw new IllegalArgumentException("'hash' should be a uint8");
        }
        if (!i1.T(s12)) {
            throw new IllegalArgumentException("'signature' should be a uint8");
        }
        if (s12 == 0) {
            throw new IllegalArgumentException("'signature' MUST NOT be \"anonymous\"");
        }
        this.f85057a = s11;
        this.f85058b = s12;
    }

    public void a(OutputStream outputStream) throws IOException {
        i1.E0(b(), outputStream);
        i1.E0(c(), outputStream);
    }

    public short b() {
        return this.f85057a;
    }

    public short c() {
        return this.f85058b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return b0Var.b() == b() && b0Var.c() == c();
    }

    public int hashCode() {
        return (b() << 16) | c();
    }
}
