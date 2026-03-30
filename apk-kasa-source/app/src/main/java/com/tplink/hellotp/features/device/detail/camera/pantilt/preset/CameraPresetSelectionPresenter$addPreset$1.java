package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseHandler;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.AddPresetResponse;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CameraPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016J\u0016\u0010\u0007\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionPresenter$addPreset$1", "Lcom/tplinkra/iot/IOTResponseHandler;", "Lcom/tplinkra/iot/devices/camera/impl/AddPresetResponse;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "onComplete", "onFailed", "onException", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPresetSelectionPresenter$addPreset$1 extends IOTResponseHandler<AddPresetResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CameraPresetSelectionPresenter f13260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f13261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f13262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ DeviceContext f13263d;

    CameraPresetSelectionPresenter$addPreset$1(CameraPresetSelectionPresenter cameraPresetSelectionPresenter, int i11, String str, DeviceContext deviceContext) {
        this.f13260a = cameraPresetSelectionPresenter;
        this.f13261b = i11;
        this.f13262c = str;
        this.f13263d = deviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(IOTResponse iotResponse, CameraPresetSelectionPresenter this$0, int i11, String defaultName, DeviceContext deviceContext) {
        j.h(iotResponse, "$iotResponse");
        j.h(this$0, "this$0");
        j.h(defaultName, "$defaultName");
        String errorMessage = td0.c.k(iotResponse);
        b bVar = (b) this$0.B8();
        if (bVar != null) {
            bVar.o0(false, i11);
        }
        b bVar2 = (b) this$0.B8();
        if (bVar2 != null) {
            j.g(errorMessage, "errorMessage");
            bVar2.C(errorMessage);
        }
        this$0.U8(i11 + 1, defaultName, iotResponse, deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(IOTResponse iotResponse, CameraPresetSelectionPresenter this$0, int i11, String defaultName, DeviceContext deviceContext) {
        j.h(iotResponse, "$iotResponse");
        j.h(this$0, "this$0");
        j.h(defaultName, "$defaultName");
        String errorMessage = td0.c.j(iotResponse);
        b bVar = (b) this$0.B8();
        if (bVar != null) {
            bVar.o0(false, i11);
        }
        b bVar2 = (b) this$0.B8();
        if (bVar2 != null) {
            j.g(errorMessage, "errorMessage");
            bVar2.C(errorMessage);
        }
        this$0.U8(i11 + 1, defaultName, iotResponse, deviceContext);
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onComplete(IOTResponse<AddPresetResponse> iotResponse) {
        j.h(iotResponse, "iotResponse");
        r.a(CameraPresetSelectionPresenter.f13254k, "onComplete ：addPreset");
        try {
            Thread.sleep(1000L);
            PresetAttribute presetAttributeM8 = this.f13260a.M8(iotResponse);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            CameraPresetSelectionPresenter cameraPresetSelectionPresenter = this.f13260a;
            l.d(cameraPresetSelectionPresenter, null, null, new CameraPresetSelectionPresenter$addPreset$1$onComplete$1(presetAttributeM8, ref$ObjectRef, cameraPresetSelectionPresenter, this.f13261b, this.f13262c, iotResponse, this.f13263d, null), 3, null);
        } catch (InterruptedException e11) {
            r.b(CameraPresetSelectionPresenter.f13254k, e11.getMessage());
        }
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onException(final IOTResponse<AddPresetResponse> iotResponse) {
        j.h(iotResponse, "iotResponse");
        r.b(CameraPresetSelectionPresenter.f13254k, Log.getStackTraceString(iotResponse.getException()));
        final CameraPresetSelectionPresenter cameraPresetSelectionPresenter = this.f13260a;
        final int i11 = this.f13261b;
        final String str = this.f13262c;
        final DeviceContext deviceContext = this.f13263d;
        cameraPresetSelectionPresenter.T8(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.preset.d
            @Override // java.lang.Runnable
            public final void run() {
                CameraPresetSelectionPresenter$addPreset$1.c(iotResponse, cameraPresetSelectionPresenter, i11, str, deviceContext);
            }
        });
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onFailed(final IOTResponse<AddPresetResponse> iotResponse) {
        j.h(iotResponse, "iotResponse");
        r.b(CameraPresetSelectionPresenter.f13254k, "onFailed ：addPreset ");
        final CameraPresetSelectionPresenter cameraPresetSelectionPresenter = this.f13260a;
        final int i11 = this.f13261b;
        final String str = this.f13262c;
        final DeviceContext deviceContext = this.f13263d;
        cameraPresetSelectionPresenter.T8(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.preset.e
            @Override // java.lang.Runnable
            public final void run() {
                CameraPresetSelectionPresenter$addPreset$1.d(iotResponse, cameraPresetSelectionPresenter, i11, str, deviceContext);
            }
        });
    }
}
