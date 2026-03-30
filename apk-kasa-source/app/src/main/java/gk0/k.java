package gk0;

/* JADX INFO: loaded from: classes8.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f76701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f76702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected i[] f76703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected i[] f76704d;

    public k(b bVar, i iVar) {
        this.f76701a = bVar;
        this.f76702b = iVar;
        b();
        a();
    }

    private void a() {
        int iF;
        int iG = this.f76702b.g();
        i[] iVarArr = new i[iG];
        int i11 = iG - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            iVarArr[i12] = new i(this.f76703c[i12]);
        }
        this.f76704d = new i[iG];
        while (i11 >= 0) {
            this.f76704d[i11] = new i(this.f76701a, i11);
            i11--;
        }
        for (int i13 = 0; i13 < iG; i13++) {
            if (iVarArr[i13].f(i13) == 0) {
                int i14 = i13 + 1;
                boolean z11 = false;
                while (i14 < iG) {
                    if (iVarArr[i14].f(i13) != 0) {
                        d(iVarArr, i13, i14);
                        d(this.f76704d, i13, i14);
                        i14 = iG;
                        z11 = true;
                    }
                    i14++;
                }
                if (!z11) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iF2 = this.f76701a.f(iVarArr[i13].f(i13));
            iVarArr[i13].m(iF2);
            this.f76704d[i13].m(iF2);
            for (int i15 = 0; i15 < iG; i15++) {
                if (i15 != i13 && (iF = iVarArr[i15].f(i13)) != 0) {
                    i iVarN = iVarArr[i13].n(iF);
                    i iVarN2 = this.f76704d[i13].n(iF);
                    iVarArr[i15].b(iVarN);
                    this.f76704d[i15].b(iVarN2);
                }
            }
        }
    }

    private void b() {
        int i11;
        int iG = this.f76702b.g();
        this.f76703c = new i[iG];
        int i12 = 0;
        while (true) {
            i11 = iG >> 1;
            if (i12 >= i11) {
                break;
            }
            int i13 = i12 << 1;
            int[] iArr = new int[i13 + 1];
            iArr[i13] = 1;
            this.f76703c[i12] = new i(this.f76701a, iArr);
            i12++;
        }
        while (i11 < iG) {
            int i14 = i11 << 1;
            int[] iArr2 = new int[i14 + 1];
            iArr2[i14] = 1;
            this.f76703c[i11] = new i(this.f76701a, iArr2).k(this.f76702b);
            i11++;
        }
    }

    private static void d(i[] iVarArr, int i11, int i12) {
        i iVar = iVarArr[i11];
        iVarArr[i11] = iVarArr[i12];
        iVarArr[i12] = iVar;
    }

    public i[] c() {
        return this.f76704d;
    }
}
