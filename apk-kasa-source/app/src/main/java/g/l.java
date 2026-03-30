package g;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends a<k.g, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final k.g f76242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f76243j;

    public l(List<o.a<k.g>> list) {
        super(list);
        this.f76242i = new k.g();
        this.f76243j = new Path();
    }

    @Override // g.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Path i(o.a<k.g> aVar, float f11) {
        this.f76242i.c(aVar.f83715b, aVar.f83716c, f11);
        n.i.h(this.f76242i, this.f76243j);
        return this.f76243j;
    }
}
