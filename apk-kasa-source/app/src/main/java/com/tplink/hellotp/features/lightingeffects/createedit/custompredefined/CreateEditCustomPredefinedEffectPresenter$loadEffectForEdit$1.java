package com.tplink.hellotp.features.lightingeffects.createedit.custompredefined;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditCustomPredefinedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1", f = "CreateEditCustomPredefinedEffectPresenter.kt", l = {102, 104}, m = "invokeSuspend")
final class CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ String $effectId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CreateEditCustomPredefinedEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1(CreateEditCustomPredefinedEffectPresenter createEditCustomPredefinedEffectPresenter, String str, c<? super CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1> cVar) {
        super(2, cVar);
        this.this$0 = createEditCustomPredefinedEffectPresenter;
        this.$effectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1(this.this$0, this.$effectId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:7:0x0016, B:25:0x0055, B:27:0x005e, B:30:0x0066, B:32:0x006e, B:11:0x0022, B:19:0x0040, B:21:0x0044, B:16:0x002b), top: B:37:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r0 = r10.L$1
            com.tplinkra.lightingeffects.model.CustomizedEffect r0 = (com.tplinkra.lightingeffects.model.CustomizedEffect) r0
            java.lang.Object r1 = r10.L$0
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter r1 = (com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter) r1
            pf0.g.b(r11)     // Catch: java.lang.Exception -> L26
            goto L55
        L1a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L22:
            pf0.g.b(r11)     // Catch: java.lang.Exception -> L26
            goto L40
        L26:
            r11 = move-exception
            goto L78
        L28:
            pf0.g.b(r11)
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter r11 = r10.this$0     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.data.lightingeffects.b r4 = com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter.J8(r11)     // Catch: java.lang.Exception -> L26
            java.lang.String r5 = r10.$effectId     // Catch: java.lang.Exception -> L26
            r6 = 0
            r8 = 2
            r9 = 0
            r10.label = r3     // Catch: java.lang.Exception -> L26
            r7 = r10
            java.lang.Object r11 = com.tplink.hellotp.data.lightingeffects.b.a.a(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L26
            if (r11 != r0) goto L40
            return r0
        L40:
            com.tplinkra.lightingeffects.model.CustomizedEffect r11 = (com.tplinkra.lightingeffects.model.CustomizedEffect) r11     // Catch: java.lang.Exception -> L26
            if (r11 == 0) goto L85
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter r1 = r10.this$0     // Catch: java.lang.Exception -> L26
            r10.L$0 = r1     // Catch: java.lang.Exception -> L26
            r10.L$1 = r11     // Catch: java.lang.Exception -> L26
            r10.label = r2     // Catch: java.lang.Exception -> L26
            java.lang.Object r3 = com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter.N8(r1, r11, r3, r10)     // Catch: java.lang.Exception -> L26
            if (r3 != r0) goto L53
            return r0
        L53:
            r0 = r11
            r11 = r3
        L55:
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput r0 = com.tplink.hellotp.domain.lightingeffects.c.o(r0)     // Catch: java.lang.Exception -> L26
            r3 = 0
            if (r0 == 0) goto L63
            com.tplink.hellotp.domain.lightingeffects.createedit.a r11 = com.tplink.hellotp.domain.lightingeffects.createedit.b.a(r0, r11)     // Catch: java.lang.Exception -> L26
            goto L64
        L63:
            r11 = r3
        L64:
            if (r11 == 0) goto L85
            com.tplink.hellotp.ui.mvp.c r0 = r1.B8()     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.features.lightingeffects.createedit.base.b r0 = (com.tplink.hellotp.features.lightingeffects.createedit.base.b) r0     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L85
            com.tplink.hellotp.features.lightingeffects.createedit.base.e$b r1 = new com.tplink.hellotp.features.lightingeffects.createedit.base.e$b     // Catch: java.lang.Exception -> L26
            r4 = 0
            r1.<init>(r11, r4, r2, r3)     // Catch: java.lang.Exception -> L26
            r0.X3(r1)     // Catch: java.lang.Exception -> L26
            goto L85
        L78:
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$a r0 = com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter.INSTANCE
            java.lang.String r0 = r0.a()
            java.lang.String r11 = com.tplink.hellotp.util.r.d(r11)
            com.tplink.hellotp.util.r.b(r0, r11)
        L85:
            pf0.j r11 = pf0.j.f86523a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
