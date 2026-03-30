package k2;

import java.io.IOException;

/* JADX INFO: compiled from: Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public interface h {
    void a(long position, long timeUs);

    void b(j output);

    boolean c(i input) throws IOException;

    int f(i input, v seekPosition) throws IOException;

    void release();
}
