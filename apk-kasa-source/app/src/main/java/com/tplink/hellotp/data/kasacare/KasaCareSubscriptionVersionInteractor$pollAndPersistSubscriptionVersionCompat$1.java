package com.tplink.hellotp.data.kasacare;

import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareSubscriptionVersionInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$pollAndPersistSubscriptionVersionCompat$1", f = "KasaCareSubscriptionVersionInteractor.kt", l = {43}, m = "invokeSuspend")
final class KasaCareSubscriptionVersionInteractor$pollAndPersistSubscriptionVersionCompat$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<?>>, Object> {
    int label;
    final /* synthetic */ KasaCareSubscriptionVersionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareSubscriptionVersionInteractor$pollAndPersistSubscriptionVersionCompat$1(KasaCareSubscriptionVersionInteractor kasaCareSubscriptionVersionInteractor, kotlin.coroutines.c<? super KasaCareSubscriptionVersionInteractor$pollAndPersistSubscriptionVersionCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareSubscriptionVersionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareSubscriptionVersionInteractor$pollAndPersistSubscriptionVersionCompat$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            KasaCareSubscriptionVersionInteractor kasaCareSubscriptionVersionInteractor = this.this$0;
            this.label = 1;
            obj = kasaCareSubscriptionVersionInteractor.R0(this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return ((KasaCareSubscriptionVersionInteractor$pollAndPersistSubscriptionVersionCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
