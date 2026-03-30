package com.tplink.hellotp.features.device.schedule.list;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListPresenter.b;
import com.tplink.hellotp.features.device.schedule.list.c;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: DeviceScheduleListPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002./B\u001f\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010 \u001a\u00020\u001b\u0012\u0006\u0010&\u001a\u00020!¢\u0006\u0004\b+\u0010,J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u001d\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016J(\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J(\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0007H\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/schedule/list/c;", "Lcom/tplink/hellotp/features/device/schedule/list/b;", "", "Lcom/tplinkra/iot/devices/common/Schedule;", "scheduleList", "", "G8", "schedule", "Lpf0/j;", "I8", "(Lcom/tplinkra/iot/devices/common/Schedule;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "q", "", "position", "", "action", "I5", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, ExifInterface.GPS_DIRECTION_TRUE, "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "d", "Lcom/tplink/hellotp/data/lightingeffects/b;", "getLightingEffectsRepository", "()Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "e", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "H8", "()Lcom/tplink/hellotp/domain/device/camera/preset/a;", "getCameraPresetInteractor", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "f", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectHelper", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/device/camera/preset/a;)V", "g", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceScheduleListPresenter extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.device.schedule.list.c> implements com.tplink.hellotp.features.device.schedule.list.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f15701i;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetInteractor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceLightingEffectsHelper deviceLightingEffectHelper;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return DeviceScheduleListPresenter.f15701i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListPresenter$b;", "Ljava/util/Comparator;", "Lcom/tplinkra/iot/devices/common/Schedule;", "sr1", "sr2", "", "a", "<init>", "(Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListPresenter;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class b implements Comparator<Schedule> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Schedule sr1, Schedule sr2) {
            j.h(sr1, "sr1");
            j.h(sr2, "sr2");
            int iIntValue = sr1.getMin().intValue();
            Integer min = sr2.getMin();
            j.g(min, "sr2.min");
            return j.j(iIntValue, min.intValue());
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/schedule/list/DeviceScheduleListPresenter$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceScheduleListPresenter f15707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f15708e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, DeviceScheduleListPresenter deviceScheduleListPresenter, int i11) {
            super(bVar);
            this.f15707d = deviceScheduleListPresenter;
            this.f15708e = i11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.a(DeviceScheduleListPresenter.INSTANCE.a(), "onComplete ：deleteSchedule");
            com.tplink.hellotp.features.device.schedule.list.c cVar = (com.tplink.hellotp.features.device.schedule.list.c) this.f15707d.B8();
            if (cVar != null) {
                cVar.m6(this.f15708e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(DeviceScheduleListPresenter.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
            com.tplink.hellotp.features.device.schedule.list.c cVar = (com.tplink.hellotp.features.device.schedule.list.c) this.f15707d.B8();
            if (cVar != null) {
                cVar.k0(iotResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(DeviceScheduleListPresenter.INSTANCE.a(), "onFailed ：deleteSchedule");
            com.tplink.hellotp.features.device.schedule.list.c cVar = (com.tplink.hellotp.features.device.schedule.list.c) this.f15707d.B8();
            if (cVar != null) {
                cVar.k0(iotResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
            com.tplink.hellotp.features.device.schedule.list.c cVar = (com.tplink.hellotp.features.device.schedule.list.c) this.f15707d.B8();
            if (cVar != null) {
                cVar.A7(false);
            }
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\b\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/schedule/list/DeviceScheduleListPresenter$d", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceScheduleListPresenter f15709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f15710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f15711f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, DeviceScheduleListPresenter deviceScheduleListPresenter, int i11, boolean z11) {
            super(bVar);
            this.f15709d = deviceScheduleListPresenter;
            this.f15710e = i11;
            this.f15711f = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.a(DeviceScheduleListPresenter.INSTANCE.a(), "onComplete ：enableSchedule");
            com.tplink.hellotp.features.device.schedule.list.c cVar = (com.tplink.hellotp.features.device.schedule.list.c) this.f15709d.B8();
            if (cVar != null) {
                cVar.t1(this.f15710e, this.f15711f);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(DeviceScheduleListPresenter.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
            com.tplink.hellotp.features.device.schedule.list.c cVar = (com.tplink.hellotp.features.device.schedule.list.c) this.f15709d.B8();
            if (cVar != null) {
                cVar.t1(this.f15710e, !this.f15711f);
            }
            com.tplink.hellotp.features.device.schedule.list.c cVar2 = (com.tplink.hellotp.features.device.schedule.list.c) this.f15709d.B8();
            if (cVar2 != null) {
                cVar2.k0(iotResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(DeviceScheduleListPresenter.INSTANCE.a(), "onFailed ：enableSchedule");
            com.tplink.hellotp.features.device.schedule.list.c cVar = (com.tplink.hellotp.features.device.schedule.list.c) this.f15709d.B8();
            if (cVar != null) {
                cVar.t1(this.f15710e, !this.f15711f);
            }
            com.tplink.hellotp.features.device.schedule.list.c cVar2 = (com.tplink.hellotp.features.device.schedule.list.c) this.f15709d.B8();
            if (cVar2 != null) {
                cVar2.k0(iotResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.h(iotResponse);
        }
    }

    static {
        String simpleName = DeviceScheduleListPresenter.class.getSimpleName();
        j.g(simpleName, "DeviceScheduleListPresenter::class.java.simpleName");
        f15701i = simpleName;
    }

    public DeviceScheduleListPresenter(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetInteractor) {
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(getCameraPresetInteractor, "getCameraPresetInteractor");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.getCameraPresetInteractor = getCameraPresetInteractor;
        lightingEffectsRepository.c(this);
        this.deviceLightingEffectHelper = new DeviceLightingEffectsHelper();
        getCameraPresetInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean G8(List<? extends Schedule> scheduleList) {
        if (scheduleList == null) {
            return false;
        }
        for (Schedule schedule : scheduleList) {
            if (schedule.getAction() == Action.PATROL_ON || schedule.getAction() == Action.PATROL_OFF) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I8(com.tplinkra.iot.devices.common.Schedule r9, kotlin.coroutines.c<? super pf0.j> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListPresenter.I8(com.tplinkra.iot.devices.common.Schedule, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: H8, reason: from getter */
    public final com.tplink.hellotp.domain.device.camera.preset.a getGetCameraPresetInteractor() {
        return this.getCameraPresetInteractor;
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.b
    public void I5(DeviceContext deviceContext, Schedule schedule, int i11, String action) {
        j.h(deviceContext, "deviceContext");
        j.h(schedule, "schedule");
        j.h(action, "action");
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
        deleteScheduledEventRequest.setId(schedule.getId());
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(deleteScheduledEventRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new c(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this, i11));
        } catch (UnknownDeviceException e11) {
            r.b(f15701i, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.b
    public void T(DeviceContext deviceContext, Schedule schedule, int i11, boolean z11) {
        j.h(deviceContext, "deviceContext");
        j.h(schedule, "schedule");
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
        updateScheduledEventRequest.setSchedule(schedule);
        updateScheduledEventRequest.getSchedule().setEnabled(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(updateScheduledEventRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new d(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this, i11, z11));
        } catch (UnknownDeviceException e11) {
            r.b(f15701i, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.b
    public void q(final DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(new GetScheduleRequest()).build();
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
            final com.tplink.hellotp.util.b bVarF = new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f();
            smartDeviceResolve.invoke(iOTRequestBuild, new com.tplink.hellotp.util.c(bVarF) { // from class: com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListPresenter$getAllSchedules$1
                /* JADX WARN: Type inference failed for: r11v3, types: [T, java.lang.Integer] */
                @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
                public void d(IOTResponse<?> iotResponse) {
                    j.h(iotResponse, "iotResponse");
                    r.a(DeviceScheduleListPresenter.INSTANCE.a(), "onComplete ：getAllSchedules");
                    if (td0.c.c(iotResponse, GetScheduleResponse.class)) {
                        Object data = iotResponse.getData();
                        j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.common.GetScheduleResponse");
                        GetScheduleResponse getScheduleResponse = (GetScheduleResponse) data;
                        List<Schedule> scheduleList = getScheduleResponse.getScheduleList();
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.element = getScheduleResponse.getVersion();
                        Collections.sort(scheduleList, this.new b());
                        DeviceScheduleListPresenter deviceScheduleListPresenter = this;
                        l.d(deviceScheduleListPresenter, null, null, new DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1(scheduleList, deviceScheduleListPresenter, ref$ObjectRef, deviceContext, null), 3, null);
                    }
                }

                @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
                public void f(IOTResponse<?> iotResponse) {
                    j.h(iotResponse, "iotResponse");
                    r.b(DeviceScheduleListPresenter.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
                    c cVar = (c) this.B8();
                    if (cVar != null) {
                        c.a.a(cVar, new ArrayList(), 0, 2, null);
                    }
                    c cVar2 = (c) this.B8();
                    if (cVar2 != null) {
                        cVar2.k0(iotResponse);
                    }
                }

                @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
                public void g(IOTResponse<?> iotResponse) {
                    j.h(iotResponse, "iotResponse");
                    r.b(DeviceScheduleListPresenter.INSTANCE.a(), "onFailed ：getAllSchedules");
                    c cVar = (c) this.B8();
                    if (cVar != null) {
                        c.a.a(cVar, new ArrayList(), 0, 2, null);
                    }
                    c cVar2 = (c) this.B8();
                    if (cVar2 != null) {
                        cVar2.k0(iotResponse);
                    }
                }

                @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
                public void h(IOTResponse<?> iotResponse) {
                    j.h(iotResponse, "iotResponse");
                    super.h(iotResponse);
                    c cVar = (c) this.B8();
                    if (cVar != null) {
                        cVar.Pd(false);
                    }
                }
            });
        } catch (UnknownDeviceException e11) {
            r.b(f15701i, Log.getStackTraceString(e11));
        }
    }
}
