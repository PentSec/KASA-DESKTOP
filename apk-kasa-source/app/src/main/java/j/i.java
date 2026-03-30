package j;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatableSplitDimensionPathValue.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements m<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f79675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f79676b;

    public i(b bVar, b bVar2) {
        this.f79675a = bVar;
        this.f79676b = bVar2;
    }

    @Override // j.m
    public g.a<PointF, PointF> a() {
        return new g.m(this.f79675a.a(), this.f79676b.a());
    }

    @Override // j.m
    public List<o.a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // j.m
    public boolean c() {
        return this.f79675a.c() && this.f79676b.c();
    }
}
