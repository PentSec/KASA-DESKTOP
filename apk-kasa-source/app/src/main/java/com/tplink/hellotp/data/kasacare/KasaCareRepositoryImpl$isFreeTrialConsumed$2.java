package com.tplink.hellotp.data.kasacare;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$isFreeTrialConsumed$2", f = "KasaCareRepository.kt", l = {BR.location}, m = "invokeSuspend")
final class KasaCareRepositoryImpl$isFreeTrialConsumed$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super Boolean>, Object> {
    int label;
    final /* synthetic */ KasaCareRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareRepositoryImpl$isFreeTrialConsumed$2(KasaCareRepositoryImpl kasaCareRepositoryImpl, kotlin.coroutines.c<? super KasaCareRepositoryImpl$isFreeTrialConsumed$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareRepositoryImpl$isFreeTrialConsumed$2(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        boolean z11 = true;
        if (i11 == 0) {
            g.b(obj);
            KasaCareRepositoryImpl kasaCareRepositoryImpl = this.this$0;
            this.label = 1;
            obj = kasaCareRepositoryImpl.a1(this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        KCRetrieveKasaCareInfoResponse kCRetrieveKasaCareInfoResponse = (KCRetrieveKasaCareInfoResponse) obj;
        if (kCRetrieveKasaCareInfoResponse != null) {
            this.this$0.kasaCareInformtionPersistence.c(kCRetrieveKasaCareInfoResponse.getIsAccountFreeTrialConsumed());
        }
        if (kCRetrieveKasaCareInfoResponse != null && !kCRetrieveKasaCareInfoResponse.getIsAccountFreeTrialConsumed()) {
            z11 = false;
        }
        return kotlin.coroutines.jvm.internal.a.a(z11);
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super Boolean> cVar) {
        return ((KasaCareRepositoryImpl$isFreeTrialConsumed$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
