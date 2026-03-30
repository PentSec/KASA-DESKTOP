package fk0;

import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes8.dex */
public class b implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[][] f76055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short[] f76056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short[][] f76057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short[] f76058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f76059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private zj0.a[] f76060f;

    public b(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, zj0.a[] aVarArr) {
        this.f76055a = sArr;
        this.f76056b = sArr2;
        this.f76057c = sArr3;
        this.f76058d = sArr4;
        this.f76059e = iArr;
        this.f76060f = aVarArr;
    }

    public short[] a() {
        return this.f76056b;
    }

    public short[] b() {
        return this.f76058d;
    }

    public short[][] c() {
        return this.f76055a;
    }

    public short[][] d() {
        return this.f76057c;
    }

    public zj0.a[] e() {
        return this.f76060f;
    }

    public int[] f() {
        return this.f76059e;
    }
}
