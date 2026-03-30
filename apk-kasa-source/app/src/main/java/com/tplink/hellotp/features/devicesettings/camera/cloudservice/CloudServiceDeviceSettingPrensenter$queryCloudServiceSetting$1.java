package com.tplink.hellotp.features.devicesettings.camera.cloudservice;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetCloudStorageStatusResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CloudServiceDeviceSettingPrensenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.cloudservice.CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1", f = "CloudServiceDeviceSettingPrensenter.kt", l = {81}, m = "invokeSuspend")
final class CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CloudServiceDeviceSettingPrensenter this$0;

    /* JADX INFO: compiled from: CloudServiceDeviceSettingPrensenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1$a", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CloudServiceDeviceSettingPrensenter f16275d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, CloudServiceDeviceSettingPrensenter cloudServiceDeviceSettingPrensenter) {
            super(bVar);
            this.f16275d = cloudServiceDeviceSettingPrensenter;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            GetCloudStorageStatusResponse getCloudStorageStatusResponse = data instanceof GetCloudStorageStatusResponse ? (GetCloudStorageStatusResponse) data : null;
            b bVar = (b) this.f16275d.B8();
            if (bVar != null) {
                boolean z11 = false;
                if (getCloudStorageStatusResponse != null && getCloudStorageStatusResponse.isEnabled()) {
                    z11 = true;
                }
                bVar.X0(z11);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            String errorMsg = td0.c.k(iOTResponse);
            b bVar = (b) this.f16275d.B8();
            if (bVar != null) {
                kotlin.jvm.internal.j.g(errorMsg, "errorMsg");
                bVar.a(errorMsg);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            String errorMsg = td0.c.j(iOTResponse);
            b bVar = (b) this.f16275d.B8();
            if (bVar != null) {
                kotlin.jvm.internal.j.g(errorMsg, "errorMsg");
                bVar.a(errorMsg);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1(CloudServiceDeviceSettingPrensenter cloudServiceDeviceSettingPrensenter, DeviceContext deviceContext, kotlin.coroutines.c<? super CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1> cVar) {
        super(2, cVar);
        this.this$0 = cloudServiceDeviceSettingPrensenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.domain.cameracloudservice.a aVarE8 = this.this$0.getQueryCameraCloudServiceInteractor();
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = aVarE8.r(deviceContext, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        new a(com.tplink.hellotp.util.b.a().g(this.$deviceContext).j(td0.c.o(this.this$0.getAppConfig())).i(kotlin.coroutines.jvm.internal.a.a(false)).f(), this.this$0).handle((IOTResponse) obj);
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
