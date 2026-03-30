package com.tplink.hellotp.data.lightingeffects;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: LightingEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl$clearLocalStorage$2", f = "LightingEffectsRepository.kt", l = {99, 100, 101}, m = "invokeSuspend")
final class LightingEffectsRepositoryImpl$clearLocalStorage$2 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    int label;
    final /* synthetic */ LightingEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightingEffectsRepositoryImpl$clearLocalStorage$2(LightingEffectsRepositoryImpl lightingEffectsRepositoryImpl, c<? super LightingEffectsRepositoryImpl$clearLocalStorage$2> cVar) {
        super(2, cVar);
        this.this$0 = lightingEffectsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new LightingEffectsRepositoryImpl$clearLocalStorage$2(this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            pf0.g.b(r6)
            goto L55
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            pf0.g.b(r6)
            goto L46
        L21:
            pf0.g.b(r6)
            goto L37
        L25:
            pf0.g.b(r6)
            com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl r6 = r5.this$0
            com.tplink.hellotp.data.lightingeffects.predefined.a r6 = com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl.O0(r6)
            r5.label = r4
            java.lang.Object r6 = r6.a(r5)
            if (r6 != r0) goto L37
            return r0
        L37:
            com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl r6 = r5.this$0
            com.tplink.hellotp.data.lightingeffects.custom.c r6 = com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl.N0(r6)
            r5.label = r3
            java.lang.Object r6 = r6.a(r5)
            if (r6 != r0) goto L46
            return r0
        L46:
            com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl r6 = r5.this$0
            com.tplink.hellotp.data.lightingeffects.predefined.template.a r6 = com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl.P0(r6)
            r5.label = r2
            java.lang.Object r6 = r6.a(r5)
            if (r6 != r0) goto L55
            return r0
        L55:
            pf0.j r6 = pf0.j.f86523a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl$clearLocalStorage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((LightingEffectsRepositoryImpl$clearLocalStorage$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
