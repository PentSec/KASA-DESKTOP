package k2;

import java.io.IOException;

/* JADX INFO: compiled from: ExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
public interface i extends s3.f {
    boolean c(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException;

    int d(int length) throws IOException;

    int e(byte[] target, int offset, int length) throws IOException;

    void g(byte[] target, int offset, int length) throws IOException;

    long getLength();

    long getPosition();

    boolean h(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException;

    void i();

    long j();

    void k(int length) throws IOException;

    void l(int length) throws IOException;

    boolean m(int length, boolean allowEndOfInput) throws IOException;

    @Override // s3.f
    int read(byte[] buffer, int offset, int length) throws IOException;

    void readFully(byte[] target, int offset, int length) throws IOException;
}
