package jh0;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: UnicodeUnpairedSurrogateRemover.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class k extends c {
    @Override // jh0.c
    public boolean f(int i11, Writer writer) throws IOException {
        return i11 >= 55296 && i11 <= 57343;
    }
}
