package rc0;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: GL20ProgramI420.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String[] f87947o = {"y_texture", "u_texture", "v_texture"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f87948p = {6409, 6409, 6409};

    public b() {
        super(3);
    }

    @Override // rc0.a
    @NonNull
    protected String g() {
        return qc0.d.a();
    }

    @Override // rc0.a
    protected String h() {
        return "i420_legacy";
    }

    @Override // rc0.a
    @NonNull
    protected String[] i() {
        return f87947o;
    }

    @Override // rc0.a
    protected int j(int i11, int[] yuvStrides) {
        if (i11 < 0 || i11 >= this.f87944h) {
            return 0;
        }
        return yuvStrides[i11];
    }

    @Override // rc0.a
    @NonNull
    protected String k() {
        return qc0.d.e();
    }

    @Override // rc0.a
    @NonNull
    protected int[] l() {
        return f87948p;
    }
}
