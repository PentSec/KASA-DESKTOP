package dh0;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ByteArrayOutputStream.java */
/* JADX INFO: loaded from: classes8.dex */
public class a extends OutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f74721g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<byte[]> f74722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f74723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f74724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f74725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f74726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f74727f;

    public a() {
        this(1024);
    }

    private void a(int i11) {
        if (this.f74723b < this.f74722a.size() - 1) {
            this.f74724c += this.f74725d.length;
            int i12 = this.f74723b + 1;
            this.f74723b = i12;
            this.f74725d = this.f74722a.get(i12);
            return;
        }
        byte[] bArr = this.f74725d;
        if (bArr == null) {
            this.f74724c = 0;
        } else {
            i11 = Math.max(bArr.length << 1, i11 - this.f74724c);
            this.f74724c += this.f74725d.length;
        }
        this.f74723b++;
        byte[] bArr2 = new byte[i11];
        this.f74725d = bArr2;
        this.f74722a.add(bArr2);
    }

    public synchronized byte[] b() {
        int i11 = this.f74726e;
        if (i11 == 0) {
            return f74721g;
        }
        byte[] bArr = new byte[i11];
        int i12 = 0;
        for (byte[] bArr2 : this.f74722a) {
            int iMin = Math.min(bArr2.length, i11);
            System.arraycopy(bArr2, 0, bArr, i12, iMin);
            i12 += iMin;
            i11 -= iMin;
            if (i11 == 0) {
                break;
            }
        }
        return bArr;
    }

    @Deprecated
    public String toString() {
        return new String(b(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) {
        int i13;
        if (i11 < 0 || i11 > bArr.length || i12 < 0 || (i13 = i11 + i12) > bArr.length || i13 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i12 == 0) {
            return;
        }
        synchronized (this) {
            int i14 = this.f74726e;
            int i15 = i14 + i12;
            int i16 = i14 - this.f74724c;
            while (i12 > 0) {
                int iMin = Math.min(i12, this.f74725d.length - i16);
                System.arraycopy(bArr, i13 - i12, this.f74725d, i16, iMin);
                i12 -= iMin;
                if (i12 > 0) {
                    a(i15);
                    i16 = 0;
                }
            }
            this.f74726e = i15;
        }
    }

    public a(int i11) {
        this.f74722a = new ArrayList();
        this.f74727f = true;
        if (i11 >= 0) {
            synchronized (this) {
                a(i11);
            }
        } else {
            throw new IllegalArgumentException("Negative initial size: " + i11);
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i11) {
        int i12 = this.f74726e;
        int i13 = i12 - this.f74724c;
        if (i13 == this.f74725d.length) {
            a(i12 + 1);
            i13 = 0;
        }
        this.f74725d[i13] = (byte) i11;
        this.f74726e++;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
