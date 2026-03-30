package fk0;

import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes8.dex */
public class c implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[][] f76061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short[][] f76062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short[] f76063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f76064d;

    public c(int i11, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f76064d = i11;
        this.f76061a = sArr;
        this.f76062b = sArr2;
        this.f76063c = sArr3;
    }

    public short[][] a() {
        return this.f76061a;
    }

    public short[] b() {
        return this.f76063c;
    }

    public short[][] c() {
        return this.f76062b;
    }

    public int d() {
        return this.f76064d;
    }
}
