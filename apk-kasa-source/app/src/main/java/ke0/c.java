package ke0;

/* JADX INFO: compiled from: BusinessHeader.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f80799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f80800b;

    public c(byte b11, byte b12) {
        this.f80799a = b11;
        this.f80800b = b12;
    }

    public byte a() {
        return this.f80799a;
    }

    public byte b() {
        return this.f80800b;
    }

    public byte[] c() {
        return new byte[]{this.f80799a, this.f80800b};
    }

    public c(byte[] bArr) {
        this.f80799a = bArr[0];
        this.f80800b = bArr[1];
    }
}
