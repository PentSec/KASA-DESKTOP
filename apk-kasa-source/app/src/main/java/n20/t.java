package n20;

/* JADX INFO: compiled from: PlayBackParam.java */
/* JADX INFO: loaded from: classes6.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f83150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f83151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f83152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f83153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f83154e;

    private t(int i11, long j11, int[] iArr, boolean z11) {
        this.f83151b = i11;
        this.f83150a = j11;
        this.f83152c = iArr;
        this.f83153d = z11;
    }

    public static t a(int i11, long j11, int[] iArr, boolean z11) {
        t tVar = new t(i11, j11, iArr, z11);
        tVar.f83154e = 2;
        return tVar;
    }

    public static t b(int i11, long j11, int[] iArr, boolean z11) {
        t tVar = new t(i11, j11, iArr, z11);
        tVar.f83154e = 0;
        return tVar;
    }

    public static t c(int i11, long j11) {
        t tVar = new t(i11, j11, null, false);
        tVar.f83154e = 1;
        return tVar;
    }

    public static t d() {
        t tVar = new t(-1, -1L, null, false);
        tVar.f83154e = -1;
        return tVar;
    }
}
