package com.tplink.hellotp.domain.persondetection;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectionEnableResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: EnablePersonDetectionInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/SetPersonDetectionEnableResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.persondetection.EnablePersonDetectionInteractorImpl$enablePersonDetectionCompat$1", f = "EnablePersonDetectionInteractor.kt", l = {61}, m = "invokeSuspend")
final class EnablePersonDetectionInteractorImpl$enablePersonDetectionCompat$1 extends SuspendLambda implements p<j0, c<? super IOTResponse<SetPersonDetectionEnableResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $enable;
    int label;
    final /* synthetic */ EnablePersonDetectionInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnablePersonDetectionInteractorImpl$enablePersonDetectionCompat$1(EnablePersonDetectionInteractorImpl enablePersonDetectionInteractorImpl, boolean z11, DeviceContext deviceContext, c<? super EnablePersonDetectionInteractorImpl$enablePersonDetectionCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = enablePersonDetectionInteractorImpl;
        this.$enable = z11;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new EnablePersonDetectionInteractorImpl$enablePersonDetectionCompat$1(this.this$0, this.$enable, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            EnablePersonDetectionInteractorImpl enablePersonDetectionInteractorImpl = this.this$0;
            boolean z11 = this.$enable;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = enablePersonDetectionInteractorImpl.B(z11, deviceContext, this);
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
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<SetPersonDetectionEnableResponse>> cVar) {
        return ((EnablePersonDetectionInteractorImpl$enablePersonDetectionCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
