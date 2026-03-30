package com.tplink.hellotp.domain.device.camera.multisetting;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;
import p000do.b;

/* JADX INFO: compiled from: GetMultiCameraSettingInteractorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/domain/device/camera/multisetting/GetMultiCameraSettingInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/camera/multisetting/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetDoorbellCameraSettingsResponse;", "Q0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/camera/impl/GetOutdoorCameraSettingsResponse;", "R0", "Ldo/b;", "n0", "g0", "Lzd0/a;", "m", "Lzd0/a;", "P0", "()Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GetMultiCameraSettingInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMultiCameraSettingInteractorImpl(zd0.a appConfig) {
        super(null, 1, null);
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final zd0.a getAppConfig() {
        return this.appConfig;
    }

    public Object Q0(DeviceContext deviceContext, c<? super IOTResponse<GetDoorbellCameraSettingsResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettings$2(deviceContext, this, null), cVar);
    }

    public Object R0(DeviceContext deviceContext, c<? super IOTResponse<GetOutdoorCameraSettingsResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetMultiCameraSettingInteractorImpl$getOutdoorCameraSettings$2(deviceContext, this, null), cVar);
    }

    @Override // com.tplink.hellotp.domain.device.camera.multisetting.a
    public b<IOTResponse<GetOutdoorCameraSettingsResponse>> g0(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        return io.b.b(M0(), null, null, new GetMultiCameraSettingInteractorImpl$getOutdoorCameraSettingCompat$1(this, deviceContext, null), 3, null);
    }

    @Override // com.tplink.hellotp.domain.device.camera.multisetting.a
    public b<IOTResponse<GetDoorbellCameraSettingsResponse>> n0(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        return io.b.b(M0(), null, null, new GetMultiCameraSettingInteractorImpl$getDoorbellCameraSettingsCompat$1(this, deviceContext, null), 3, null);
    }
}
