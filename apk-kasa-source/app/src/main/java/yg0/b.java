package yg0;

import io.netty.handler.codec.http.HttpConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: BaseNCodec.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    protected final byte f93357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final byte f93358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f93359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f93360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f93361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f93362f;

    /* JADX INFO: compiled from: BaseNCodec.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f93364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        byte[] f93365c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f93366d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f93367e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f93368f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f93369g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f93370h;

        a() {
        }

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", getClass().getSimpleName(), Arrays.toString(this.f93365c), Integer.valueOf(this.f93369g), Boolean.valueOf(this.f93368f), Integer.valueOf(this.f93363a), Long.valueOf(this.f93364b), Integer.valueOf(this.f93370h), Integer.valueOf(this.f93366d), Integer.valueOf(this.f93367e));
        }
    }

    protected b(int i11, int i12, int i13, int i14) {
        this(i11, i12, i13, i14, HttpConstants.EQUALS);
    }

    private byte[] m(a aVar) {
        byte[] bArr = aVar.f93365c;
        if (bArr == null) {
            aVar.f93365c = new byte[i()];
            aVar.f93366d = 0;
            aVar.f93367e = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            aVar.f93365c = bArr2;
        }
        return aVar.f93365c;
    }

    int a(a aVar) {
        if (aVar.f93365c != null) {
            return aVar.f93366d - aVar.f93367e;
        }
        return 0;
    }

    protected boolean b(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b11 : bArr) {
            if (this.f93358b == b11 || k(b11)) {
                return true;
            }
        }
        return false;
    }

    abstract void c(byte[] bArr, int i11, int i12, a aVar);

    public byte[] d(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        c(bArr, 0, bArr.length, aVar);
        c(bArr, 0, -1, aVar);
        int i11 = aVar.f93366d;
        byte[] bArr2 = new byte[i11];
        l(bArr2, 0, i11, aVar);
        return bArr2;
    }

    abstract void e(byte[] bArr, int i11, int i12, a aVar);

    public byte[] f(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : g(bArr, 0, bArr.length);
    }

    public byte[] g(byte[] bArr, int i11, int i12) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        e(bArr, i11, i12, aVar);
        e(bArr, i11, -1, aVar);
        int i13 = aVar.f93366d - aVar.f93367e;
        byte[] bArr2 = new byte[i13];
        l(bArr2, 0, i13, aVar);
        return bArr2;
    }

    protected byte[] h(int i11, a aVar) {
        byte[] bArr = aVar.f93365c;
        return (bArr == null || bArr.length < aVar.f93366d + i11) ? m(aVar) : bArr;
    }

    protected int i() {
        return 8192;
    }

    public long j(byte[] bArr) {
        int length = bArr.length;
        long j11 = ((long) (((length + r0) - 1) / this.f93359c)) * ((long) this.f93360d);
        int i11 = this.f93361e;
        return i11 > 0 ? j11 + ((((((long) i11) + j11) - 1) / ((long) i11)) * ((long) this.f93362f)) : j11;
    }

    protected abstract boolean k(byte b11);

    int l(byte[] bArr, int i11, int i12, a aVar) {
        if (aVar.f93365c == null) {
            return aVar.f93368f ? -1 : 0;
        }
        int iMin = Math.min(a(aVar), i12);
        System.arraycopy(aVar.f93365c, aVar.f93367e, bArr, i11, iMin);
        int i13 = aVar.f93367e + iMin;
        aVar.f93367e = i13;
        if (i13 >= aVar.f93366d) {
            aVar.f93365c = null;
        }
        return iMin;
    }

    protected b(int i11, int i12, int i13, int i14, byte b11) {
        this.f93357a = HttpConstants.EQUALS;
        this.f93359c = i11;
        this.f93360d = i12;
        this.f93361e = i13 > 0 && i14 > 0 ? (i13 / i12) * i12 : 0;
        this.f93362f = i14;
        this.f93358b = b11;
    }
}
