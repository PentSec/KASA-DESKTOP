package com.tplink.hellotp.data.kasacare;

import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.kasacare.v3.impl.KCRetrieveActiveAccountSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveActiveAccountSubscriptionResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$invoke$2", f = "KasaCareRepository.kt", l = {}, m = "invokeSuspend")
final class KasaCareRepositoryImpl$invoke$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super KasaCarePlan>, Object> {
    final /* synthetic */ UserContext $userContext;
    int label;
    final /* synthetic */ KasaCareRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareRepositoryImpl$invoke$2(UserContext userContext, KasaCareRepositoryImpl kasaCareRepositoryImpl, kotlin.coroutines.c<? super KasaCareRepositoryImpl$invoke$2> cVar) {
        super(2, cVar);
        this.$userContext = userContext;
        this.this$0 = kasaCareRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareRepositoryImpl$invoke$2(this.$userContext, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        IOTResponse response = this.this$0.kasaCareClient.invoke(new IOTRequest.RequestBuilder().request(new KCRetrieveActiveAccountSubscriptionRequest()).userContext(this.$userContext).build());
        KasaCareRepositoryImpl kasaCareRepositoryImpl = this.this$0;
        kotlin.jvm.internal.j.g(response, "response");
        if (!kasaCareRepositoryImpl.h1(response)) {
            return this.this$0.b1((KCRetrieveActiveAccountSubscriptionResponse) response.getData());
        }
        String userEmailSHA = Utils.b0(this.$userContext.getEmail());
        CoroutinesCache coroutinesCacheZ0 = this.this$0.Z0();
        kotlin.jvm.internal.j.g(userEmailSHA, "userEmailSHA");
        coroutinesCacheZ0.c(userEmailSHA);
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super KasaCarePlan> cVar) {
        return ((KasaCareRepositoryImpl$invoke$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
