package sc0;

/* JADX INFO: compiled from: GLProgramNV12.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String[] f88867p = {"y_texture", "uv_texture"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f88868q = {6409, 6410};

    public c() {
        super(2);
    }

    @Override // sc0.a
    protected String g() {
        return qc0.d.b();
    }

    @Override // sc0.a
    protected String h() {
        return "nv12";
    }

    @Override // sc0.a
    protected String[] i() {
        return f88867p;
    }

    @Override // sc0.a
    protected int j(int i11, int[] yuvStrides) {
        if (i11 < 0 || i11 >= this.f88862i) {
            return 0;
        }
        return i11 == 0 ? yuvStrides[i11] : (yuvStrides[i11] + 1) / 2;
    }

    @Override // sc0.a
    protected String k() {
        return qc0.d.e();
    }

    @Override // sc0.a
    protected int[] l() {
        return f88868q;
    }
}
