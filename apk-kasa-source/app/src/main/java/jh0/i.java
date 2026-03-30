package jh0;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: UnicodeEscaper.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class i extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f80028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f80029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80030d;

    protected i(int i11, int i12, boolean z11) {
        this.f80028b = i11;
        this.f80029c = i12;
        this.f80030d = z11;
    }

    @Override // jh0.c
    public boolean f(int i11, Writer writer) throws IOException {
        if (this.f80030d) {
            if (i11 < this.f80028b || i11 > this.f80029c) {
                return false;
            }
        } else if (i11 >= this.f80028b && i11 <= this.f80029c) {
            return false;
        }
        if (i11 > 65535) {
            writer.write(g(i11));
            return true;
        }
        writer.write("\\u");
        char[] cArr = b.f80010a;
        writer.write(cArr[(i11 >> 12) & 15]);
        writer.write(cArr[(i11 >> 8) & 15]);
        writer.write(cArr[(i11 >> 4) & 15]);
        writer.write(cArr[i11 & 15]);
        return true;
    }

    protected String g(int i11) {
        throw null;
    }
}
