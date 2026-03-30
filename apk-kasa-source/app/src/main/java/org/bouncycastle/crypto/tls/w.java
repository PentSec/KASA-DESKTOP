package org.bouncycastle.crypto.tls;

import io.netty.handler.codec.dns.DnsRecord;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f85201c = new w(768, "SSL 3.0");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f85202d = new w(769, "TLS 1.0");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f85203e = new w(770, "TLS 1.1");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f85204f = new w(771, "TLS 1.2");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w f85205g = new w(65279, "DTLS 1.0");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w f85206h = new w(65277, "DTLS 1.2");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f85208b;

    private w(int i11, String str) {
        this.f85207a = i11 & 65535;
        this.f85208b = str;
    }

    public static w b(int i11, int i12) throws IOException {
        String str;
        if (i11 != 3) {
            if (i11 != 254) {
                throw new TlsFatalAlert((short) 47);
            }
            switch (i12) {
                case 253:
                    return f85206h;
                case DnsRecord.CLASS_NONE /* 254 */:
                    throw new TlsFatalAlert((short) 47);
                case 255:
                    return f85205g;
                default:
                    str = "DTLS";
                    break;
            }
        } else {
            if (i12 == 0) {
                return f85201c;
            }
            if (i12 == 1) {
                return f85202d;
            }
            if (i12 == 2) {
                return f85203e;
            }
            if (i12 == 3) {
                return f85204f;
            }
            str = SSLSocketFactoryFactory.DEFAULT_PROTOCOL;
        }
        return f(i11, i12, str);
    }

    private static w f(int i11, int i12, String str) throws IOException {
        i1.k(i11);
        i1.k(i12);
        int i13 = (i11 << 8) | i12;
        return new w(i13, str + " 0x" + org.bouncycastle.util.i.j(Integer.toHexString(65536 | i13).substring(1)));
    }

    public boolean a(w wVar) {
        return wVar != null && this.f85207a == wVar.f85207a;
    }

    public w c() {
        return !g() ? this : this == f85205g ? f85203e : f85204f;
    }

    public int d() {
        return this.f85207a >> 8;
    }

    public int e() {
        return this.f85207a & 255;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof w) && a((w) obj));
    }

    public boolean g() {
        return d() == 254;
    }

    public boolean h(w wVar) {
        if (d() != wVar.d()) {
            return false;
        }
        int iE = wVar.e() - e();
        if (g()) {
            if (iE > 0) {
                return false;
            }
        } else if (iE < 0) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f85207a;
    }

    public boolean i() {
        return this == f85201c;
    }

    public String toString() {
        return this.f85208b;
    }
}
