package sc0;

/* JADX INFO: compiled from: GLProgramI420.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String[] f88865p = {"y_texture", "u_texture", "v_texture"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f88866q = {6409, 6409, 6409};

    public b() {
        super(3);
    }

    @Override // sc0.a
    protected String g() {
        return qc0.d.a();
    }

    @Override // sc0.a
    protected String h() {
        return "i420";
    }

    @Override // sc0.a
    protected String[] i() {
        return f88865p;
    }

    @Override // sc0.a
    protected int j(int i11, int[] yuvStrides) {
        if (i11 < 0 || i11 >= this.f88862i) {
            return 0;
        }
        return yuvStrides[i11];
    }

    @Override // sc0.a
    protected String k() {
        return qc0.d.e();
    }

    @Override // sc0.a
    protected int[] l() {
        return f88866q;
    }
}
