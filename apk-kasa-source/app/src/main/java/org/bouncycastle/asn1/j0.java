package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
class j0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f84924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f84925b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f84926c;

    j0(u uVar) {
        this.f84924a = uVar;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        o oVar;
        if (this.f84926c == null) {
            if (!this.f84925b || (oVar = (o) this.f84924a.b()) == null) {
                return -1;
            }
            this.f84925b = false;
            this.f84926c = oVar.b();
        }
        while (true) {
            int i11 = this.f84926c.read();
            if (i11 >= 0) {
                return i11;
            }
            o oVar2 = (o) this.f84924a.b();
            if (oVar2 == null) {
                this.f84926c = null;
                return -1;
            }
            this.f84926c = oVar2.b();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        o oVar;
        int i13 = 0;
        if (this.f84926c == null) {
            if (!this.f84925b || (oVar = (o) this.f84924a.b()) == null) {
                return -1;
            }
            this.f84925b = false;
            this.f84926c = oVar.b();
        }
        while (true) {
            int i14 = this.f84926c.read(bArr, i11 + i13, i12 - i13);
            if (i14 >= 0) {
                i13 += i14;
                if (i13 == i12) {
                    return i13;
                }
            } else {
                o oVar2 = (o) this.f84924a.b();
                if (oVar2 == null) {
                    this.f84926c = null;
                    if (i13 < 1) {
                        return -1;
                    }
                    return i13;
                }
                this.f84926c = oVar2.b();
            }
        }
    }
}
