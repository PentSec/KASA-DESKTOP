package k2;

import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s3.f f80504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f80505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f80506d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80509g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f80507e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f80503a = new byte[4096];

    public e(s3.f dataReader, long position, long length) {
        this.f80504b = dataReader;
        this.f80506d = position;
        this.f80505c = length;
    }

    private void n(int bytesRead) {
        if (bytesRead != -1) {
            this.f80506d += (long) bytesRead;
        }
    }

    private void o(int length) {
        int i11 = this.f80508f + length;
        byte[] bArr = this.f80507e;
        if (i11 > bArr.length) {
            this.f80507e = Arrays.copyOf(this.f80507e, s0.q(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int p(byte[] target, int offset, int length) {
        int i11 = this.f80509g;
        if (i11 == 0) {
            return 0;
        }
        int iMin = Math.min(i11, length);
        System.arraycopy(this.f80507e, 0, target, offset, iMin);
        t(iMin);
        return iMin;
    }

    private int q(byte[] target, int offset, int length, int bytesAlreadyRead, boolean allowEndOfInput) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i11 = this.f80504b.read(target, offset + bytesAlreadyRead, length - bytesAlreadyRead);
        if (i11 != -1) {
            return bytesAlreadyRead + i11;
        }
        if (bytesAlreadyRead == 0 && allowEndOfInput) {
            return -1;
        }
        throw new EOFException();
    }

    private int r(int length) {
        int iMin = Math.min(this.f80509g, length);
        t(iMin);
        return iMin;
    }

    private void t(int bytesConsumed) {
        int i11 = this.f80509g - bytesConsumed;
        this.f80509g = i11;
        this.f80508f = 0;
        byte[] bArr = this.f80507e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, bytesConsumed, bArr2, 0, i11);
        this.f80507e = bArr2;
    }

    @Override // k2.i
    public boolean c(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException {
        int iP = p(target, offset, length);
        while (iP < length && iP != -1) {
            iP = q(target, offset, length, iP, allowEndOfInput);
        }
        n(iP);
        return iP != -1;
    }

    @Override // k2.i
    public int d(int length) throws IOException {
        int iR = r(length);
        if (iR == 0) {
            byte[] bArr = this.f80503a;
            iR = q(bArr, 0, Math.min(length, bArr.length), 0, true);
        }
        n(iR);
        return iR;
    }

    @Override // k2.i
    public int e(byte[] target, int offset, int length) throws IOException {
        int iMin;
        o(length);
        int i11 = this.f80509g;
        int i12 = this.f80508f;
        int i13 = i11 - i12;
        if (i13 == 0) {
            iMin = q(this.f80507e, i12, length, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f80509g += iMin;
        } else {
            iMin = Math.min(length, i13);
        }
        System.arraycopy(this.f80507e, this.f80508f, target, offset, iMin);
        this.f80508f += iMin;
        return iMin;
    }

    @Override // k2.i
    public void g(byte[] target, int offset, int length) throws IOException {
        h(target, offset, length, false);
    }

    @Override // k2.i
    public long getLength() {
        return this.f80505c;
    }

    @Override // k2.i
    public long getPosition() {
        return this.f80506d;
    }

    @Override // k2.i
    public boolean h(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException {
        if (!m(length, allowEndOfInput)) {
            return false;
        }
        System.arraycopy(this.f80507e, this.f80508f - length, target, offset, length);
        return true;
    }

    @Override // k2.i
    public void i() {
        this.f80508f = 0;
    }

    @Override // k2.i
    public long j() {
        return this.f80506d + ((long) this.f80508f);
    }

    @Override // k2.i
    public void k(int length) throws IOException {
        m(length, false);
    }

    @Override // k2.i
    public void l(int length) throws IOException {
        s(length, false);
    }

    @Override // k2.i
    public boolean m(int length, boolean allowEndOfInput) throws IOException {
        o(length);
        int iQ = this.f80509g - this.f80508f;
        while (iQ < length) {
            iQ = q(this.f80507e, this.f80508f, length, iQ, allowEndOfInput);
            if (iQ == -1) {
                return false;
            }
            this.f80509g = this.f80508f + iQ;
        }
        this.f80508f += length;
        return true;
    }

    @Override // k2.i, s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int iP = p(buffer, offset, length);
        if (iP == 0) {
            iP = q(buffer, offset, length, 0, true);
        }
        n(iP);
        return iP;
    }

    @Override // k2.i
    public void readFully(byte[] target, int offset, int length) throws IOException {
        c(target, offset, length, false);
    }

    public boolean s(int length, boolean allowEndOfInput) throws IOException {
        int iR = r(length);
        while (iR < length && iR != -1) {
            iR = q(this.f80503a, -iR, Math.min(length, this.f80503a.length + iR), iR, allowEndOfInput);
        }
        n(iR);
        return iR != -1;
    }
}
