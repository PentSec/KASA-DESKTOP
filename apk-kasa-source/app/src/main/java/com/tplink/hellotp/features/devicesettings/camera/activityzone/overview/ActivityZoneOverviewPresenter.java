package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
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
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse;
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

/* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001DB\u0017\u0012\u0006\u00103\u001a\u000200\u0012\u0006\u00109\u001a\u000204¢\u0006\u0004\bA\u0010BJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ6\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J6\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J=\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J!\u0010\u001f\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J \u0010(\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J \u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J!\u0010*\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b*\u0010\nJ(\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u001a\u0010/\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020\u0006H\u0016R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0017\u00109\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010+\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006E"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/d;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "detectionType", "Lpf0/j;", "U8", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)V", "presetIndex", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "itemViewModel", "", "viewModels", "", "foundAllPresetActivityZones", "Y8", "Z8", "c9", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetAllPresetResponse;", "iotResponse", "R8", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/util/List;Lcom/tplinkra/iot/IOTResponse;Ljava/lang/Integer;)V", "W8", "P8", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "presetAttribute", "Q8", "T8", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "S8", "(Ljava/util/List;Ljava/lang/Integer;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "presetSnapshotUrl", "X8", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", PreviewAudio.AUDIO_ENABLE, "b9", "a9", "D7", "isPatrolOn", "isTrackingOn", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "position", "h", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "d", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "V8", "()Lcom/tplink/hellotp/domain/device/camera/preset/a;", "getCameraPresetsInteractor", "Lcom/tplinkra/network/transport/http/HttpClient;", "e", "Lcom/tplinkra/network/transport/http/HttpClient;", "httpClient", "f", "Z", "g", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/device/camera/preset/a;)V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverviewPresenter extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e> implements com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f16098k = ActivityZoneOverviewPresenter.class.getSimpleName();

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

    /* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewPresenter$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(ActivityZoneOverviewPresenter.f16098k, "onComplete ：applyPreset");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(ActivityZoneOverviewPresenter.f16098k, Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewPresenter.f16098k, "onFailed ：applyPreset ");
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewPresenter$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewItemViewModel f16105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f16106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewPresenter f16107g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List<ActivityZoneOverviewItemViewModel> f16108h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, boolean z11, ActivityZoneOverviewPresenter activityZoneOverviewPresenter, List<ActivityZoneOverviewItemViewModel> list) {
            super(bVar);
            this.f16104d = i11;
            this.f16105e = activityZoneOverviewItemViewModel;
            this.f16106f = z11;
            this.f16107g = activityZoneOverviewPresenter;
            this.f16108h = list;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e eVar;
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(ActivityZoneOverviewPresenter.f16098k, "onComplete ：loadActivityZonesForPreset,  " + this.f16104d);
            if (td0.c.c(iotResponse, GetMotionDetectAreaResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse");
                this.f16105e.g(((GetMotionDetectAreaResponse) data).getDetectAreaList());
                if (!this.f16106f || (eVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e) this.f16107g.B8()) == null) {
                    return;
                }
                eVar.Ub(this.f16108h);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(ActivityZoneOverviewPresenter.f16098k, Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewPresenter.f16098k, "onFailed ：loadActivityZonesForPreset,  " + this.f16104d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
            this.f16107g.c9();
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewPresenter$d", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewItemViewModel f16110e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f16111f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewPresenter f16112g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List<ActivityZoneOverviewItemViewModel> f16113h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, boolean z11, ActivityZoneOverviewPresenter activityZoneOverviewPresenter, List<ActivityZoneOverviewItemViewModel> list) {
            super(bVar);
            this.f16109d = i11;
            this.f16110e = activityZoneOverviewItemViewModel;
            this.f16111f = z11;
            this.f16112g = activityZoneOverviewPresenter;
            this.f16113h = list;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e eVar;
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(ActivityZoneOverviewPresenter.f16098k, "onComplete ：loadActivityZonesForPreset,  " + this.f16109d);
            if (td0.c.c(iotResponse, GetPersonDetectAreaResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse");
                this.f16110e.g(((GetPersonDetectAreaResponse) data).getDetectAreaList());
                if (!this.f16111f || (eVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e) this.f16112g.B8()) == null) {
                    return;
                }
                eVar.Ub(this.f16113h);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(ActivityZoneOverviewPresenter.f16098k, Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(ActivityZoneOverviewPresenter.f16098k, "onFailed ：loadActivityZonesForPreset,  " + this.f16109d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
            this.f16112g.c9();
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewPresenter$e", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewPresenter f16114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16115e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16116f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f16117g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.tplink.hellotp.util.b bVar, ActivityZoneOverviewPresenter activityZoneOverviewPresenter, boolean z11, DeviceContext deviceContext, int i11) {
            super(bVar);
            this.f16114d = activityZoneOverviewPresenter;
            this.f16115e = z11;
            this.f16116f = deviceContext;
            this.f16117g = i11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e eVar;
            r.a(ActivityZoneOverviewPresenter.f16098k, "onComplete ：enablePatrolMode");
            super.d(iOTResponse);
            this.f16114d.isTrackingOn = this.f16115e;
            DeviceState deviceState = this.f16116f.getDeviceState();
            CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
            if (cameraDeviceState != null) {
                cameraDeviceState.setMotionTrackingOn(Boolean.valueOf(this.f16115e));
            }
            if (this.f16114d.isPatrolOn || this.f16114d.isTrackingOn || (eVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e) this.f16114d.B8()) == null) {
                return;
            }
            eVar.V0(this.f16117g);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(ActivityZoneOverviewPresenter.f16098k, Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(ActivityZoneOverviewPresenter.f16098k, "onFailed ：enablePatrolMode");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewPresenter$f", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ActivityZoneOverviewPresenter f16118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16120f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f16121g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(com.tplink.hellotp.util.b bVar, ActivityZoneOverviewPresenter activityZoneOverviewPresenter, boolean z11, DeviceContext deviceContext, int i11) {
            super(bVar);
            this.f16118d = activityZoneOverviewPresenter;
            this.f16119e = z11;
            this.f16120f = deviceContext;
            this.f16121g = i11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e eVar;
            r.a(ActivityZoneOverviewPresenter.f16098k, "onComplete ：enablePatrolMode");
            super.d(iOTResponse);
            this.f16118d.isPatrolOn = this.f16119e;
            DeviceState deviceState = this.f16120f.getDeviceState();
            CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
            if (cameraDeviceState != null) {
                cameraDeviceState.setPatrolModeOn(Boolean.valueOf(this.f16119e));
            }
            if (this.f16118d.isPatrolOn || this.f16118d.isTrackingOn || (eVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e) this.f16118d.B8()) == null) {
                return;
            }
            eVar.V0(this.f16121g);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(ActivityZoneOverviewPresenter.f16098k, Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(ActivityZoneOverviewPresenter.f16098k, "onFailed ：enablePatrolMode");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
        }
    }

    public ActivityZoneOverviewPresenter(zd0.a appConfig, com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor) {
        j.h(appConfig, "appConfig");
        j.h(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        this.appConfig = appConfig;
        this.getCameraPresetsInteractor = getCameraPresetsInteractor;
        this.httpClient = new HttpClient();
        getCameraPresetsInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ActivityZoneOverviewItemViewModel> P8(IOTResponse<GetAllPresetResponse> iotResponse) {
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
            Q8(presetAttribute);
            i11 = i12;
        }
        Integer maximum = data.getMaximum();
        if (maximum != null) {
            j.g(maximum, "getAllPresetResponse.maximum ?: 0");
            iIntValue = maximum.intValue();
        }
        return ActivityZoneOverviewItemViewModel.INSTANCE.b(iIntValue, listing);
    }

    private final PresetAttribute Q8(PresetAttribute presetAttribute) {
        String strA = li.a.a(presetAttribute.getApiServerURL(), presetAttribute.getPath(), this.appConfig.Y(), this.appConfig.X(), this.appConfig.K());
        j.g(strA, "buildPreviewSnapshotURL(…Id,\n            clientId)");
        presetAttribute.setPresetSnapshotUrl(strA);
        r.a(f16098k, "Preset index = " + presetAttribute.getIndex() + " ,snapshotURL= " + strA);
        return presetAttribute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R8(DeviceContext deviceContext, List<ActivityZoneOverviewItemViewModel> viewModels, IOTResponse<GetAllPresetResponse> iotResponse, Integer detectionType) {
        int iW8 = W8(iotResponse);
        if (iW8 == 0) {
            c9();
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (Object obj : viewModels) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel = (ActivityZoneOverviewItemViewModel) obj;
            if (activityZoneOverviewItemViewModel.getPresetAttribute() != null) {
                int i14 = i12 + 1;
                if (detectionType != null && detectionType.intValue() == 1) {
                    Z8(i13, activityZoneOverviewItemViewModel, deviceContext, viewModels, i14 == iW8);
                } else {
                    Y8(i13, activityZoneOverviewItemViewModel, deviceContext, viewModels, i14 == iW8);
                }
                i12 = i14;
            }
            i11 = i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object S8(List<ActivityZoneOverviewItemViewModel> list, Integer num, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new ActivityZoneOverviewPresenter$formatViewModelWithDetectionType$2(list, num, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object T8(List<ActivityZoneOverviewItemViewModel> list, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new ActivityZoneOverviewPresenter$formatViewModelWithSnapshotRefreshSignature$2(list, this, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    private final void U8(DeviceContext deviceContext, Integer detectionType) {
        l.d(this, null, null, new ActivityZoneOverviewPresenter$getAllPresets$1(this, deviceContext, detectionType, null), 3, null);
    }

    private final int W8(IOTResponse<GetAllPresetResponse> iotResponse) {
        GetAllPresetResponse data;
        List<PresetAttribute> listing;
        if (!td0.c.c(iotResponse, GetAllPresetResponse.class) || (data = iotResponse.getData()) == null || (listing = data.getListing()) == null) {
            return 0;
        }
        return listing.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object X8(String str, kotlin.coroutines.c<? super String> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ActivityZoneOverviewPresenter$getSnapshotRefreshSignature$2(this, str, null), cVar);
    }

    private final void Y8(int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, DeviceContext deviceContext, List<ActivityZoneOverviewItemViewModel> list, boolean z11) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        GetMotionDetectAreaRequest getMotionDetectAreaRequest = new GetMotionDetectAreaRequest();
        getMotionDetectAreaRequest.setViewPointIndex(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(getMotionDetectAreaRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new c(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), i11, activityZoneOverviewItemViewModel, z11, this, list));
        } catch (UnknownDeviceException e11) {
            r.b(f16098k, Log.getStackTraceString(e11));
        }
    }

    private final void Z8(int i11, ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel, DeviceContext deviceContext, List<ActivityZoneOverviewItemViewModel> list, boolean z11) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        GetPersonDetectAreaRequest getPersonDetectAreaRequest = new GetPersonDetectAreaRequest();
        getPersonDetectAreaRequest.setViewPointIndex(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(getPersonDetectAreaRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new d(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), i11, activityZoneOverviewItemViewModel, z11, this, list));
        } catch (UnknownDeviceException e11) {
            r.b(f16098k, Log.getStackTraceString(e11));
        }
    }

    private final void a9(DeviceContext deviceContext, boolean z11, int i11) {
        SetPanTiltMotionTrackingEnabledRequest setPanTiltMotionTrackingEnabledRequest = new SetPanTiltMotionTrackingEnabledRequest();
        setPanTiltMotionTrackingEnabledRequest.setEnable(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setPanTiltMotionTrackingEnabledRequest).withUserContext(td0.c.o(this.appConfig)).withDeviceContext(deviceContext).build();
        com.tplink.hellotp.util.b bVarF = new b.C0358b().j(td0.c.o(this.appConfig)).i(Boolean.FALSE).f();
        try {
            SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
            if (smartDeviceM != null) {
                smartDeviceM.invoke(iOTRequestBuild, new e(bVarF, this, z11, deviceContext, i11));
            }
        } catch (Exception e11) {
            r.c(f16098k, "Failed to set patrol mode", e11);
        }
    }

    private final void b9(DeviceContext deviceContext, boolean z11, int i11) {
        SetPatrolIsEnableRequest setPatrolIsEnableRequest = new SetPatrolIsEnableRequest();
        setPatrolIsEnableRequest.setEnable(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setPatrolIsEnableRequest).withUserContext(td0.c.o(this.appConfig)).withDeviceContext(deviceContext).build();
        com.tplink.hellotp.util.b bVarF = new b.C0358b().j(td0.c.o(this.appConfig)).i(Boolean.FALSE).f();
        try {
            SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
            if (smartDeviceM != null) {
                smartDeviceM.invoke(iOTRequestBuild, new f(bVarF, this, z11, deviceContext, i11));
            }
        } catch (Exception e11) {
            r.c(f16098k, "Failed to set patrol mode", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c9() {
        com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e eVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e) B8();
        if (eVar != null) {
            eVar.g(false);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d
    public void D7(DeviceContext deviceContext, Integer detectionType) {
        j.h(deviceContext, "deviceContext");
        U8(deviceContext, detectionType);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d
    public void V(DeviceContext deviceContext, boolean z11, boolean z12, int i11) {
        j.h(deviceContext, "deviceContext");
        this.isPatrolOn = z11;
        this.isTrackingOn = z12;
        if (z11) {
            b9(deviceContext, false, i11);
        }
        if (z12) {
            a9(deviceContext, false, i11);
        }
    }

    /* JADX INFO: renamed from: V8, reason: from getter */
    public final com.tplink.hellotp.domain.device.camera.preset.a getGetCameraPresetsInteractor() {
        return this.getCameraPresetsInteractor;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d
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
            r.b(f16098k, Log.getStackTraceString(e11));
        }
    }
}
