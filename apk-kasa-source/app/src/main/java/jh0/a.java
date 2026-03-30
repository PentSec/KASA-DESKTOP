package jh0;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: AggregateTranslator.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b[] f80009b;

    public a(b... bVarArr) {
        this.f80009b = (b[]) org.apache.commons.lang3.a.d(bVarArr);
    }

    @Override // jh0.b
    public int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
        for (b bVar : this.f80009b) {
            int iB = bVar.b(charSequence, i11, writer);
            if (iB != 0) {
                return iB;
            }
        }
        return 0;
    }
}
