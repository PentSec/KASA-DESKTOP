package rc0;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: GL20ProgramNV12.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String[] f87949o = {"y_texture", "uv_texture"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f87950p = {6409, 6410};

    public c() {
        super(2);
    }

    @Override // rc0.a
    @NonNull
    protected String g() {
        return qc0.d.b();
    }

    @Override // rc0.a
    protected String h() {
        return "nv12_legacy";
    }

    @Override // rc0.a
    @NonNull
    protected String[] i() {
        return f87949o;
    }

    @Override // rc0.a
    protected int j(int i11, int[] yuvStrides) {
        if (i11 < 0 || i11 >= this.f87944h) {
            return 0;
        }
        return i11 == 0 ? yuvStrides[i11] : (yuvStrides[i11] + 1) / 2;
    }

    @Override // rc0.a
    @NonNull
    protected String k() {
        return qc0.d.e();
    }

    @Override // rc0.a
    @NonNull
    protected int[] l() {
        return f87950p;
    }
}
