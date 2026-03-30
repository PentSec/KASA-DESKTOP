package t2;

import java.util.Arrays;

/* JADX INFO: compiled from: NalUnitTargetBuffer.java */
/* JADX INFO: loaded from: classes.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f89831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f89833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f89834e;

    public u(int targetType, int initialCapacity) {
        this.f89830a = targetType;
        byte[] bArr = new byte[initialCapacity + 3];
        this.f89833d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] data, int offset, int limit) {
        if (this.f89831b) {
            int i11 = limit - offset;
            byte[] bArr = this.f89833d;
            int length = bArr.length;
            int i12 = this.f89834e;
            if (length < i12 + i11) {
                this.f89833d = Arrays.copyOf(bArr, (i12 + i11) * 2);
            }
            System.arraycopy(data, offset, this.f89833d, this.f89834e, i11);
            this.f89834e += i11;
        }
    }

    public boolean b(int discardPadding) {
        if (!this.f89831b) {
            return false;
        }
        this.f89834e -= discardPadding;
        this.f89831b = false;
        this.f89832c = true;
        return true;
    }

    public boolean c() {
        return this.f89832c;
    }

    public void d() {
        this.f89831b = false;
        this.f89832c = false;
    }

    public void e(int type) {
        com.google.android.exoplayer2.util.a.g(!this.f89831b);
        boolean z11 = type == this.f89830a;
        this.f89831b = z11;
        if (z11) {
            this.f89834e = 3;
            this.f89832c = false;
        }
    }
}
