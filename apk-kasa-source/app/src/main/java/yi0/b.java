package yi0;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

/* JADX INFO: loaded from: classes8.dex */
class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Signature f93388a;

    b(Signature signature) {
        this.f93388a = signature;
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        try {
            this.f93388a.update((byte) i11);
        } catch (SignatureException e11) {
            throw new IOException(e11.getMessage());
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f93388a.update(bArr);
        } catch (SignatureException e11) {
            throw new IOException(e11.getMessage());
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        try {
            this.f93388a.update(bArr, i11, i12);
        } catch (SignatureException e11) {
            throw new IOException(e11.getMessage());
        }
    }
}
