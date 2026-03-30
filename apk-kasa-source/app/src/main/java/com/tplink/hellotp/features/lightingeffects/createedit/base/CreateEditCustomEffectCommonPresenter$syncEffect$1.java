package com.tplink.hellotp.features.lightingeffects.createedit.base;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter", f = "CreateEditCustomEffectCommonPresenter.kt", l = {113}, m = "syncEffect")
final class CreateEditCustomEffectCommonPresenter$syncEffect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreateEditCustomEffectCommonPresenter<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomEffectCommonPresenter$syncEffect$1(CreateEditCustomEffectCommonPresenter<V> createEditCustomEffectCommonPresenter, kotlin.coroutines.c<? super CreateEditCustomEffectCommonPresenter$syncEffect$1> cVar) {
        super(cVar);
        this.this$0 = createEditCustomEffectCommonPresenter;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.c to com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$syncEffect$1 for r1v1 'this'  kotlin.coroutines.c
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
        /*
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter<V> r2 = r1.this$0
            r0 = 0
            java.lang.Object r2 = r2.I8(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$syncEffect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
