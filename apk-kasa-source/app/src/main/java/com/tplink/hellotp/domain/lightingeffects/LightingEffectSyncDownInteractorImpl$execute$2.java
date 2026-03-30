package com.tplink.hellotp.domain.lightingeffects;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: LightingEffectSyncDownInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl$execute$2", f = "LightingEffectSyncDownInteractor.kt", l = {54, 55, 58}, m = "invokeSuspend")
final class LightingEffectSyncDownInteractorImpl$execute$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ boolean $excludeCustomized;
    int label;
    final /* synthetic */ LightingEffectSyncDownInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightingEffectSyncDownInteractorImpl$execute$2(LightingEffectSyncDownInteractorImpl lightingEffectSyncDownInteractorImpl, boolean z11, kotlin.coroutines.c<? super LightingEffectSyncDownInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.this$0 = lightingEffectSyncDownInteractorImpl;
        this.$excludeCustomized = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LightingEffectSyncDownInteractorImpl$execute$2(this.this$0, this.$excludeCustomized, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067 A[Catch: Exception -> 0x0026, TRY_LEAVE, TryCatch #0 {Exception -> 0x0026, blocks: (B:7:0x0011, B:11:0x001e, B:27:0x0063, B:29:0x0067, B:12:0x0022, B:24:0x0052, B:17:0x002b, B:19:0x0033, B:21:0x0041), top: B:35:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r9.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            pf0.g.b(r10)     // Catch: java.lang.Exception -> L26
            goto L89
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            pf0.g.b(r10)     // Catch: java.lang.Exception -> L26
            goto L63
        L22:
            pf0.g.b(r10)     // Catch: java.lang.Exception -> L26
            goto L52
        L26:
            r10 = move-exception
            goto L7c
        L28:
            pf0.g.b(r10)
            com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl r10 = r9.this$0     // Catch: java.lang.Exception -> L26
            boolean r10 = com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl.O0(r10)     // Catch: java.lang.Exception -> L26
            if (r10 != 0) goto L41
            com.tplink.hellotp.domain.lightingeffects.d$a r10 = com.tplink.hellotp.domain.lightingeffects.d.INSTANCE     // Catch: java.lang.Exception -> L26
            java.lang.String r10 = r10.a()     // Catch: java.lang.Exception -> L26
            java.lang.String r0 = "No effect capable devices exist!"
            com.tplink.hellotp.util.r.g(r10, r0)     // Catch: java.lang.Exception -> L26
            pf0.j r10 = pf0.j.f86523a     // Catch: java.lang.Exception -> L26
            return r10
        L41:
            com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl r10 = r9.this$0     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.data.lightingeffects.b r10 = r10.getLightingEffectsRepository()     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.util.cache.CachePolicy$Type r1 = com.tplink.hellotp.util.cache.CachePolicy.Type.NETWORK_ONLY     // Catch: java.lang.Exception -> L26
            r9.label = r4     // Catch: java.lang.Exception -> L26
            java.lang.Object r10 = r10.l(r1, r9)     // Catch: java.lang.Exception -> L26
            if (r10 != r0) goto L52
            return r0
        L52:
            com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl r10 = r9.this$0     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.data.lightingeffects.b r10 = r10.getLightingEffectsRepository()     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.util.cache.CachePolicy$Type r1 = com.tplink.hellotp.util.cache.CachePolicy.Type.NETWORK_ONLY     // Catch: java.lang.Exception -> L26
            r9.label = r3     // Catch: java.lang.Exception -> L26
            java.lang.Object r10 = r10.k(r1, r9)     // Catch: java.lang.Exception -> L26
            if (r10 != r0) goto L63
            return r0
        L63:
            boolean r10 = r9.$excludeCustomized     // Catch: java.lang.Exception -> L26
            if (r10 != 0) goto L89
            com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl r10 = r9.this$0     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.data.lightingeffects.b r3 = r10.getLightingEffectsRepository()     // Catch: java.lang.Exception -> L26
            com.tplink.hellotp.util.cache.CachePolicy$Type r4 = com.tplink.hellotp.util.cache.CachePolicy.Type.NETWORK_ONLY     // Catch: java.lang.Exception -> L26
            r5 = 0
            r7 = 2
            r8 = 0
            r9.label = r2     // Catch: java.lang.Exception -> L26
            r6 = r9
            java.lang.Object r10 = com.tplink.hellotp.data.lightingeffects.b.a.c(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L26
            if (r10 != r0) goto L89
            return r0
        L7c:
            com.tplink.hellotp.domain.lightingeffects.d$a r0 = com.tplink.hellotp.domain.lightingeffects.d.INSTANCE
            java.lang.String r0 = r0.a()
            java.lang.String r10 = com.tplink.hellotp.util.r.d(r10)
            com.tplink.hellotp.util.r.b(r0, r10)
        L89:
            pf0.j r10 = pf0.j.f86523a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((LightingEffectSyncDownInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
