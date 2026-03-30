package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionItemViewModel;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;
import com.tplinkra.iot.devices.camera.impl.AddPresetRequest;
import com.tplinkra.iot.devices.camera.impl.AddPresetResponse;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.DeletePresetRequest;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import com.tplinkra.iot.devices.camera.impl.SetRunToPresetRequest;
import com.tplinkra.network.transport.http.HttpClient;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: CameraPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001FB\u001f\u0012\u0006\u0010.\u001a\u00020)\u0012\u0006\u00104\u001a\u00020/\u0012\u0006\u0010:\u001a\u000205¢\u0006\u0004\bC\u0010DJ\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0002J!\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0012\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\"\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0016J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010 \u001a\u00020\u0006H\u0016J\u001a\u0010$\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010 \u001a\u00020\u0006H\u0016J*\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000e2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0014\u001a\u00020\u0013J\"\u0010'\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0014\u001a\u00020\u0013J\"\u0010(\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0014\u001a\u00020\u0013R\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006G"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/b;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/a;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "", "Q8", "", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c;", "viewModels", "Lpf0/j;", "O8", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "presetSnapshotUrl", "R8", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/camera/impl/GetAllPresetResponse;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "L8", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "M8", "presetAttribute", "N8", "Ljava/lang/Runnable;", "runnable", "T8", "", "S8", "v4", "position", "defaultName", "j0", "y", "h", FirebaseAnalytics.Param.INDEX, "U8", "V8", "W8", "Lzd0/a;", "c", "Lzd0/a;", "getAppConfig", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "d", "Lcom/tplink/hellotp/model/AppManager;", "getAppManager", "()Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "e", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "P8", "()Lcom/tplink/hellotp/domain/device/camera/preset/a;", "getCameraPresetsInteractor", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "Lcom/tplinkra/network/transport/http/HttpClient;", "g", "Lcom/tplinkra/network/transport/http/HttpClient;", "httpClient", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/model/AppManager;Lcom/tplink/hellotp/domain/device/camera/preset/a;)V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPresetSelectionPresenter extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b> implements a<com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f13254k = CameraPresetSelectionPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final HttpClient httpClient;

    /* JADX INFO: compiled from: CameraPresetSelectionPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionPresenter$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CameraPresetSelectionPresenter f13264d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f13265e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13266f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, CameraPresetSelectionPresenter cameraPresetSelectionPresenter, int i11, DeviceContext deviceContext) {
            super(bVar);
            this.f13264d = cameraPresetSelectionPresenter;
            this.f13265e = i11;
            this.f13266f = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(CameraPresetSelectionPresenter.f13254k, "onComplete ：addPreset");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(CameraPresetSelectionPresenter.f13254k, Log.getStackTraceString(iotResponse.getException()));
            String errorMessage = td0.c.k(iotResponse);
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b bVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) this.f13264d.B8();
            if (bVar != null) {
                j.g(errorMessage, "errorMessage");
                bVar.C(errorMessage);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(CameraPresetSelectionPresenter.f13254k, "onFailed ：addPreset ");
            String errorMessage = td0.c.j(iotResponse);
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b bVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) this.f13264d.B8();
            if (bVar != null) {
                j.g(errorMessage, "errorMessage");
                bVar.C(errorMessage);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
            this.f13264d.W8(this.f13265e + 1, iotResponse, this.f13266f);
        }
    }

    /* JADX INFO: compiled from: CameraPresetSelectionPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionPresenter$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CameraPresetSelectionPresenter f13267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f13268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13269f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, CameraPresetSelectionPresenter cameraPresetSelectionPresenter, int i11, DeviceContext deviceContext) {
            super(bVar);
            this.f13267d = cameraPresetSelectionPresenter;
            this.f13268e = i11;
            this.f13269f = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(CameraPresetSelectionPresenter.f13254k, "onComplete ：addPreset");
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b bVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) this.f13267d.B8();
            if (bVar != null) {
                bVar.i6(this.f13268e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(CameraPresetSelectionPresenter.f13254k, Log.getStackTraceString(iotResponse.getException()));
            String errorMessage = td0.c.k(iotResponse);
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b bVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) this.f13267d.B8();
            if (bVar != null) {
                j.g(errorMessage, "errorMessage");
                bVar.C(errorMessage);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(CameraPresetSelectionPresenter.f13254k, "onFailed ：addPreset ");
            String errorMessage = td0.c.j(iotResponse);
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b bVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) this.f13267d.B8();
            if (bVar != null) {
                j.g(errorMessage, "errorMessage");
                bVar.C(errorMessage);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b bVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) this.f13267d.B8();
            if (bVar != null) {
                bVar.o0(false, this.f13268e);
            }
            this.f13267d.V8(this.f13268e + 1, iotResponse, this.f13269f);
        }
    }

    public CameraPresetSelectionPresenter(zd0.a appConfig, AppManager appManager, com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor) {
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        j.h(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        this.appConfig = appConfig;
        this.appManager = appManager;
        this.getCameraPresetsInteractor = getCameraPresetsInteractor;
        this.handler = new Handler(Looper.getMainLooper());
        this.httpClient = new HttpClient();
        getCameraPresetsInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CameraPresetSelectionItemViewModel> L8(IOTResponse<GetAllPresetResponse> iotResponse, DeviceContext deviceContext) {
        List<PresetAttribute> listing;
        if (!td0.c.c(iotResponse, GetAllPresetResponse.class)) {
            return new ArrayList();
        }
        GetAllPresetResponse data = iotResponse != null ? iotResponse.getData() : null;
        if (data != null && (listing = data.getListing()) != null) {
            int i11 = 0;
            for (Object obj : listing) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.r.r();
                }
                PresetAttribute presetAttribute = (PresetAttribute) obj;
                j.g(presetAttribute, "presetAttribute");
                N8(presetAttribute);
                i11 = i12;
            }
            List<CameraPresetSelectionItemViewModel> listG = CameraPresetSelectionItemViewModel.Companion.g(CameraPresetSelectionItemViewModel.INSTANCE, 0, listing, !S8(deviceContext), 1, null);
            if (listG != null) {
                return listG;
            }
        }
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PresetAttribute M8(IOTResponse<?> iotResponse) {
        PresetAttribute presetAttribute;
        if (td0.c.c(iotResponse, AddPresetResponse.class)) {
            Object data = iotResponse.getData();
            AddPresetResponse addPresetResponse = data instanceof AddPresetResponse ? (AddPresetResponse) data : null;
            if (addPresetResponse != null && (presetAttribute = addPresetResponse.getPresetAttribute()) != null) {
                return N8(presetAttribute);
            }
        }
        return null;
    }

    private final PresetAttribute N8(PresetAttribute presetAttribute) {
        String strA = li.a.a(presetAttribute.getApiServerURL(), presetAttribute.getPath(), this.appConfig.Y(), this.appConfig.X(), this.appConfig.K());
        j.g(strA, "buildPreviewSnapshotURL(…                clientId)");
        presetAttribute.setPresetSnapshotUrl(strA);
        r.a(f13254k, "Preset index = " + presetAttribute.getIndex() + " ,snapshotURL= " + strA);
        return presetAttribute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object O8(List<CameraPresetSelectionItemViewModel> list, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new CameraPresetSelectionPresenter$formatViewModelWithSnapshotRefreshSignature$2(list, this, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q8(IOTResponse<?> iotResponse) {
        if (!td0.c.c(iotResponse, GetAllPresetResponse.class)) {
            return 0;
        }
        Object data = iotResponse != null ? iotResponse.getData() : null;
        GetAllPresetResponse getAllPresetResponse = data instanceof GetAllPresetResponse ? (GetAllPresetResponse) data : null;
        Integer maximum = getAllPresetResponse != null ? getAllPresetResponse.getMaximum() : null;
        if (maximum == null) {
            return 0;
        }
        return maximum.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object R8(String str, kotlin.coroutines.c<? super String> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CameraPresetSelectionPresenter$getSnapshotRefreshSignature$2(this, str, null), cVar);
    }

    private final boolean S8(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T8(Runnable runnable) {
        this.handler.post(runnable);
    }

    /* JADX INFO: renamed from: P8, reason: from getter */
    public final com.tplink.hellotp.domain.device.camera.preset.a getGetCameraPresetsInteractor() {
        return this.getCameraPresetsInteractor;
    }

    public final void U8(int i11, String defaultName, IOTResponse<?> iotResponse, DeviceContext deviceContext) {
        j.h(defaultName, "defaultName");
        j.h(iotResponse, "iotResponse");
        j.h(deviceContext, "deviceContext");
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractPanTiltZoomCamera.addPreset).c("value", i11).c("value_2", 1).e("value_3", defaultName).c("error_code", AnalyticsUtil.e(iotResponse)).g(AnalyticsUtil.a(deviceContext)).h());
    }

    public final void V8(int i11, IOTResponse<?> iotResponse, DeviceContext deviceContext) {
        j.h(iotResponse, "iotResponse");
        j.h(deviceContext, "deviceContext");
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, "deletePreset").c("value", i11).c("error_code", AnalyticsUtil.e(iotResponse)).g(AnalyticsUtil.a(deviceContext)).h());
    }

    public final void W8(int i11, IOTResponse<?> iotResponse, DeviceContext deviceContext) {
        j.h(iotResponse, "iotResponse");
        j.h(deviceContext, "deviceContext");
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractPanTiltZoomCamera.setRunToPreset).c("value", i11).c("error_code", AnalyticsUtil.e(iotResponse)).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.a
    public void h(DeviceContext deviceContext, int i11) {
        if (deviceContext == null) {
            return;
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        SetRunToPresetRequest setRunToPresetRequest = new SetRunToPresetRequest();
        setRunToPresetRequest.setIndex(Integer.valueOf(i11 + 1));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setRunToPresetRequest).withIotContext(iOTContextI).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this, i11, deviceContext));
        } catch (Exception e11) {
            r.b(f13254k, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.a
    public void j0(DeviceContext deviceContext, int i11, String defaultName) {
        j.h(defaultName, "defaultName");
        if (deviceContext == null) {
            return;
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        AddPresetRequest addPresetRequest = new AddPresetRequest();
        addPresetRequest.setIndex(Integer.valueOf(i11 + 1));
        addPresetRequest.setName(defaultName);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(addPresetRequest).withIotContext(iOTContextI).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new CameraPresetSelectionPresenter$addPreset$1(this, i11, defaultName, deviceContext));
        } catch (Exception e11) {
            r.b(f13254k, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.a
    public void v4(DeviceContext deviceContext) {
        if (deviceContext != null) {
            l.d(this, null, null, new CameraPresetSelectionPresenter$getAllPreset$1$1(this, deviceContext, deviceContext, null), 3, null);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.a
    public void y(DeviceContext deviceContext, int i11) {
        if (deviceContext == null) {
            return;
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        DeletePresetRequest deletePresetRequest = new DeletePresetRequest();
        deletePresetRequest.setIndex(Integer.valueOf(i11 + 1));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(deletePresetRequest).withIotContext(iOTContextI).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new c(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this, i11, deviceContext));
        } catch (Exception e11) {
            r.b(f13254k, Log.getStackTraceString(e11));
        }
    }
}
