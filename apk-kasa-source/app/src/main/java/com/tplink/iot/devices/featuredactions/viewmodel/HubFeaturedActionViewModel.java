package com.tplink.iot.devices.featuredactions.viewmodel;

import android.app.Application;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel;
import com.tplink.iot.view.smart.utils.f;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.p;
import zq.a;

/* JADX INFO: compiled from: HubFeaturedActionViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001e¢\u0006\u0004\b \u0010!J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J \u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\r\u001a\u00020\fJ\u001c\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001c\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001c\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001c\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001c\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001c\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019¨\u0006\""}, d2 = {"Lcom/tplink/iot/devices/featuredactions/viewmodel/HubFeaturedActionViewModel;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmVolume;", "alarmVolume", "", "alarmTimeInSec", "", "specificAlarmType", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "c0", "alarmType", "e0", "", "m0", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "h0", "k0", "j0", "g0", "f0", "i0", "Lpf0/j;", "n0", "l0", "Landroid/app/Application;", "application", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "baseDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubFeaturedActionViewModel extends AbstractFeaturedActionViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubFeaturedActionViewModel(Application application, TPBaseDeviceContext<?> baseDeviceContext) {
        super(application, baseDeviceContext);
        j.h(application, "application");
        j.h(baseDeviceContext, "baseDeviceContext");
    }

    private final SmartThingAction c0(AlarmVolume alarmVolume, int alarmTimeInSec, String specificAlarmType) {
        SmartThingAction smartThingActionU = U(getMALIoTDevice());
        smartThingActionU.setService(a.f93993a.a(getMALIoTDevice(), alarmVolume, alarmTimeInSec, specificAlarmType));
        return smartThingActionU;
    }

    static /* synthetic */ SmartThingAction d0(HubFeaturedActionViewModel hubFeaturedActionViewModel, AlarmVolume alarmVolume, int i11, String str, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            str = null;
        }
        return hubFeaturedActionViewModel.c0(alarmVolume, i11, str);
    }

    private final SmartThingAction e0(String alarmType, String alarmVolume, int alarmTimeInSec) {
        SmartThingAction smartThingActionU = U(getMALIoTDevice());
        smartThingActionU.setService(a.f93993a.b(alarmType, alarmVolume, alarmTimeInSec));
        return smartThingActionU;
    }

    public final SmartInfo f0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return z(title, c0(AlarmVolume.HIGH, 300, "Alarm 4"), devices, new p<SmartThingTrigger, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel$createBuildNeedHelpButtonFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingTrigger smartThingTrigger, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingTrigger, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingTrigger buildThingActionBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingActionBasedSmartInfo, "$this$buildThingActionBasedSmartInfo");
                j.h(it, "it");
                buildThingActionBasedSmartInfo.setEvent(new ThingEventParams("singleClick"));
            }
        });
    }

    public final SmartInfo g0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return z(title, c0(AlarmVolume.HIGH, 2, "Doorbell Ring 3"), devices, new p<SmartThingTrigger, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel$createBuildSmartDoorbellFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingTrigger smartThingTrigger, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingTrigger, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingTrigger buildThingActionBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingActionBasedSmartInfo, "$this$buildThingActionBasedSmartInfo");
                j.h(it, "it");
                buildThingActionBasedSmartInfo.setEvent(new ThingEventParams("singleClick"));
            }
        });
    }

    public final SmartInfo h0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        SmartInfo smartInfoZ = z(title, d0(this, AlarmVolume.HIGH, 60, null, 4, null), devices, new p<SmartThingTrigger, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel$createLeaveHomeWithConfidenceFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingTrigger smartThingTrigger, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingTrigger, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingTrigger buildThingActionBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingActionBasedSmartInfo, "$this$buildThingActionBasedSmartInfo");
                j.h(it, "it");
                buildThingActionBasedSmartInfo.setEvent(new ThingEventParams("motion"));
            }
        });
        smartInfoZ.setEffectivePeriod(w(B("0111110"), y(8, 0, 20, 0)));
        return smartInfoZ;
    }

    public final SmartInfo i0(String title, List<? extends BaseALIoTDevice> devices) {
        SirenConfig mSirenConfig;
        j.h(title, "title");
        j.h(devices, "devices");
        SmartThingAction smartThingActionC0 = c0(AlarmVolume.HIGH, 300, "Alarm 4");
        BaseALIoTDevice mALIoTDevice = getMALIoTDevice();
        boolean z11 = false;
        if (mALIoTDevice != null && mALIoTDevice.isCameraHub()) {
            z11 = true;
        }
        if (z11 && (mSirenConfig = ((CameraHubSettingRepository) d.e(getMALIoTDevice().getDeviceIdMD5(), CameraHubSettingRepository.class)).getMSirenConfig()) != null) {
            smartThingActionC0 = e0(mSirenConfig.getSirenType(), mSirenConfig.getVolume(), mSirenConfig.getDuration());
        }
        return z(title, smartThingActionC0, devices, new p<SmartThingTrigger, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel$createPersonDetectionAlarmFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingTrigger smartThingTrigger, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingTrigger, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingTrigger buildThingActionBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingActionBasedSmartInfo, "$this$buildThingActionBasedSmartInfo");
                j.h(it, "it");
                buildThingActionBasedSmartInfo.setEvent(new ThingEventParams(NotificationMsgBean.MsgType.PERSON_DETECTED));
                buildThingActionBasedSmartInfo.setThingTriggerId(f.b(it));
            }
        });
    }

    public final SmartInfo j0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return z(title, d0(this, AlarmVolume.NORMAL, 10, null, 4, null), devices, new p<SmartThingTrigger, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel$createSecureDoorOrWindowFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingTrigger smartThingTrigger, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingTrigger, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingTrigger buildThingActionBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingActionBasedSmartInfo, "$this$buildThingActionBasedSmartInfo");
                j.h(it, "it");
                buildThingActionBasedSmartInfo.setEvent(new ThingEventParams("keepOpen"));
            }
        });
    }

    public final SmartInfo k0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        SmartInfo smartInfoZ = z(title, d0(this, AlarmVolume.HIGH, 60, null, 4, null), devices, new p<SmartThingTrigger, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel$createSleepWithPeaceOfMindFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingTrigger smartThingTrigger, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingTrigger, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingTrigger buildThingActionBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingActionBasedSmartInfo, "$this$buildThingActionBasedSmartInfo");
                j.h(it, "it");
                buildThingActionBasedSmartInfo.setEvent(new ThingEventParams("open"));
            }
        });
        smartInfoZ.setEffectivePeriod(w((byte) 127, y(0, 0, 7, 0)));
        return smartInfoZ;
    }

    public final void l0() {
        BaseALIoTDevice mALIoTDevice = getMALIoTDevice();
        if (mALIoTDevice != null && mALIoTDevice.isCameraHub()) {
            CameraHubSettingRepository cameraHubSettingRepository = (CameraHubSettingRepository) d.e(mALIoTDevice.getDeviceIdMD5(), CameraHubSettingRepository.class);
            if (cameraHubSettingRepository.getMSirenConfig() == null) {
                cameraHubSettingRepository.E0().L0();
            }
        }
    }

    public final boolean m0() {
        BaseALIoTDevice mALIoTDevice = getMALIoTDevice();
        return mALIoTDevice != null && mALIoTDevice.isCameraHub();
    }

    public final void n0() {
        BaseALIoTDevice mALIoTDevice = getMALIoTDevice();
        if (mALIoTDevice != null) {
            a.f93993a.d(mALIoTDevice);
        }
    }
}
