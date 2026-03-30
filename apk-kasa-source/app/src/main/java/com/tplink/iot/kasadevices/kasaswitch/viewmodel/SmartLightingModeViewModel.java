package com.tplink.iot.kasadevices.kasaswitch.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLocation;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import s7.b;
import yf0.l;

/* JADX INFO: compiled from: SmartLightingModeViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/viewmodel/SmartLightingModeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "q", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepo", "Landroidx/lifecycle/MediatorLiveData;", "", "b", "Landroidx/lifecycle/MediatorLiveData;", "r", "()Landroidx/lifecycle/MediatorLiveData;", "mSmartActionListLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartLightingModeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SmartRepository mSmartRepo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<SmartInfo>> mSmartActionListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartLightingModeViewModel(Application application) {
        super(application);
        j.h(application, "application");
        MediatorLiveData<List<SmartInfo>> mediatorLiveData = new MediatorLiveData<>();
        this.mSmartActionListLiveData = mediatorLiveData;
        s7.a aVarA = b.a(u10.a.g(), SmartRepository.class);
        j.g(aVarA, "create(accountContext, S…rtRepository::class.java)");
        SmartRepository smartRepository = (SmartRepository) aVarA;
        this.mSmartRepo = smartRepository;
        MutableLiveData<List<SmartInfo>> mutableLiveDataL0 = smartRepository.l0();
        final l<List<SmartInfo>, pf0.j> lVar = new l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.viewmodel.SmartLightingModeViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartInfo> list) {
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (SmartInfo smartInfo : list) {
                        if (smartInfo.getTriggerSetting() != null && !smartInfo.getTriggerSetting().isManual() && smartInfo.getTriggerSetting().getThings() != null) {
                            arrayList.add(smartInfo);
                        }
                    }
                }
                SmartLightingModeViewModel.this.r().postValue(arrayList);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataL0, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartLightingModeViewModel.p(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final SmartInfo q(BaseALIoTDevice baseALIoTDevice) {
        String deviceName;
        String deviceIcon;
        SmartInfo smartInfo = new SmartInfo();
        smartInfo.setId(this.mSmartRepo.k0());
        smartInfo.setName("");
        smartInfo.setAvatarUrl("");
        smartInfo.setEnabled(true);
        SmartLocation smartLocation = new SmartLocation();
        TimeZone timeZone = TimeZone.getDefault();
        smartLocation.setRegion(timeZone.getID());
        smartLocation.setTimeDiff(Integer.valueOf((timeZone.getRawOffset() / 1000) / 60));
        smartInfo.setAppLocationInfo(smartLocation);
        smartInfo.setEffectivePeriod(new SmartPeriodSetting("ALL_DAY", (byte) 127));
        if (baseALIoTDevice == null) {
            return smartInfo;
        }
        SmartThingTrigger smartThingTrigger = new SmartThingTrigger();
        smartThingTrigger.setThingName(baseALIoTDevice.getDeviceId());
        smartThingTrigger.setCategory(baseALIoTDevice.getCategory());
        ThingInfo thingInfoI0 = this.mSmartRepo.i0(baseALIoTDevice.getDeviceId());
        if (thingInfoI0 == null || (deviceName = thingInfoI0.getNickname()) == null) {
            deviceName = baseALIoTDevice.getDeviceName();
        }
        smartThingTrigger.setNickname(deviceName);
        if (thingInfoI0 == null || (deviceIcon = thingInfoI0.getAvatarUrl()) == null) {
            deviceIcon = baseALIoTDevice.getDeviceIcon();
        }
        smartThingTrigger.setAvatarUrl(deviceIcon);
        smartThingTrigger.setSubThing(thingInfoI0 != null ? thingInfoI0.isSubThing() : baseALIoTDevice.isSubDevice());
        smartThingTrigger.setDeviceType(thingInfoI0 != null ? thingInfoI0.getDeviceType() : null);
        smartThingTrigger.setEvent(new ThingEventParams("smartSingleClick"));
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(false);
        smartTrigger.setCondition((byte) 0);
        smartTrigger.setSchedules(null);
        smartTrigger.setThings(r.n(smartThingTrigger));
        smartInfo.setTriggerSetting(smartTrigger);
        return smartInfo;
    }

    public final MediatorLiveData<List<SmartInfo>> r() {
        return this.mSmartActionListLiveData;
    }
}
