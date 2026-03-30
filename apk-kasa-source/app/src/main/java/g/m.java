package g;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f76244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a<Float, Float> f76245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<Float, Float> f76246k;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.emptyList());
        this.f76244i = new PointF();
        this.f76245j = aVar;
        this.f76246k = aVar2;
        l(f());
    }

    @Override // g.a
    public void l(float f11) {
        this.f76245j.l(f11);
        this.f76246k.l(f11);
        this.f76244i.set(this.f76245j.h().floatValue(), this.f76246k.h().floatValue());
        for (int i11 = 0; i11 < this.f76216a.size(); i11++) {
            this.f76216a.get(i11).e();
        }
    }

    @Override // g.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // g.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(o.a<PointF> aVar, float f11) {
        return this.f76244i;
    }
}
