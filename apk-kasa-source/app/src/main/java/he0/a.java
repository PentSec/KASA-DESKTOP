package he0;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: TLVReader.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f77241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77242e;

    public a(byte[] bArr) {
        this.f77242e = -1;
        this.f77243a = bArr;
        this.f77242e = bArr.length - 1;
    }

    private short j() {
        byte[] bArr = new byte[2];
        System.arraycopy(this.f77243a, this.f77244b, bArr, 0, 2);
        this.f77244b += 2;
        return w(bArr);
    }

    private boolean p(byte[] bArr) {
        return q(bArr) == 1;
    }

    private byte q(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return (byte) 0;
        }
        return bArr[0];
    }

    private char r(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return (char) 0;
        }
        return fe0.b.b(bArr);
    }

    private double s(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            return 0.0d;
        }
        return fe0.b.c(bArr);
    }

    private float t(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0.0f;
        }
        return fe0.b.d(bArr);
    }

    private int u(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return fe0.b.e(bArr);
    }

    private long v(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            return 0L;
        }
        return fe0.b.f(bArr);
    }

    private short w(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return (short) 0;
        }
        return fe0.b.g(bArr);
    }

    private String x(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    private void y(short s11) {
        this.f77244b += 4 - (s11 & 3);
    }

    public short a() {
        byte[] bArr = new byte[2];
        System.arraycopy(this.f77243a, this.f77244b, bArr, 0, 2);
        return w(bArr);
    }

    public boolean b() {
        if (this.f77245c == 1) {
            o();
        }
        return this.f77244b < this.f77242e;
    }

    public short c() {
        return this.f77241d;
    }

    public Boolean d() {
        return Boolean.valueOf(p(o()));
    }

    public Byte e() {
        return Byte.valueOf(q(o()));
    }

    public Character f() {
        return Character.valueOf(r(o()));
    }

    public Double g() {
        return Double.valueOf(s(o()));
    }

    public Float h() {
        return Float.valueOf(t(o()));
    }

    public Integer i() {
        return Integer.valueOf(u(o()));
    }

    public Long k() {
        return Long.valueOf(v(o()));
    }

    public Short l() {
        return Short.valueOf(w(o()));
    }

    public String m() {
        return x(o());
    }

    public short n() {
        if (this.f77245c == 1) {
            o();
        }
        byte[] bArr = new byte[2];
        System.arraycopy(this.f77243a, this.f77244b, bArr, 0, 2);
        this.f77244b += 2;
        this.f77245c = (byte) 1;
        short sW = w(bArr);
        this.f77241d = sW;
        return sW;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] o() {
        if (this.f77245c == 0) {
            n();
        }
        int iJ = j();
        byte[] bArr = new byte[iJ];
        if (iJ != 0) {
            System.arraycopy(this.f77243a, this.f77244b, bArr, 0, iJ);
            this.f77244b += iJ;
        }
        y(iJ);
        this.f77245c = (byte) 0;
        return bArr;
    }
}
