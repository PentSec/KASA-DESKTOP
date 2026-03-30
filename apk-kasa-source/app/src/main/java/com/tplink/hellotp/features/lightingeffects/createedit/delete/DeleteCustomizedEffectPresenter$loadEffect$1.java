package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: DeleteCustomizedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$loadEffect$1", f = "DeleteCustomizedEffectPresenter.kt", l = {48, 49}, m = "invokeSuspend")
final class DeleteCustomizedEffectPresenter$loadEffect$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $deletedEffectId;
    final /* synthetic */ String $replacementEffectId;
    Object L$0;
    int label;
    final /* synthetic */ DeleteCustomizedEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteCustomizedEffectPresenter$loadEffect$1(DeleteCustomizedEffectPresenter deleteCustomizedEffectPresenter, String str, String str2, kotlin.coroutines.c<? super DeleteCustomizedEffectPresenter$loadEffect$1> cVar) {
        super(2, cVar);
        this.this$0 = deleteCustomizedEffectPresenter;
        this.$deletedEffectId = str;
        this.$replacementEffectId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DeleteCustomizedEffectPresenter$loadEffect$1(this.this$0, this.$deletedEffectId, this.$replacementEffectId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053 A[Catch: Exception -> 0x0022, TRY_LEAVE, TryCatch #0 {Exception -> 0x0022, blocks: (B:7:0x0012, B:23:0x0047, B:25:0x0053, B:11:0x001e, B:19:0x0034, B:16:0x0027), top: B:32:0x0008 }] */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r4.L$0
            yh.a r0 = (yh.LightingEffectItemViewModel) r0
            pf0.g.b(r5)     // Catch: java.lang.Exception -> L22
            goto L47
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1e:
            pf0.g.b(r5)     // Catch: java.lang.Exception -> L22
            goto L34
        L22:
            r5 = move-exception
            goto L5c
        L24:
            pf0.g.b(r5)
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter r5 = r4.this$0     // Catch: java.lang.Exception -> L22
            java.lang.String r1 = r4.$deletedEffectId     // Catch: java.lang.Exception -> L22
            r4.label = r3     // Catch: java.lang.Exception -> L22
            java.lang.Object r5 = com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter.E8(r5, r1, r4)     // Catch: java.lang.Exception -> L22
            if (r5 != r0) goto L34
            return r0
        L34:
            yh.a r5 = (yh.LightingEffectItemViewModel) r5     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter r1 = r4.this$0     // Catch: java.lang.Exception -> L22
            java.lang.String r3 = r4.$replacementEffectId     // Catch: java.lang.Exception -> L22
            r4.L$0 = r5     // Catch: java.lang.Exception -> L22
            r4.label = r2     // Catch: java.lang.Exception -> L22
            java.lang.Object r1 = com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter.F8(r1, r3, r4)     // Catch: java.lang.Exception -> L22
            if (r1 != r0) goto L45
            return r0
        L45:
            r0 = r5
            r5 = r1
        L47:
            yh.a r5 = (yh.LightingEffectItemViewModel) r5     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter r1 = r4.this$0     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.ui.mvp.c r1 = r1.B8()     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.features.lightingeffects.createedit.delete.b r1 = (com.tplink.hellotp.features.lightingeffects.createedit.delete.b) r1     // Catch: java.lang.Exception -> L22
            if (r1 == 0) goto L79
            com.tplink.hellotp.features.lightingeffects.createedit.delete.c$a r2 = new com.tplink.hellotp.features.lightingeffects.createedit.delete.c$a     // Catch: java.lang.Exception -> L22
            r2.<init>(r0, r5)     // Catch: java.lang.Exception -> L22
            r1.O8(r2)     // Catch: java.lang.Exception -> L22
            goto L79
        L5c:
            java.lang.String r0 = com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter.J8()
            java.lang.String r1 = com.tplink.hellotp.util.r.d(r5)
            com.tplink.hellotp.util.r.b(r0, r1)
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter r0 = r4.this$0
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
            com.tplink.hellotp.features.lightingeffects.createedit.delete.b r0 = (com.tplink.hellotp.features.lightingeffects.createedit.delete.b) r0
            if (r0 == 0) goto L79
            com.tplink.hellotp.features.lightingeffects.createedit.delete.c$c r1 = new com.tplink.hellotp.features.lightingeffects.createedit.delete.c$c
            r1.<init>(r5)
            r0.O8(r1)
        L79:
            pf0.j r5 = pf0.j.f86523a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$loadEffect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((DeleteCustomizedEffectPresenter$loadEffect$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
