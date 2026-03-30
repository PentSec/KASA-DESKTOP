package ja0;

import ia0.h;
import ia0.k;

/* JADX INFO: compiled from: DataPacket.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements h, Comparable<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f79915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f79916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f79917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f79918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f79919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f79920f;

    public a() {
    }

    @Override // ia0.h
    public boolean A() {
        return false;
    }

    @Override // ia0.h
    public boolean K() {
        return false;
    }

    @Override // ia0.h
    public int N() {
        return -1;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(h other) {
        return (int) (m() - other.m());
    }

    void b(byte[] encodedData, int length) {
        this.f79916b = c.a(encodedData, 0);
        this.f79917c = c.a(encodedData, 4);
        this.f79918d = c.a(encodedData, 8);
        this.f79919e = c.a(encodedData, 12);
        byte[] bArr = new byte[length - 16];
        this.f79915a = bArr;
        System.arraycopy(encodedData, 16, bArr, 0, bArr.length);
    }

    public byte[] c() {
        return this.f79915a;
    }

    public void d(byte[] data) {
        this.f79915a = data;
    }

    public void f(long destinationID) {
        this.f79919e = destinationID;
    }

    public void g(long sequenceNumber) {
        this.f79916b = sequenceNumber;
    }

    @Override // ia0.h
    public byte[] getEncoded() {
        byte[] bArr = new byte[this.f79915a.length + 16];
        System.arraycopy(c.c(this.f79916b), 0, bArr, 0, 4);
        System.arraycopy(c.c(this.f79917c), 0, bArr, 4, 4);
        System.arraycopy(c.c(this.f79918d), 0, bArr, 8, 4);
        System.arraycopy(c.c(this.f79919e), 0, bArr, 12, 4);
        byte[] bArr2 = this.f79915a;
        System.arraycopy(bArr2, 0, bArr, 16, bArr2.length);
        return bArr;
    }

    @Override // ia0.h
    public k getSession() {
        return this.f79920f;
    }

    public void h(k session) {
        this.f79920f = session;
    }

    @Override // ia0.h
    public boolean j() {
        return false;
    }

    @Override // ia0.h
    public long m() {
        return this.f79916b;
    }

    @Override // ia0.h
    public long s() {
        return this.f79919e;
    }

    public a(byte[] encodedData, int length) {
        b(encodedData, length);
    }
}
