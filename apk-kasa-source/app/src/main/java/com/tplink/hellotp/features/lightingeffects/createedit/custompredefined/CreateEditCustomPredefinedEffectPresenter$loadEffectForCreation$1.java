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
@d(c = "com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1", f = "CreateEditCustomPredefinedEffectPresenter.kt", l = {77, 79}, m = "invokeSuspend")
final class CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ String $predefinedEffectId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CreateEditCustomPredefinedEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1(CreateEditCustomPredefinedEffectPresenter createEditCustomPredefinedEffectPresenter, String str, c<? super CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1> cVar) {
        super(2, cVar);
        this.this$0 = createEditCustomPredefinedEffectPresenter;
        this.$predefinedEffectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1(this.this$0, this.$predefinedEffectId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060 A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:7:0x0017, B:25:0x0057, B:27:0x0060, B:30:0x0068, B:32:0x0070, B:11:0x0023, B:19:0x0042, B:21:0x0046, B:16:0x002c), top: B:37:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r12.label
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L29
            if (r1 == r3) goto L23
            if (r1 != r4) goto L1b
            java.lang.Object r0 = r12.L$1
            com.tplinkra.lightingeffects.model.PredefinedEffect r0 = (com.tplinkra.lightingeffects.model.PredefinedEffect) r0
            java.lang.Object r1 = r12.L$0
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter r1 = (com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter) r1
            pf0.g.b(r13)     // Catch: java.lang.Exception -> L27
            goto L57
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L23:
            pf0.g.b(r13)     // Catch: java.lang.Exception -> L27
            goto L42
        L27:
            r13 = move-exception
            goto L79
        L29:
            pf0.g.b(r13)
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter r13 = r12.this$0     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.data.lightingeffects.b r5 = com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter.J8(r13)     // Catch: java.lang.Exception -> L27
            java.lang.String r6 = r12.$predefinedEffectId     // Catch: java.lang.Exception -> L27
            r7 = 0
            r8 = 0
            r10 = 4
            r11 = 0
            r12.label = r3     // Catch: java.lang.Exception -> L27
            r9 = r12
            java.lang.Object r13 = com.tplink.hellotp.data.lightingeffects.b.a.b(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L27
            if (r13 != r0) goto L42
            return r0
        L42:
            com.tplinkra.lightingeffects.model.PredefinedEffect r13 = (com.tplinkra.lightingeffects.model.PredefinedEffect) r13     // Catch: java.lang.Exception -> L27
            if (r13 == 0) goto L86
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter r1 = r12.this$0     // Catch: java.lang.Exception -> L27
            r12.L$0 = r1     // Catch: java.lang.Exception -> L27
            r12.L$1 = r13     // Catch: java.lang.Exception -> L27
            r12.label = r4     // Catch: java.lang.Exception -> L27
            java.lang.Object r3 = com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter.N8(r1, r13, r2, r12)     // Catch: java.lang.Exception -> L27
            if (r3 != r0) goto L55
            return r0
        L55:
            r0 = r13
            r13 = r3
        L57:
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput r0 = com.tplink.hellotp.domain.lightingeffects.c.o(r0)     // Catch: java.lang.Exception -> L27
            r3 = 0
            if (r0 == 0) goto L65
            com.tplink.hellotp.domain.lightingeffects.createedit.a r13 = com.tplink.hellotp.domain.lightingeffects.createedit.b.a(r0, r13)     // Catch: java.lang.Exception -> L27
            goto L66
        L65:
            r13 = r3
        L66:
            if (r13 == 0) goto L86
            com.tplink.hellotp.ui.mvp.c r0 = r1.B8()     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.features.lightingeffects.createedit.base.b r0 = (com.tplink.hellotp.features.lightingeffects.createedit.base.b) r0     // Catch: java.lang.Exception -> L27
            if (r0 == 0) goto L86
            com.tplink.hellotp.features.lightingeffects.createedit.base.e$b r1 = new com.tplink.hellotp.features.lightingeffects.createedit.base.e$b     // Catch: java.lang.Exception -> L27
            r1.<init>(r13, r2, r4, r3)     // Catch: java.lang.Exception -> L27
            r0.X3(r1)     // Catch: java.lang.Exception -> L27
            goto L86
        L79:
            com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$a r0 = com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter.INSTANCE
            java.lang.String r0 = r0.a()
            java.lang.String r13 = com.tplink.hellotp.util.r.d(r13)
            com.tplink.hellotp.util.r.b(r0, r13)
        L86:
            pf0.j r13 = pf0.j.f86523a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
