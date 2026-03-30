package com.tplink.hellotp.features.lightingeffects.createedit.setname;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SetEffectNamePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter$validateInput$1", f = "SetEffectNamePresenter.kt", l = {52}, m = "invokeSuspend")
final class SetEffectNamePresenter$validateInput$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $currentName;
    final /* synthetic */ String $desiredName;
    Object L$0;
    int label;
    final /* synthetic */ SetEffectNamePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SetEffectNamePresenter$validateInput$1(SetEffectNamePresenter setEffectNamePresenter, String str, String str2, kotlin.coroutines.c<? super SetEffectNamePresenter$validateInput$1> cVar) {
        super(2, cVar);
        this.this$0 = setEffectNamePresenter;
        this.$currentName = str;
        this.$desiredName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SetEffectNamePresenter$validateInput$1(this.this$0, this.$currentName, this.$desiredName, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r4.L$0
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r0 = (com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter) r0
            pf0.g.b(r5)
            goto L3f
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1b:
            pf0.g.b(r5)
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r5 = r4.this$0
            java.util.List r5 = com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter.D8(r5)
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L44
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r5 = r4.this$0
            com.tplink.hellotp.domain.lightingeffects.createedit.c r1 = com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter.E8(r5)
            java.lang.String r3 = r4.$currentName
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r1 = r1.E0(r3, r4)
            if (r1 != r0) goto L3d
            return r0
        L3d:
            r0 = r5
            r5 = r1
        L3f:
            java.util.List r5 = (java.util.List) r5
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter.F8(r0, r5)
        L44:
            java.lang.String r5 = r4.$desiredName
            if (r5 == 0) goto L50
            int r5 = r5.length()
            if (r5 != 0) goto L4f
            goto L50
        L4f:
            r2 = 0
        L50:
            if (r2 == 0) goto L67
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r5 = r4.this$0
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()
            com.tplink.hellotp.features.lightingeffects.createedit.setname.c r5 = (com.tplink.hellotp.features.lightingeffects.createedit.setname.c) r5
            if (r5 == 0) goto L9e
            com.tplink.hellotp.features.lightingeffects.createedit.setname.d$c r0 = new com.tplink.hellotp.features.lightingeffects.createedit.setname.d$c
            com.tplink.hellotp.features.lightingeffects.createedit.setname.a$b r1 = com.tplink.hellotp.features.lightingeffects.createedit.setname.a.b.f18154a
            r0.<init>(r1)
            r5.Xc(r0)
            goto L9e
        L67:
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r5 = r4.this$0
            java.util.List r5 = com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter.D8(r5)
            java.lang.String r0 = r4.$desiredName
            boolean r5 = r5.contains(r0)
            if (r5 == 0) goto L8a
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r5 = r4.this$0
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()
            com.tplink.hellotp.features.lightingeffects.createedit.setname.c r5 = (com.tplink.hellotp.features.lightingeffects.createedit.setname.c) r5
            if (r5 == 0) goto L9e
            com.tplink.hellotp.features.lightingeffects.createedit.setname.d$c r0 = new com.tplink.hellotp.features.lightingeffects.createedit.setname.d$c
            com.tplink.hellotp.features.lightingeffects.createedit.setname.a$a r1 = com.tplink.hellotp.features.lightingeffects.createedit.setname.a.C0307a.f18153a
            r0.<init>(r1)
            r5.Xc(r0)
            goto L9e
        L8a:
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r5 = r4.this$0
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()
            com.tplink.hellotp.features.lightingeffects.createedit.setname.c r5 = (com.tplink.hellotp.features.lightingeffects.createedit.setname.c) r5
            if (r5 == 0) goto L9e
            com.tplink.hellotp.features.lightingeffects.createedit.setname.d$c r0 = new com.tplink.hellotp.features.lightingeffects.createedit.setname.d$c
            com.tplink.hellotp.features.lightingeffects.createedit.setname.a$c r1 = com.tplink.hellotp.features.lightingeffects.createedit.setname.a.c.f18155a
            r0.<init>(r1)
            r5.Xc(r0)
        L9e:
            pf0.j r5 = pf0.j.f86523a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter$validateInput$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((SetEffectNamePresenter$validateInput$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
