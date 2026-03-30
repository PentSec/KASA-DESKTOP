package g;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends o.a<PointF> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private Path f76234o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o.a<PointF> f76235p;

    public h(com.airbnb.lottie.e eVar, o.a<PointF> aVar) {
        super(eVar, aVar.f83715b, aVar.f83716c, aVar.f83717d, aVar.f83718e, aVar.f83719f);
        this.f76235p = aVar;
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        T t11;
        T t12 = this.f83716c;
        boolean z11 = (t12 == 0 || (t11 = this.f83715b) == 0 || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) ? false : true;
        T t13 = this.f83716c;
        if (t13 == 0 || z11) {
            return;
        }
        o.a<PointF> aVar = this.f76235p;
        this.f76234o = n.j.d((PointF) this.f83715b, (PointF) t13, aVar.f83726m, aVar.f83727n);
    }

    @Nullable
    Path j() {
        return this.f76234o;
    }
}
