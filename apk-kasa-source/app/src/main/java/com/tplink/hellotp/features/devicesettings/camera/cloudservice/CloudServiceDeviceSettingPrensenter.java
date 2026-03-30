package com.tplink.hellotp.features.devicesettings.camera.cloudservice;

import com.tplink.hellotp.ui.mvp.e;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.SetCloudStorageStatusRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CloudServiceDeviceSettingPrensenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingPrensenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/a;", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "Y4", "R", "Lzd0/a;", "c", "Lzd0/a;", "D8", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/cameracloudservice/a;", "d", "Lcom/tplink/hellotp/domain/cameracloudservice/a;", "E8", "()Lcom/tplink/hellotp/domain/cameracloudservice/a;", "queryCameraCloudServiceInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/cameracloudservice/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudServiceDeviceSettingPrensenter extends e<b> implements com.tplink.hellotp.features.devicesettings.camera.cloudservice.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor;

    /* JADX INFO: compiled from: CloudServiceDeviceSettingPrensenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingPrensenter$a", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CloudServiceDeviceSettingPrensenter f16273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16274e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, CloudServiceDeviceSettingPrensenter cloudServiceDeviceSettingPrensenter, boolean z11) {
            super(bVar);
            this.f16273d = cloudServiceDeviceSettingPrensenter;
            this.f16274e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            b bVar = (b) this.f16273d.B8();
            if (bVar != null) {
                bVar.V2(this.f16274e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            String errorMsg = td0.c.k(iOTResponse);
            b bVar = (b) this.f16273d.B8();
            if (bVar != null) {
                j.g(errorMsg, "errorMsg");
                bVar.a(errorMsg);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            String errorMsg = td0.c.j(iOTResponse);
            b bVar = (b) this.f16273d.B8();
            if (bVar != null) {
                j.g(errorMsg, "errorMsg");
                bVar.a(errorMsg);
            }
        }
    }

    public CloudServiceDeviceSettingPrensenter(zd0.a appConfig, com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor) {
        j.h(appConfig, "appConfig");
        j.h(queryCameraCloudServiceInteractor, "queryCameraCloudServiceInteractor");
        this.appConfig = appConfig;
        this.queryCameraCloudServiceInteractor = queryCameraCloudServiceInteractor;
    }

    /* JADX INFO: renamed from: D8, reason: from getter */
    public final zd0.a getAppConfig() {
        return this.appConfig;
    }

    /* JADX INFO: renamed from: E8, reason: from getter */
    public final com.tplink.hellotp.domain.cameracloudservice.a getQueryCameraCloudServiceInteractor() {
        return this.queryCameraCloudServiceInteractor;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.a
    public void R(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CloudServiceDeviceSettingPrensenter$queryCloudServiceSetting$1(this, deviceContext, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.a
    public void Y4(boolean z11, DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        SetCloudStorageStatusRequest setCloudStorageStatusRequest = new SetCloudStorageStatusRequest();
        setCloudStorageStatusRequest.setEnabled(z11);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setCloudStorageStatusRequest).userContext(td0.c.o(this.appConfig)).deviceContext(deviceContext).build();
        a aVar = new a(com.tplink.hellotp.util.b.a().g(deviceContext).j(td0.c.o(this.appConfig)).i(Boolean.FALSE).f(), this, z11);
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, aVar);
        }
    }
}
