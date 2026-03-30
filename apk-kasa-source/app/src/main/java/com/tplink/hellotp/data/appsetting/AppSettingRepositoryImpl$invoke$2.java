package com.tplink.hellotp.data.appsetting;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.factory.ContextFactory;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\"\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u000b\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/tplinkra/iot/common/Request;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$2", f = "AppSettingRepositoryImpl.kt", l = {}, m = "invokeSuspend")
final class AppSettingRepositoryImpl$invoke$2 extends SuspendLambda implements p<j0, c<? super IOTResponse>, Object> {

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ Request $request;
    int label;
    final /* synthetic */ AppSettingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl;TT;Lkotlin/coroutines/c<-Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl$invoke$2;>;)V */
    AppSettingRepositoryImpl$invoke$2(AppSettingRepositoryImpl appSettingRepositoryImpl, Request request, c cVar) {
        super(2, cVar);
        this.this$0 = appSettingRepositoryImpl;
        this.$request = request;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new AppSettingRepositoryImpl$invoke$2(this.this$0, this.$request, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(ContextFactory.b(td0.c.o(this.this$0.appConfig), null)).withRequest(this.$request).build();
        IOTResponse iOTResponseInvoke = this.this$0.appSettingClient.invoke(iOTRequestBuild);
        iOTResponseInvoke.setRequestId(iOTRequestBuild.getRequestId());
        iOTResponseInvoke.setCorrelationId(iOTRequestBuild.getCorrelationId());
        return iOTResponseInvoke;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse> cVar) {
        return ((AppSettingRepositoryImpl$invoke$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
