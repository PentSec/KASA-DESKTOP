package com.tplink.hellotp.domain.lightingeffects;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: LightingEffectSyncDownInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl$executeCompat$1", f = "LightingEffectSyncDownInteractor.kt", l = {66}, m = "invokeSuspend")
final class LightingEffectSyncDownInteractorImpl$executeCompat$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ boolean $excludeCustomized;
    int label;
    final /* synthetic */ LightingEffectSyncDownInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightingEffectSyncDownInteractorImpl$executeCompat$1(LightingEffectSyncDownInteractorImpl lightingEffectSyncDownInteractorImpl, boolean z11, kotlin.coroutines.c<? super LightingEffectSyncDownInteractorImpl$executeCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = lightingEffectSyncDownInteractorImpl;
        this.$excludeCustomized = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LightingEffectSyncDownInteractorImpl$executeCompat$1(this.this$0, this.$excludeCustomized, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            LightingEffectSyncDownInteractorImpl lightingEffectSyncDownInteractorImpl = this.this$0;
            boolean z11 = this.$excludeCustomized;
            this.label = 1;
            if (lightingEffectSyncDownInteractorImpl.H0(z11, this) == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((LightingEffectSyncDownInteractorImpl$executeCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
