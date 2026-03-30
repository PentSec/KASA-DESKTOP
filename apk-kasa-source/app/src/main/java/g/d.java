package g;

import java.util.List;

/* JADX INFO: compiled from: GradientColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends f<k.c> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final k.c f76230i;

    public d(List<o.a<k.c>> list) {
        super(list);
        k.c cVar = list.get(0).f83715b;
        int iC = cVar != null ? cVar.c() : 0;
        this.f76230i = new k.c(new float[iC], new int[iC]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // g.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public k.c i(o.a<k.c> aVar, float f11) {
        this.f76230i.d(aVar.f83715b, aVar.f83716c, f11);
        return this.f76230i;
    }
}
