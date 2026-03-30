package com.tplink.iot.devices.featuredactions.viewmodel;

import android.app.Application;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingFutureAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;
import pf0.h;
import yf0.p;
import zq.a;

/* JADX INFO: compiled from: MotionSensorFeaturedActionViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u001c\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u001c\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/viewmodel/MotionSensorFeaturedActionViewModel;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "c0", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "f0", "d0", "e0", "device", "Lpf0/j;", "g0", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MotionSensorFeaturedActionViewModel extends AbstractFeaturedActionViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotionSensorFeaturedActionViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        j.h(application, "application");
        j.h(iotDeviceContext, "iotDeviceContext");
    }

    private final SmartThingTrigger c0() {
        SmartThingTrigger smartThingTriggerV = V(getMALIoTDevice());
        smartThingTriggerV.setEvent(new ThingEventParams("motion"));
        return smartThingTriggerV;
    }

    public final SmartInfo d0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        SmartInfo smartInfoA = A(title, c0(), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.MotionSensorFeaturedActionViewModel$createBuildSmartAlarmFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingAction smartThingAction, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingAction, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingAction buildThingTriggerBasedSmartInfo, BaseALIoTDevice device) {
                j.h(buildThingTriggerBasedSmartInfo, "$this$buildThingTriggerBasedSmartInfo");
                j.h(device, "device");
                buildThingTriggerBasedSmartInfo.setService(a.c(a.f93993a, device, AlarmVolume.HIGH, 60, null, 8, null));
            }
        });
        smartInfoA.setEffectivePeriod(new SmartPeriodSetting("CUSTOM", B("0111110"), y(8, 0, 20, 0)));
        return smartInfoA;
    }

    public final SmartInfo e0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        final SmartThingFutureAction smartThingFutureAction = new SmartThingFutureAction(120, i0.g(h.a("on", Boolean.FALSE)));
        return A(title, c0(), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.MotionSensorFeaturedActionViewModel$createSetAutomaticLightingFeaturedAction$smartInfo$1
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingAction smartThingAction, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingAction, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingAction buildThingTriggerBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingTriggerBasedSmartInfo, "$this$buildThingTriggerBasedSmartInfo");
                j.h(it, "it");
                buildThingTriggerBasedSmartInfo.setStateDesired(i0.g(h.a("on", Boolean.TRUE)));
                buildThingTriggerBasedSmartInfo.setFutureAction(smartThingFutureAction);
            }
        });
    }

    public final SmartInfo f0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        final SmartThingFutureAction smartThingFutureAction = new SmartThingFutureAction(120, i0.g(h.a("on", Boolean.FALSE)));
        SmartInfo smartInfoA = A(title, c0(), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.MotionSensorFeaturedActionViewModel$createSetNightLightFeaturedAction$smartInfo$1
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingAction smartThingAction, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingAction, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingAction buildThingTriggerBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingTriggerBasedSmartInfo, "$this$buildThingTriggerBasedSmartInfo");
                j.h(it, "it");
                buildThingTriggerBasedSmartInfo.setStateDesired(i0.g(h.a("on", Boolean.TRUE)));
                buildThingTriggerBasedSmartInfo.setFutureAction(smartThingFutureAction);
            }
        });
        smartInfoA.setEffectivePeriod(new SmartPeriodSetting("CUSTOM", (byte) 127, y(22, 0, 7, 0)));
        return smartInfoA;
    }

    public final void g0(BaseALIoTDevice device) {
        j.h(device, "device");
        a.f93993a.d(device);
    }
}
