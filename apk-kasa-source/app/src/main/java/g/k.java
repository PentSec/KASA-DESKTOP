package g;

import java.util.List;

/* JADX INFO: compiled from: ScaleKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends f<o.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o.d f76241i;

    public k(List<o.a<o.d>> list) {
        super(list);
        this.f76241i = new o.d();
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
    @Override // g.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public o.d i(o.a<o.d> aVar, float f11) {
        o.d dVar;
        o.d dVar2;
        o.d dVar3 = aVar.f83715b;
        if (dVar3 == null || (dVar = aVar.f83716c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        o.d dVar4 = dVar3;
        o.d dVar5 = dVar;
        o.c<A> cVar = this.f76220e;
        if (cVar != 0 && (dVar2 = (o.d) cVar.b(aVar.f83718e, aVar.f83719f.floatValue(), dVar4, dVar5, f11, e(), f())) != null) {
            return dVar2;
        }
        this.f76241i.d(n.i.j(dVar4.b(), dVar5.b(), f11), n.i.j(dVar4.c(), dVar5.c(), f11));
        return this.f76241i;
    }
}
