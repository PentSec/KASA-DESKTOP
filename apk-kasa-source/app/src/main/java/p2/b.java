package p2;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import k2.i;

/* JADX INFO: compiled from: EbmlProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    void a(int id2) throws ParserException;

    void b(int id2, double value) throws ParserException;

    void c(int id2, long value) throws ParserException;

    void d(int id2, int contentsSize, i input) throws IOException;

    void e(int id2, String value) throws ParserException;

    void f(int id2, long contentPosition, long contentSize) throws ParserException;

    int g(int id2);

    boolean h(int id2);
}
