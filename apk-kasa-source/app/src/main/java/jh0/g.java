package jh0;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: NumericEntityEscaper.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f80025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f80026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80027d;

    private g(int i11, int i12, boolean z11) {
        this.f80025b = i11;
        this.f80026c = i12;
        this.f80027d = z11;
    }

    public static g g(int i11, int i12) {
        return new g(i11, i12, true);
    }

    @Override // jh0.c
    public boolean f(int i11, Writer writer) throws IOException {
        if (this.f80027d) {
            if (i11 < this.f80025b || i11 > this.f80026c) {
                return false;
            }
        } else if (i11 >= this.f80025b && i11 <= this.f80026c) {
            return false;
        }
        writer.write("&#");
        writer.write(Integer.toString(i11, 10));
        writer.write(59);
        return true;
    }
}
