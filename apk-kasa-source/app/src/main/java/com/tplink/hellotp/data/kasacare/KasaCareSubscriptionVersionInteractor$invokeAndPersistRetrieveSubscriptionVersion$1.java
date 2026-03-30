package com.tplink.hellotp.data.kasacare;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: KasaCareSubscriptionVersionInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor", f = "KasaCareSubscriptionVersionInteractor.kt", l = {47}, m = "invokeAndPersistRetrieveSubscriptionVersion")
final class KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KasaCareSubscriptionVersionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1(KasaCareSubscriptionVersionInteractor kasaCareSubscriptionVersionInteractor, kotlin.coroutines.c<? super KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1> cVar) {
        super(cVar);
        this.this$0 = kasaCareSubscriptionVersionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.R0(this);
    }
}
