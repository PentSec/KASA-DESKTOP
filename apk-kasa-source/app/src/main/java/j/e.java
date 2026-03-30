package j;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements m<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<o.a<PointF>> f79674a;

    public e(List<o.a<PointF>> list) {
        this.f79674a = list;
    }

    @Override // j.m
    public g.a<PointF, PointF> a() {
        return this.f79674a.get(0).h() ? new g.j(this.f79674a) : new g.i(this.f79674a);
    }

    @Override // j.m
    public List<o.a<PointF>> b() {
        return this.f79674a;
    }

    @Override // j.m
    public boolean c() {
        return this.f79674a.size() == 1 && this.f79674a.get(0).h();
    }
}
