package com.tplink.hellotp.domain.device.camera.preset;

import com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: GetCameraPresetsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/domain/device/camera/preset/GetCameraPresetsInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetAllPresetResponse;", "v0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lzd0/a;", "m", "Lzd0/a;", "P0", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/device/common/AuthenticatingIOTDeviceInteractor;", "authenticatingIOTDeviceInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/device/common/AuthenticatingIOTDeviceInteractor;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GetCameraPresetsInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCameraPresetsInteractorImpl(zd0.a appConfig, AuthenticatingIOTDeviceInteractor authenticatingIOTDeviceInteractor) {
        super(authenticatingIOTDeviceInteractor);
        j.h(appConfig, "appConfig");
        j.h(authenticatingIOTDeviceInteractor, "authenticatingIOTDeviceInteractor");
        this.appConfig = appConfig;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final zd0.a getAppConfig() {
        return this.appConfig;
    }

    @Override // com.tplink.hellotp.domain.device.camera.preset.a
    public Object v0(DeviceContext deviceContext, c<? super IOTResponse<GetAllPresetResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetCameraPresetsInteractorImpl$execute$2(this, deviceContext, null), cVar);
    }
}
