package com.tplink.iot.devices.featuredactions.viewmodel;

import android.app.Application;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.j;
import yf0.p;
import zq.a;

/* JADX INFO: compiled from: ButtonFeaturedActionViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0012\u0010\u0010J\u001c\u0010\u0013\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\n¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/viewmodel/ButtonFeaturedActionViewModel;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "d0", "", "isClockwise", "c0", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "i0", "", "e0", "(Ljava/lang/String;Ljava/util/List;)[Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "f0", "h0", "g0", "device", "Lpf0/j;", "j0", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ButtonFeaturedActionViewModel extends AbstractFeaturedActionViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonFeaturedActionViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        j.h(application, "application");
        j.h(iotDeviceContext, "iotDeviceContext");
    }

    private final SmartThingTrigger c0(boolean isClockwise) {
        SmartThingTrigger smartThingTriggerV = V(getMALIoTDevice());
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue("0"));
        smartThingTriggerState.setDataType(StateValueDataType.INT);
        smartThingTriggerState.setKey("rotate_deg");
        smartThingTriggerState.setOp(isClockwise ? StateOperator.GT : StateOperator.LT);
        smartThingTriggerV.setEvent(new ThingEventParams("rotation", q.d(smartThingTriggerState)));
        return smartThingTriggerV;
    }

    private final SmartThingTrigger d0() {
        SmartThingTrigger smartThingTriggerV = V(getMALIoTDevice());
        smartThingTriggerV.setEvent(new ThingEventParams("singleClick"));
        return smartThingTriggerV;
    }

    public final SmartInfo[] e0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return new SmartInfo[]{A(title, c0(true), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createAdjustBrightnessFeaturedAction$incBrightnessSmartInfo$1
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
                buildThingTriggerBasedSmartInfo.setService(new ThingServiceParams("increaseBrightness", new com.google.gson.j()));
            }
        }), A(title, c0(false), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createAdjustBrightnessFeaturedAction$decBrightnessSmartInfo$1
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
                buildThingTriggerBasedSmartInfo.setService(new ThingServiceParams("decreaseBrightness", new com.google.gson.j()));
            }
        })};
    }

    public final SmartInfo[] f0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return new SmartInfo[]{A(title, c0(true), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createAdjustColorTemperatureFeaturedAction$incColorTempSmartInfo$1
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
                buildThingTriggerBasedSmartInfo.setService(new ThingServiceParams("increaseCCT", new com.google.gson.j()));
            }
        }), A(title, c0(false), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createAdjustColorTemperatureFeaturedAction$decColorTempSmartInfo$1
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
                buildThingTriggerBasedSmartInfo.setService(new ThingServiceParams("decreaseCCT", new com.google.gson.j()));
            }
        })};
    }

    public final SmartInfo g0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return A(title, d0(), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createBuildSmartDoorbellFeaturedAction$1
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
                buildThingTriggerBasedSmartInfo.setService(a.f93993a.a(device, AlarmVolume.HIGH, 2, "Doorbell Ring 3"));
            }
        });
    }

    public final SmartInfo[] h0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return new SmartInfo[]{A(title, c0(true), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createDifferentLightAtmospheresFeaturedAction$clockwiseSmartInfo$1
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
                buildThingTriggerBasedSmartInfo.setService(new ThingServiceParams("randomColor", new com.google.gson.j()));
            }
        }), A(title, c0(false), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createDifferentLightAtmospheresFeaturedAction$anticlockwiseSmartInfo$1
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
                buildThingTriggerBasedSmartInfo.setService(new ThingServiceParams("randomColor", new com.google.gson.j()));
            }
        })};
    }

    public final SmartInfo i0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return A(title, d0(), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.ButtonFeaturedActionViewModel$createTurnOnOffDeviceFeaturedAction$1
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
                buildThingTriggerBasedSmartInfo.setService(new ThingServiceParams("reverseStatus", new com.google.gson.j()));
            }
        });
    }

    public final void j0(BaseALIoTDevice device) {
        j.h(device, "device");
        a.f93993a.d(device);
    }
}
