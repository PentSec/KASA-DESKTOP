package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableResponse;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledRequest;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetRunToPresetRequest;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.network.transport.http.HttpClient;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001FB\u0017\u0012\u0006\u00105\u001a\u000202\u0012\u0006\u0010;\u001a\u000206¢\u0006\u0004\bC\u0010DJ \u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J'\u0010\u0010\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J6\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002J6\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\tH\u0002J<\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0016\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J!\u0010!\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J \u0010(\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J \u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010*\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010+\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010,\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J(\u0010/\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u001a\u00101\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u00100\u001a\u00020\u000eH\u0016R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010A\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006G"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/d;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "motionEnableStatus", "personEnableStatus", "Lpf0/j;", "T8", "", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "viewModels", "", "detectionType", "R8", "(Ljava/util/List;Ljava/lang/Integer;)V", "presetIndex", "itemViewModel", "foundAllPresetActivityZones", "X8", "Y8", "b9", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetAllPresetResponse;", "iotResponse", "Q8", "V8", "O8", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "presetAttribute", "P8", "S8", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "presetSnapshotUrl", "W8", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", PreviewAudio.AUDIO_ENABLE, "a9", "Z8", ExifInterface.LATITUDE_SOUTH, "t", "X1", "isPatrolOn", "isTrackingOn", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "position", "h", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "d", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "U8", "()Lcom/tplink/hellotp/domain/device/camera/preset/a;", "getCameraPresetsInteractor", "Lcom/tplinkra/network/transport/http/HttpClient;", "e", "Lcom/tplinkra/network/transport/http/HttpClient;", "httpClient", "f", "Z", "g", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/device/camera/preset/a;)V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverviewSettingPresenter extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d> implements com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f16167k = ActivityZoneOverviewPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final HttpClient httpClient;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isPatrolOn;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isTrackingOn;

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(ActivityZoneOverviewSettingPresenter.f16167k, "onComplete ：applyPreset");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, "onFailed ：applyPreset ");
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewItemViewModel f16174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f16175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewSettingPresenter f16176g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List<ActivityZoneOverviewItemViewModel> f16177h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, boolean z11, ActivityZoneOverviewSettingPresenter activityZoneOverviewSettingPresenter, List<ActivityZoneOverviewItemViewModel> list) {
            super(bVar);
            this.f16173d = i11;
            this.f16174e = activityZoneOverviewItemViewModel;
            this.f16175f = z11;
            this.f16176g = activityZoneOverviewSettingPresenter;
            this.f16177h = list;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(ActivityZoneOverviewSettingPresenter.f16167k, "onComplete ：loadActivityZonesForPreset,  " + this.f16173d);
            if (td0.c.c(iotResponse, GetMotionDetectAreaResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse");
                this.f16174e.g(((GetMotionDetectAreaResponse) data).getDetectAreaList());
                if (!this.f16175f || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) this.f16176g.B8()) == null) {
                    return;
                }
                dVar.g4(this.f16177h);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, "onFailed ：loadActivityZonesForPreset,  " + this.f16173d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter$e", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewItemViewModel f16180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f16181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewSettingPresenter f16182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List<ActivityZoneOverviewItemViewModel> f16183h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.tplink.hellotp.util.b bVar, int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, boolean z11, ActivityZoneOverviewSettingPresenter activityZoneOverviewSettingPresenter, List<ActivityZoneOverviewItemViewModel> list) {
            super(bVar);
            this.f16179d = i11;
            this.f16180e = activityZoneOverviewItemViewModel;
            this.f16181f = z11;
            this.f16182g = activityZoneOverviewSettingPresenter;
            this.f16183h = list;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(ActivityZoneOverviewSettingPresenter.f16167k, "onComplete ：loadActivityZonesForPreset,  " + this.f16179d);
            if (td0.c.c(iotResponse, GetPersonDetectAreaResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse");
                this.f16180e.i(((GetPersonDetectAreaResponse) data).getDetectAreaList());
                if (!this.f16181f || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) this.f16182g.B8()) == null) {
                    return;
                }
                dVar.ye(this.f16183h);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, "onFailed ：loadActivityZonesForPreset,  " + this.f16179d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter$g", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewSettingPresenter f16185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16186e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16187f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f16188g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(com.tplink.hellotp.util.b bVar, ActivityZoneOverviewSettingPresenter activityZoneOverviewSettingPresenter, boolean z11, DeviceContext deviceContext, int i11) {
            super(bVar);
            this.f16185d = activityZoneOverviewSettingPresenter;
            this.f16186e = z11;
            this.f16187f = deviceContext;
            this.f16188g = i11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            r.a(ActivityZoneOverviewSettingPresenter.f16167k, "onComplete ：enablePatrolMode");
            super.d(iOTResponse);
            this.f16185d.isTrackingOn = this.f16186e;
            DeviceState deviceState = this.f16187f.getDeviceState();
            CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
            if (cameraDeviceState != null) {
                cameraDeviceState.setMotionTrackingOn(Boolean.valueOf(this.f16186e));
            }
            if (this.f16185d.isPatrolOn || this.f16185d.isTrackingOn || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) this.f16185d.B8()) == null) {
                return;
            }
            dVar.V0(this.f16188g);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, "onFailed ：enablePatrolMode");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter$h", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class h extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewSettingPresenter f16189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16190e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16191f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f16192g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.tplink.hellotp.util.b bVar, ActivityZoneOverviewSettingPresenter activityZoneOverviewSettingPresenter, boolean z11, DeviceContext deviceContext, int i11) {
            super(bVar);
            this.f16189d = activityZoneOverviewSettingPresenter;
            this.f16190e = z11;
            this.f16191f = deviceContext;
            this.f16192g = i11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            r.a(ActivityZoneOverviewSettingPresenter.f16167k, "onComplete ：enablePatrolMode");
            super.d(iOTResponse);
            this.f16189d.isPatrolOn = this.f16190e;
            DeviceState deviceState = this.f16191f.getDeviceState();
            CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
            if (cameraDeviceState != null) {
                cameraDeviceState.setPatrolModeOn(Boolean.valueOf(this.f16190e));
            }
            if (this.f16189d.isPatrolOn || this.f16189d.isTrackingOn || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) this.f16189d.B8()) == null) {
                return;
            }
            dVar.V0(this.f16192g);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, "onFailed ：enablePatrolMode");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
        }
    }

    public ActivityZoneOverviewSettingPresenter(zd0.a appConfig, com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor) {
        j.h(appConfig, "appConfig");
        j.h(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        this.appConfig = appConfig;
        this.getCameraPresetsInteractor = getCameraPresetsInteractor;
        this.httpClient = new HttpClient();
        getCameraPresetsInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ActivityZoneOverviewItemViewModel> O8(IOTResponse<GetAllPresetResponse> iotResponse) {
        GetAllPresetResponse data;
        List<PresetAttribute> listing;
        if (!td0.c.c(iotResponse, GetAllPresetResponse.class) || (data = iotResponse.getData()) == null || (listing = data.getListing()) == null) {
            return new ArrayList();
        }
        int iIntValue = 0;
        int i11 = 0;
        for (Object obj : listing) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            PresetAttribute presetAttribute = (PresetAttribute) obj;
            j.g(presetAttribute, "presetAttribute");
            P8(presetAttribute);
            i11 = i12;
        }
        Integer maximum = data.getMaximum();
        if (maximum != null) {
            j.g(maximum, "getAllPresetResponse.maximum ?: 0");
            iIntValue = maximum.intValue();
        }
        return ActivityZoneOverviewItemViewModel.INSTANCE.b(iIntValue, listing);
    }

    private final PresetAttribute P8(PresetAttribute presetAttribute) {
        String strA = li.a.a(presetAttribute.getApiServerURL(), presetAttribute.getPath(), this.appConfig.Y(), this.appConfig.X(), this.appConfig.K());
        j.g(strA, "buildPreviewSnapshotURL(…Id,\n            clientId)");
        presetAttribute.setPresetSnapshotUrl(strA);
        r.a(f16167k, "Preset index = " + presetAttribute.getIndex() + " ,snapshotURL= " + strA);
        return presetAttribute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q8(DeviceContext deviceContext, List<ActivityZoneOverviewItemViewModel> list, IOTResponse<GetAllPresetResponse> iOTResponse, boolean z11, boolean z12) {
        int iV8 = V8(iOTResponse);
        if (iV8 == 0) {
            b9();
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel = (ActivityZoneOverviewItemViewModel) obj;
            if (activityZoneOverviewItemViewModel.getPresetAttribute() != null) {
                int i14 = i12 + 1;
                if (z11) {
                    X8(i13, activityZoneOverviewItemViewModel, deviceContext, list, i14 == iV8);
                }
                if (z12) {
                    Y8(i13, activityZoneOverviewItemViewModel, deviceContext, list, i14 == iV8);
                }
                i12 = i14;
            }
            i11 = i13;
        }
    }

    private final void R8(List<ActivityZoneOverviewItemViewModel> viewModels, Integer detectionType) {
        int i11 = 0;
        for (Object obj : viewModels) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            ((ActivityZoneOverviewItemViewModel) obj).h(detectionType);
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object S8(List<ActivityZoneOverviewItemViewModel> list, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2(list, this, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    private final void T8(DeviceContext deviceContext, boolean z11, boolean z12) {
        l.d(this, null, null, new ActivityZoneOverviewSettingPresenter$getAllPresets$1(this, deviceContext, z11, z12, null), 3, null);
    }

    private final int V8(IOTResponse<GetAllPresetResponse> iotResponse) {
        GetAllPresetResponse data;
        List<PresetAttribute> listing;
        if (!td0.c.c(iotResponse, GetAllPresetResponse.class) || (data = iotResponse.getData()) == null || (listing = data.getListing()) == null) {
            return 0;
        }
        return listing.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object W8(String str, kotlin.coroutines.c<? super String> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ActivityZoneOverviewSettingPresenter$getSnapshotRefreshSignature$2(this, str, null), cVar);
    }

    private final void X8(int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, DeviceContext deviceContext, List<ActivityZoneOverviewItemViewModel> list, boolean z11) {
        R8(list, 0);
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        GetMotionDetectAreaRequest getMotionDetectAreaRequest = new GetMotionDetectAreaRequest();
        getMotionDetectAreaRequest.setViewPointIndex(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(getMotionDetectAreaRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new c(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), i11, activityZoneOverviewItemViewModel, z11, this, list));
        } catch (UnknownDeviceException e11) {
            r.b(f16167k, Log.getStackTraceString(e11));
        }
    }

    private final void Y8(int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, DeviceContext deviceContext, List<ActivityZoneOverviewItemViewModel> list, boolean z11) {
        R8(list, 1);
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        GetPersonDetectAreaRequest getPersonDetectAreaRequest = new GetPersonDetectAreaRequest();
        getPersonDetectAreaRequest.setViewPointIndex(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(getPersonDetectAreaRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new e(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), i11, activityZoneOverviewItemViewModel, z11, this, list));
        } catch (UnknownDeviceException e11) {
            r.b(f16167k, Log.getStackTraceString(e11));
        }
    }

    private final void Z8(DeviceContext deviceContext, boolean z11, int i11) {
        SetPanTiltMotionTrackingEnabledRequest setPanTiltMotionTrackingEnabledRequest = new SetPanTiltMotionTrackingEnabledRequest();
        setPanTiltMotionTrackingEnabledRequest.setEnable(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setPanTiltMotionTrackingEnabledRequest).withUserContext(td0.c.o(this.appConfig)).withDeviceContext(deviceContext).build();
        com.tplink.hellotp.util.b bVarF = new b.C0358b().j(td0.c.o(this.appConfig)).i(Boolean.FALSE).f();
        try {
            SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
            if (smartDeviceM != null) {
                smartDeviceM.invoke(iOTRequestBuild, new g(bVarF, this, z11, deviceContext, i11));
            }
        } catch (Exception e11) {
            r.c(f16167k, "Failed to set patrol mode", e11);
        }
    }

    private final void a9(DeviceContext deviceContext, boolean z11, int i11) {
        SetPatrolIsEnableRequest setPatrolIsEnableRequest = new SetPatrolIsEnableRequest();
        setPatrolIsEnableRequest.setEnable(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setPatrolIsEnableRequest).withUserContext(td0.c.o(this.appConfig)).withDeviceContext(deviceContext).build();
        com.tplink.hellotp.util.b bVarF = new b.C0358b().j(td0.c.o(this.appConfig)).i(Boolean.FALSE).f();
        try {
            SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
            if (smartDeviceM != null) {
                smartDeviceM.invoke(iOTRequestBuild, new h(bVarF, this, z11, deviceContext, i11));
            }
        } catch (Exception e11) {
            r.c(f16167k, "Failed to set patrol mode", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b9() {
        com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) B8();
        if (dVar != null) {
            dVar.g(false);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c
    public void S(DeviceContext deviceContext) {
        com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
        j.h(deviceContext, "deviceContext");
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.appConfig, deviceContext)).withRequest(new GetMotionDetectEnableRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …est)\n            .build()");
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(iOTRequestBuild, new d());
        } catch (UnknownDeviceException unused) {
            if (!C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) B8()) == null) {
                return;
            }
            dVar.N0(false);
        }
    }

    /* JADX INFO: renamed from: U8, reason: from getter */
    public final com.tplink.hellotp.domain.device.camera.preset.a getGetCameraPresetsInteractor() {
        return this.getCameraPresetsInteractor;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c
    public void V(DeviceContext deviceContext, boolean z11, boolean z12, int i11) {
        j.h(deviceContext, "deviceContext");
        this.isPatrolOn = z11;
        this.isTrackingOn = z12;
        if (z11) {
            a9(deviceContext, false, i11);
        }
        if (z12) {
            Z8(deviceContext, false, i11);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c
    public void X1(DeviceContext deviceContext, boolean z11, boolean z12) {
        j.h(deviceContext, "deviceContext");
        T8(deviceContext, z11, z12);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c
    public void h(DeviceContext deviceContext, int i11) {
        if (deviceContext == null) {
            return;
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        SetRunToPresetRequest setRunToPresetRequest = new SetRunToPresetRequest();
        setRunToPresetRequest.setIndex(Integer.valueOf(i11 + 1));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setRunToPresetRequest).withIotContext(iOTContextI).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()));
        } catch (Exception e11) {
            r.b(f16167k, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c
    public void t(DeviceContext deviceContext) {
        com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
        j.h(deviceContext, "deviceContext");
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.appConfig, deviceContext)).withRequest(new GetPersonDetectionEnableRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …est)\n            .build()");
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(iOTRequestBuild, new f());
        } catch (UnknownDeviceException e11) {
            r.b(f16167k, Log.getStackTraceString(e11));
            if (!C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) B8()) == null) {
                return;
            }
            dVar.z0(false);
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter$d", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar2;
            j.h(iotResponse, "iotResponse");
            if (!td0.c.c(iotResponse, GetMotionDetectEnableResponse.class)) {
                if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                    return;
                }
                dVar.N0(false);
                return;
            }
            Object data = iotResponse.getData();
            j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableResponse");
            GetMotionDetectEnableResponse getMotionDetectEnableResponse = (GetMotionDetectEnableResponse) data;
            if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar2 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                return;
            }
            Boolean enabled = getMotionDetectEnableResponse.getEnabled();
            j.g(enabled, "response.enabled");
            dVar2.N0(enabled.booleanValue());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, Log.getStackTraceString(iotResponse.getException()));
            if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                return;
            }
            dVar.N0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, "onFailed to load MotionDetect Enable Status");
            if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                return;
            }
            dVar.N0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingPresenter$f", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends AndroidResponseHandler {
        f() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar2;
            j.h(iotResponse, "iotResponse");
            if (!td0.c.c(iotResponse, GetPersonDetectionEnableResponse.class)) {
                if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                    return;
                }
                dVar.z0(false);
                return;
            }
            Object data = iotResponse.getData();
            j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableResponse");
            GetPersonDetectionEnableResponse getPersonDetectionEnableResponse = (GetPersonDetectionEnableResponse) data;
            if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar2 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                return;
            }
            dVar2.z0(getPersonDetectionEnableResponse.isEnable());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, Log.getStackTraceString(iotResponse.getException()));
            if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                return;
            }
            dVar.z0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d dVar;
            r.b(ActivityZoneOverviewSettingPresenter.f16167k, "onFailed to load Person Detect Enable Status");
            if (!ActivityZoneOverviewSettingPresenter.this.C8() || (dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) ActivityZoneOverviewSettingPresenter.this.B8()) == null) {
                return;
            }
            dVar.z0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
        }
    }
}
