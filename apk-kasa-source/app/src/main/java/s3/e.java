package s3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<r> f88618b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.b f88620d;

    protected e(boolean isNetwork) {
        this.f88617a = isNetwork;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final void f(r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        if (this.f88618b.contains(transferListener)) {
            return;
        }
        this.f88618b.add(transferListener);
        this.f88619c++;
    }

    protected final void n(int bytesTransferred) {
        com.google.android.exoplayer2.upstream.b bVar = (com.google.android.exoplayer2.upstream.b) s0.j(this.f88620d);
        for (int i11 = 0; i11 < this.f88619c; i11++) {
            this.f88618b.get(i11).c(this, bVar, this.f88617a, bytesTransferred);
        }
    }

    protected final void o() {
        com.google.android.exoplayer2.upstream.b bVar = (com.google.android.exoplayer2.upstream.b) s0.j(this.f88620d);
        for (int i11 = 0; i11 < this.f88619c; i11++) {
            this.f88618b.get(i11).a(this, bVar, this.f88617a);
        }
        this.f88620d = null;
    }

    protected final void p(com.google.android.exoplayer2.upstream.b dataSpec) {
        for (int i11 = 0; i11 < this.f88619c; i11++) {
            this.f88618b.get(i11).i(this, dataSpec, this.f88617a);
        }
    }

    protected final void q(com.google.android.exoplayer2.upstream.b dataSpec) {
        this.f88620d = dataSpec;
        for (int i11 = 0; i11 < this.f88619c; i11++) {
            this.f88618b.get(i11).d(this, dataSpec, this.f88617a);
        }
    }
}
