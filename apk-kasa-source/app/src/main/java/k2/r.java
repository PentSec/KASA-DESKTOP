package k2;

import java.io.IOException;

/* JADX INFO: compiled from: ForwardingExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f80544a;

    public r(i input) {
        this.f80544a = input;
    }

    @Override // k2.i
    public boolean c(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException {
        return this.f80544a.c(target, offset, length, allowEndOfInput);
    }

    @Override // k2.i
    public int d(int length) throws IOException {
        return this.f80544a.d(length);
    }

    @Override // k2.i
    public int e(byte[] target, int offset, int length) throws IOException {
        return this.f80544a.e(target, offset, length);
    }

    @Override // k2.i
    public void g(byte[] target, int offset, int length) throws IOException {
        this.f80544a.g(target, offset, length);
    }

    @Override // k2.i
    public long getLength() {
        return this.f80544a.getLength();
    }

    @Override // k2.i
    public long getPosition() {
        return this.f80544a.getPosition();
    }

    @Override // k2.i
    public boolean h(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException {
        return this.f80544a.h(target, offset, length, allowEndOfInput);
    }

    @Override // k2.i
    public void i() {
        this.f80544a.i();
    }

    @Override // k2.i
    public long j() {
        return this.f80544a.j();
    }

    @Override // k2.i
    public void k(int length) throws IOException {
        this.f80544a.k(length);
    }

    @Override // k2.i
    public void l(int length) throws IOException {
        this.f80544a.l(length);
    }

    @Override // k2.i
    public boolean m(int length, boolean allowEndOfInput) throws IOException {
        return this.f80544a.m(length, allowEndOfInput);
    }

    @Override // k2.i, s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        return this.f80544a.read(buffer, offset, length);
    }

    @Override // k2.i
    public void readFully(byte[] target, int offset, int length) throws IOException {
        this.f80544a.readFully(target, offset, length);
    }
}
