package com.tplink.hellotp.data.kasacare;

import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountVersionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountVersionResponse;
import com.tplinkra.subscriptiongateway.v2.model.AccountVersion;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareSubscriptionVersionInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\"\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u000b\u0012\u0002\b\u0003\u0018\u00010\u0001¨\u0006\u00010\u0001¨\u0006\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2", f = "KasaCareSubscriptionVersionInteractor.kt", l = {}, m = "invokeSuspend")
final class KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse>, Object> {
    int label;
    final /* synthetic */ KasaCareSubscriptionVersionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2(KasaCareSubscriptionVersionInteractor kasaCareSubscriptionVersionInteractor, kotlin.coroutines.c<? super KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareSubscriptionVersionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        r.a("SubscriptVerInteractor", "Invoking Retrieve Account Subscription Request");
        IOTResponse iOTResponseInvoke = ClientFactory.getKasaCareClient().invoke(IOTRequest.builder().request(new RetrieveAccountVersionRequest()).userContext(td0.c.o(this.this$0.appConfig)).build());
        r.a("SubscriptVerInteractor", "response -> " + JsonUtils.p(iOTResponseInvoke));
        if (td0.c.q(iOTResponseInvoke)) {
            r.a("SubscriptVerInteractor", "Account Subscription Response ");
            Object data = iOTResponseInvoke.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountVersionResponse");
            RetrieveAccountVersionResponse retrieveAccountVersionResponse = (RetrieveAccountVersionResponse) data;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Account Subscription Response ");
            AccountVersion accountVersion = retrieveAccountVersionResponse.getAccountVersion();
            sb2.append(accountVersion != null ? accountVersion.getVersion() : null);
            r.a("SubscriptVerInteractor", sb2.toString());
            AccountVersion accountVersion2 = retrieveAccountVersionResponse.getAccountVersion();
            String version = accountVersion2 != null ? accountVersion2.getVersion() : null;
            if (version != null) {
                this.this$0.kasaCareInfoPersistence.s(version);
            }
        }
        return iOTResponseInvoke;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse> cVar) {
        return ((KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
