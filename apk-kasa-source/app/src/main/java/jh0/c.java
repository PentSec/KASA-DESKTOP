package jh0;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: CodePointTranslator.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class c extends b {
    @Override // jh0.b
    public final int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
        return f(Character.codePointAt(charSequence, i11), writer) ? 1 : 0;
    }

    public abstract boolean f(int i11, Writer writer) throws IOException;
}
