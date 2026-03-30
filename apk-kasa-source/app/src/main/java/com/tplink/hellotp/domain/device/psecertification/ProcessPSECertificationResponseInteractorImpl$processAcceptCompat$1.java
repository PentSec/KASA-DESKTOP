package com.tplink.hellotp.domain.device.psecertification;

import com.tplinkra.iot.devices.DeviceContext;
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
@d(c = "com.tplink.hellotp.domain.device.psecertification.ProcessPSECertificationResponseInteractorImpl$processAcceptCompat$1", f = "ProcessPSECertificationResponseInteractor.kt", l = {72}, m = "invokeSuspend")
final class ProcessPSECertificationResponseInteractorImpl$processAcceptCompat$1 extends SuspendLambda implements p<j0, c<? super b<Boolean, Exception>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ ProcessPSECertificationResponseInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProcessPSECertificationResponseInteractorImpl$processAcceptCompat$1(ProcessPSECertificationResponseInteractorImpl processPSECertificationResponseInteractorImpl, DeviceContext deviceContext, c<? super ProcessPSECertificationResponseInteractorImpl$processAcceptCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = processPSECertificationResponseInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new ProcessPSECertificationResponseInteractorImpl$processAcceptCompat$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            ProcessPSECertificationResponseInteractorImpl processPSECertificationResponseInteractorImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = processPSECertificationResponseInteractorImpl.R(deviceContext, this);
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
    public final Object mo6invoke(j0 j0Var, c<? super b<Boolean, Exception>> cVar) {
        return ((ProcessPSECertificationResponseInteractorImpl$processAcceptCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
