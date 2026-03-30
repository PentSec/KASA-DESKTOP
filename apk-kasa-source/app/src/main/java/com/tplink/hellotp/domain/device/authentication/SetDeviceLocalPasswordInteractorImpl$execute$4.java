package com.tplink.hellotp.domain.device.authentication;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetLocalPasswordResponse;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SetDeviceLocalPasswordInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/SetLocalPasswordResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$execute$4", f = "SetDeviceLocalPasswordInteractor.kt", l = {98}, m = "invokeSuspend")
final class SetDeviceLocalPasswordInteractorImpl$execute$4 extends SuspendLambda implements p<j0, c<? super IOTResponse<SetLocalPasswordResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ String $rawPassword;
    int label;
    final /* synthetic */ SetDeviceLocalPasswordInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SetDeviceLocalPasswordInteractorImpl$execute$4(SetDeviceLocalPasswordInteractorImpl setDeviceLocalPasswordInteractorImpl, DeviceContext deviceContext, String str, c<? super SetDeviceLocalPasswordInteractorImpl$execute$4> cVar) {
        super(2, cVar);
        this.this$0 = setDeviceLocalPasswordInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$rawPassword = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new SetDeviceLocalPasswordInteractorImpl$execute$4(this.this$0, this.$deviceContext, this.$rawPassword, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strP;
        Object objD = b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            DeviceContext deviceContext = (DeviceContext) CollectionsKt___CollectionsKt.N(this.this$0.S0(this.$deviceContext));
            if (deviceContext == null) {
                deviceContext = this.$deviceContext;
            }
            if (this.$rawPassword.length() == 0) {
                strP = this.this$0.appConfig.P();
                if (strP == null) {
                    strP = "";
                }
            } else {
                strP = this.$rawPassword;
            }
            kotlin.jvm.internal.j.g(strP, "if (rawPassword.isEmpty(…rd ?: \"\" else rawPassword");
            SetDeviceLocalPasswordInteractorImpl setDeviceLocalPasswordInteractorImpl = this.this$0;
            this.label = 1;
            obj = setDeviceLocalPasswordInteractorImpl.V0(deviceContext, strP, this);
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
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<SetLocalPasswordResponse>> cVar) {
        return ((SetDeviceLocalPasswordInteractorImpl$execute$4) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
