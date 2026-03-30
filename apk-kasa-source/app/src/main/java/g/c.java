package g;

import java.util.List;

/* JADX INFO: compiled from: FloatKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends f<Float> {
    public c(List<o.a<Float>> list) {
        super(list);
    }

    public float o() {
        return p(b(), d());
    }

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
    float p(o.a<Float> aVar, float f11) {
        Float f12;
        if (aVar.f83715b == null || aVar.f83716c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        o.c<A> cVar = this.f76220e;
        return (cVar == 0 || (f12 = (Float) cVar.b(aVar.f83718e, aVar.f83719f.floatValue(), aVar.f83715b, aVar.f83716c, f11, e(), f())) == null) ? n.i.j(aVar.f(), aVar.c(), f11) : f12.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // g.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Float i(o.a<Float> aVar, float f11) {
        return Float.valueOf(p(aVar, f11));
    }
}
