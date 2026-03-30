package com.tplink.hellotp.service;

import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: HelloIOTCloudandAccountSettingInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.service.HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloud$2", f = "HelloIOTCloudandAccountSettingInteractor.kt", l = {}, m = "invokeSuspend")
final class HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloud$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<?>>, Object> {
    final /* synthetic */ boolean $checkAppForceUpdate;
    int label;
    final /* synthetic */ HelloIOTCloudandAccountSettingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloud$2(HelloIOTCloudandAccountSettingInteractor helloIOTCloudandAccountSettingInteractor, boolean z11, kotlin.coroutines.c<? super HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloud$2> cVar) {
        super(2, cVar);
        this.this$0 = helloIOTCloudandAccountSettingInteractor;
        this.$checkAppForceUpdate = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloud$2(this.this$0, this.$checkAppForceUpdate, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pf0.g.b(obj);
        return this.this$0.S0(this.$checkAppForceUpdate);
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return ((HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloud$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
