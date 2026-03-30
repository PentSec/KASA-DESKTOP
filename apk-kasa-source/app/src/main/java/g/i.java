package g;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f76236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f76237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private h f76238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PathMeasure f76239l;

    public i(List<? extends o.a<PointF>> list) {
        super(list);
        this.f76236i = new PointF();
        this.f76237j = new float[2];
        this.f76239l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // g.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public PointF i(o.a<PointF> aVar, float f11) {
        PointF pointF;
        h hVar = (h) aVar;
        Path pathJ = hVar.j();
        if (pathJ == null) {
            return aVar.f83715b;
        }
        o.c<A> cVar = this.f76220e;
        if (cVar != 0 && (pointF = (PointF) cVar.b(hVar.f83718e, hVar.f83719f.floatValue(), hVar.f83715b, hVar.f83716c, e(), f11, f())) != null) {
            return pointF;
        }
        if (this.f76238k != hVar) {
            this.f76239l.setPath(pathJ, false);
            this.f76238k = hVar;
        }
        PathMeasure pathMeasure = this.f76239l;
        pathMeasure.getPosTan(f11 * pathMeasure.getLength(), this.f76237j, null);
        PointF pointF2 = this.f76236i;
        float[] fArr = this.f76237j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f76236i;
    }
}
