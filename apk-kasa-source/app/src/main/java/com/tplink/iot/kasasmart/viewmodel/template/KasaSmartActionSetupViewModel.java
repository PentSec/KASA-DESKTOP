package com.tplink.iot.kasasmart.viewmodel.template;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import bg0.d;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import fg0.j;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import n7.b;
import pf0.h;

/* JADX INFO: compiled from: KasaSmartActionSetupViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasasmart/viewmodel/template/KasaSmartActionSetupViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "o", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "a", "Lbg0/d;", "p", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepository", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "b", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "q", "()Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "r", "(Lcom/tplink/hellotp/features/smartactions/SmartActionType;)V", "smartActionType", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSmartActionSetupViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f46181c = {m.h(new PropertyReference1Impl(KasaSmartActionSetupViewModel.class, "mSmartRepository", "getMSmartRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mSmartRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SmartActionType smartActionType;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasasmart/viewmodel/template/KasaSmartActionSetupViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, SmartRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SmartRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository, java.lang.Object, s7.a] */
        public a(b bVar) {
            ?? A = s7.b.a(bVar, SmartRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaSmartActionSetupViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mSmartRepository = new a(aVarG);
        this.smartActionType = SmartActionType.UNKNOWN;
    }

    private final SmartRepository p() {
        return (SmartRepository) this.mSmartRepository.getValue(this, f46181c[0]);
    }

    public final SmartInfo o(BaseALIoTDevice baseALIoTDevice, SmartInfo smartInfo) {
        String deviceName;
        String deviceIcon;
        String category;
        String deviceType;
        String deviceModel;
        String deviceHwVer;
        String deviceName2;
        String deviceIcon2;
        String category2;
        String deviceType2;
        String deviceModel2;
        String deviceHwVer2;
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
        ThingInfo thingInfoI0 = p().i0(baseALIoTDevice.getDeviceId());
        SmartThingTrigger smartThingTrigger = new SmartThingTrigger();
        smartThingTrigger.setThingName(baseALIoTDevice.getDeviceId());
        if (thingInfoI0 == null || (deviceName = thingInfoI0.getNickname()) == null) {
            deviceName = baseALIoTDevice.getDeviceName();
        }
        smartThingTrigger.setNickname(deviceName);
        if (thingInfoI0 == null || (deviceIcon = thingInfoI0.getAvatarUrl()) == null) {
            deviceIcon = baseALIoTDevice.getDeviceIcon();
        }
        smartThingTrigger.setAvatarUrl(deviceIcon);
        smartThingTrigger.setSubThing(thingInfoI0 != null ? thingInfoI0.isSubThing() : baseALIoTDevice.isSubDevice());
        if (thingInfoI0 == null || (category = thingInfoI0.getCategory()) == null) {
            category = baseALIoTDevice.getCategory();
        }
        smartThingTrigger.setCategory(category);
        if (thingInfoI0 == null || (deviceType = thingInfoI0.getDeviceType()) == null) {
            deviceType = baseALIoTDevice.getDeviceType();
        }
        smartThingTrigger.setDeviceType(deviceType);
        if (thingInfoI0 == null || (deviceModel = thingInfoI0.getModel()) == null) {
            deviceModel = baseALIoTDevice.getDeviceModel();
        }
        smartThingTrigger.setModel(deviceModel);
        if (thingInfoI0 == null || (deviceHwVer = thingInfoI0.getHwVer()) == null) {
            deviceHwVer = baseALIoTDevice.getDeviceHwVer();
        }
        smartThingTrigger.setHwVer(deviceHwVer);
        smartThingTrigger.setStateReported(SmartThingTriggerUtils.d());
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(false);
        smartTrigger.setCondition((byte) 0);
        smartTrigger.setSchedules(null);
        smartTrigger.setThings(r.n(smartThingTrigger));
        smartInfo.setTriggerSetting(smartTrigger);
        SmartThingAction smartThingAction = new SmartThingAction();
        smartThingAction.setThingName(baseALIoTDevice.getDeviceId());
        if (thingInfoI0 == null || (deviceName2 = thingInfoI0.getNickname()) == null) {
            deviceName2 = baseALIoTDevice.getDeviceName();
        }
        smartThingAction.setNickname(deviceName2);
        if (thingInfoI0 == null || (deviceIcon2 = thingInfoI0.getAvatarUrl()) == null) {
            deviceIcon2 = baseALIoTDevice.getDeviceIcon();
        }
        smartThingAction.setAvatarUrl(deviceIcon2);
        smartThingAction.setSubThing(thingInfoI0 != null ? thingInfoI0.isSubThing() : baseALIoTDevice.isSubDevice());
        if (thingInfoI0 == null || (category2 = thingInfoI0.getCategory()) == null) {
            category2 = baseALIoTDevice.getCategory();
        }
        smartThingAction.setCategory(category2);
        if (thingInfoI0 == null || (deviceType2 = thingInfoI0.getDeviceType()) == null) {
            deviceType2 = baseALIoTDevice.getDeviceType();
        }
        smartThingAction.setDeviceType(deviceType2);
        if (thingInfoI0 == null || (deviceModel2 = thingInfoI0.getModel()) == null) {
            deviceModel2 = baseALIoTDevice.getDeviceModel();
        }
        smartThingAction.setModel(deviceModel2);
        if (thingInfoI0 == null || (deviceHwVer2 = thingInfoI0.getHwVer()) == null) {
            deviceHwVer2 = baseALIoTDevice.getDeviceHwVer();
        }
        smartThingAction.setHwVer(deviceHwVer2);
        smartThingAction.setStateDesired(i0.g(h.a("on", Boolean.FALSE)));
        smartThingAction.setDelaySeconds(60);
        SmartAction smartAction = new SmartAction();
        smartAction.setThings(r.n(smartThingAction));
        smartAction.setSmarts(null);
        smartAction.setGroups(null);
        smartInfo.setActionSetting(smartAction);
        return smartInfo;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final SmartActionType getSmartActionType() {
        return this.smartActionType;
    }

    public final void r(SmartActionType smartActionType) {
        kotlin.jvm.internal.j.h(smartActionType, "<set-?>");
        this.smartActionType = smartActionType;
    }
}
