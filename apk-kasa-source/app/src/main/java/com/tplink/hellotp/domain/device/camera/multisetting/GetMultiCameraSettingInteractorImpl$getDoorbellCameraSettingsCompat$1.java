package com.tplink.hellotp.domain.device.camera.multisetting;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: GetMultiCameraSettingInteractorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetDoorbellCameraSettingsResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.camera.multisetting.GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettingsCompat$1", f = "GetMultiCameraSettingInteractorImpl.kt", l = {71}, m = "invokeSuspend")
final class GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettingsCompat$1 extends SuspendLambda implements p<j0, c<? super IOTResponse<GetDoorbellCameraSettingsResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ GetMultiCameraSettingInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettingsCompat$1(GetMultiCameraSettingInteractorImpl getMultiCameraSettingInteractorImpl, DeviceContext deviceContext, c<? super GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettingsCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = getMultiCameraSettingInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettingsCompat$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            GetMultiCameraSettingInteractorImpl getMultiCameraSettingInteractorImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = getMultiCameraSettingInteractorImpl.Q0(deviceContext, this);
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
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<GetDoorbellCameraSettingsResponse>> cVar) {
        return ((GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettingsCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
