package com.tplink.hellotp.domain.device.psecertification;

import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import ko.Error;
import ko.Success;
import ko.b;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ProcessPSECertificationResponseInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lko/b;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.psecertification.ProcessPSECertificationResponseInteractorImpl$processReject$2", f = "ProcessPSECertificationResponseInteractor.kt", l = {}, m = "invokeSuspend")
final class ProcessPSECertificationResponseInteractorImpl$processReject$2 extends SuspendLambda implements p<j0, c<? super b<Boolean, Exception>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ ProcessPSECertificationResponseInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProcessPSECertificationResponseInteractorImpl$processReject$2(DeviceContext deviceContext, ProcessPSECertificationResponseInteractorImpl processPSECertificationResponseInteractorImpl, c<? super ProcessPSECertificationResponseInteractorImpl$processReject$2> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = processPSECertificationResponseInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new ProcessPSECertificationResponseInteractorImpl$processReject$2(this.$deviceContext, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        DeviceContext deviceContext = this.$deviceContext;
        if (deviceContext == null) {
            return new Error(new IllegalArgumentException("Device not found"));
        }
        ProcessPSECertificationResponseInteractorImpl processPSECertificationResponseInteractorImpl = this.this$0;
        if (!nd.a.INSTANCE.g(deviceContext)) {
            return new Error(new IllegalArgumentException("Device does not require certification"));
        }
        j8.a aVar = processPSECertificationResponseInteractorImpl.persistence;
        String deviceId = deviceContext.getDeviceId();
        kotlin.jvm.internal.j.g(deviceId, "it.deviceId");
        aVar.a(deviceId);
        try {
            com.tplink.hellotp.features.device.devicedeleter.c cVarA = processPSECertificationResponseInteractorImpl.deviceDeleter.a(deviceContext);
            kotlin.jvm.internal.j.g(cVarA, "deviceDeleter.resolveDeleter<DeviceContext>(it)");
            cVarA.delete(deviceContext);
        } catch (Exception e11) {
            r.b(ProcessPSECertificationResponseInteractorImpl.INSTANCE.a(), r.d(e11));
        }
        return new Success(kotlin.coroutines.jvm.internal.a.a(true));
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super b<Boolean, Exception>> cVar) {
        return ((ProcessPSECertificationResponseInteractorImpl$processReject$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
