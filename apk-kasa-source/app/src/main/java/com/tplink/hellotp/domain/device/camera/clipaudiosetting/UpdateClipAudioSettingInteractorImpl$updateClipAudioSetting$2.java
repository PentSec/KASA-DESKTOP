package com.tplink.hellotp.domain.device.camera.clipaudiosetting;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.SetClipAudioEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetClipAudioEnableResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: UpdateClipAudioSettingInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/SetClipAudioEnableResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.camera.clipaudiosetting.UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2", f = "UpdateClipAudioSettingInteractor.kt", l = {46}, m = "invokeSuspend")
final class UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2 extends SuspendLambda implements p<j0, c<? super IOTResponse<SetClipAudioEnableResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $enable;
    int label;
    final /* synthetic */ UpdateClipAudioSettingInteractorImpl this$0;

    /* JADX INFO: compiled from: UpdateClipAudioSettingInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/camera/clipaudiosetting/UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2(DeviceContext deviceContext, UpdateClipAudioSettingInteractorImpl updateClipAudioSettingInteractorImpl, boolean z11, c<? super UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = updateClipAudioSettingInteractorImpl;
        this.$enable = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2(this.$deviceContext, this.this$0, this.$enable, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            a aVar = new a(com.tplink.hellotp.util.b.a().g(this.$deviceContext).j(td0.c.o(this.this$0.appConfig)).i(kotlin.coroutines.jvm.internal.a.a(false)).f());
            SetClipAudioEnableRequest setClipAudioEnableRequest = new SetClipAudioEnableRequest();
            setClipAudioEnableRequest.setEnabled(kotlin.coroutines.jvm.internal.a.a(this.$enable));
            IOTRequest iotRequest = IOTRequest.builder().request(setClipAudioEnableRequest).deviceContext(this.$deviceContext).userContext(td0.c.o(this.this$0.appConfig)).build();
            UpdateClipAudioSettingInteractorImpl updateClipAudioSettingInteractorImpl = this.this$0;
            kotlin.jvm.internal.j.g(iotRequest, "iotRequest");
            this.label = 1;
            obj = updateClipAudioSettingInteractorImpl.p(iotRequest, aVar, this);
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
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<SetClipAudioEnableResponse>> cVar) {
        return ((UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
