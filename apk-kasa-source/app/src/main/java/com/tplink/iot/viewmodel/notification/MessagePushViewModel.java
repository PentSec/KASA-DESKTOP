package com.tplink.iot.viewmodel.notification;

import android.app.Application;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.cloud.bean.push.params.SilentModeGetParams;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.model.notification.DeviceNotificationBean;
import com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository;
import com.tplink.iot.tapocarenotification.TapoCareNotificationRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.SubscribeItemBean;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.repo.MsgPushRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import df0.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: MessagePushViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u001c\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u0010\u001a\u00020\u0004J\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eJ\u0016\u0010\u0016\u001a\u00020\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eJ\u001c\u0010\u0017\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u0010\u001a\u00020\u0004J \u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0004J*\u0010\u001d\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004J&\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\fJ2\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u000e2\u0006\u0010!\u001a\u00020 2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"J\u0006\u0010'\u001a\u00020\u0004J\u001c\u0010)\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010(\u001a\u00020\u0004J\u0010\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u0002J\u0006\u0010,\u001a\u00020\u0011R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020L0K8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR#\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0K8\u0006¢\u0006\f\n\u0004\bR\u0010N\u001a\u0004\bS\u0010PR$\u0010Z\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010]\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010YR$\u0010`\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010W\"\u0004\b_\u0010YR\u0011\u0010b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\ba\u0010WR\u0011\u0010d\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bc\u0010W¨\u0006i"}, d2 = {"Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "deviceId", "", "M", "Lcom/tplink/libiotcloud/bean/SubscribeItemBean;", "z", "Lze0/q;", "N", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", ExifInterface.LONGITUDE_EAST, "", "deviceList", "isOn", "Lpf0/j;", "Y", "alIoTDevices", "Lcom/tplink/iot/model/notification/DeviceNotificationBean;", "Z", "F", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libiotcloud/enumerate/EnumMsgSubscribeType;", "msgSubscribeType", "isSubscribeOn", "U", "isCamera", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "deviceType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/content/Context;", "context", "", "Lcom/tplink/iot/cloud/bean/family/common/FamilyInfo;", "mFamilyInfoList", "Lcom/tplink/iot/model/notification/b;", "a0", "w", "isSubscribe", "O", "familyId", "H", "D", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/TCMessagePushRepository;", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/TCMessagePushRepository;", "mMessagePushRepository", "Lcom/tplink/iot/tapocarenotification/TapoCareNotificationRepository;", "c", "Lcom/tplink/iot/tapocarenotification/TapoCareNotificationRepository;", "mTapoCareNotificationRepository", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "d", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "mPrivacyPolicyRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "getMFamilyManagerRepository", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "setMFamilyManagerRepository", "(Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;)V", "mFamilyManagerRepository", "Landroidx/lifecycle/MediatorLiveData;", "f", "Landroidx/lifecycle/MediatorLiveData;", "y", "()Landroidx/lifecycle/MediatorLiveData;", "cloudIoTDevicesLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/cloud/bean/push/SilentModeRule;", "g", "Landroidx/lifecycle/MutableLiveData;", "C", "()Landroidx/lifecycle/MutableLiveData;", "mSileModeRuleLiveData", "i", "B", "familyInfoListLiveData", "isPromotionMessageOn", "K", "()Z", "R", "(Z)V", "isIacPromotionMessageOn", "I", "Q", "isDeviceSharePushOn", "L", ExifInterface.LATITUDE_SOUTH, "isNewDeviceFoundPushOn", "J", "isFirmwarePushOn", "G", "isCameraSdcardPushOn", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MessagePushViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager mTPIoTClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TCMessagePushRepository mMessagePushRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TapoCareNotificationRepository mTapoCareNotificationRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TapoCarePrivacyPolicyRepository mPrivacyPolicyRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private FamilyManagerRepository mFamilyManagerRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> cloudIoTDevicesLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SilentModeRule> mSileModeRuleLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<FamilyInfo>> familyInfoListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessagePushViewModel(Application application) {
        super(application);
        j.h(application, "application");
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.cloudIoTDevicesLiveData = mediatorLiveData;
        zp.a aVarG = u10.a.g();
        s7.a aVarA = s7.b.a(aVarG, TCMessagePushRepository.class);
        j.g(aVarA, "create(\n            acco…ory::class.java\n        )");
        TCMessagePushRepository tCMessagePushRepository = (TCMessagePushRepository) aVarA;
        this.mMessagePushRepository = tCMessagePushRepository;
        s7.a aVarA2 = s7.b.a(aVarG, TPIoTClientManager.class);
        j.g(aVarA2, "create(\n            acco…ger::class.java\n        )");
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) aVarA2;
        this.mTPIoTClientManager = tPIoTClientManager;
        s7.a aVarA3 = s7.b.a(aVarG, TapoCareNotificationRepository.class);
        j.g(aVarA3, "create(\n            acco…ory::class.java\n        )");
        this.mTapoCareNotificationRepository = (TapoCareNotificationRepository) aVarA3;
        s7.a aVarA4 = s7.b.a(aVarG, TapoCarePrivacyPolicyRepository.class);
        j.g(aVarA4, "create(\n            acco…ory::class.java\n        )");
        this.mPrivacyPolicyRepository = (TapoCarePrivacyPolicyRepository) aVarA4;
        s7.a aVarA5 = s7.b.a(aVarG, FamilyManagerRepository.class);
        j.g(aVarA5, "create(accountContext, F…erRepository::class.java)");
        this.mFamilyManagerRepository = (FamilyManagerRepository) aVarA5;
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = tPIoTClientManager.Q0();
        final l<List<BaseALIoTDevice>, pf0.j> lVar = new l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.viewmodel.notification.MessagePushViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (BaseALIoTDevice baseALIoTDevice : list) {
                        if (baseALIoTDevice != null && (baseALIoTDevice.getCloudIoTDevice() != null || baseALIoTDevice.getThingDevice() != null)) {
                            arrayList.add(baseALIoTDevice);
                        }
                    }
                }
                MessagePushViewModel.this.y().postValue(arrayList);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.viewmodel.notification.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MessagePushViewModel.s(lVar, obj);
            }
        });
        MutableLiveData<SilentModeRule> mutableLiveDataB = tCMessagePushRepository.B();
        j.g(mutableLiveDataB, "mMessagePushRepository.silentModeRuleLiveData");
        this.mSileModeRuleLiveData = mutableLiveDataB;
        MutableLiveData<List<FamilyInfo>> mutableLiveDataK0 = this.mFamilyManagerRepository.k0();
        j.g(mutableLiveDataK0, "mFamilyManagerRepository.familyInfoListLiveData");
        this.familyInfoListLiveData = mutableLiveDataK0;
    }

    private final int E(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.isCamera()) {
            return 3;
        }
        if (baseALIoTDevice.isPlug()) {
            if ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isPlugP105OfJP()) {
                return 2;
            }
        } else if (!baseALIoTDevice.isTapoSwitch()) {
            if (baseALIoTDevice.isTapoProtocolHub()) {
                return 5;
            }
            if (baseALIoTDevice.isTapoSensor() && !TextUtils.equals(baseALIoTDevice.getCategory(), EnumIoTCategory.SUBG_TRIGGER_BUTTON.value())) {
                return 6;
            }
            if (baseALIoTDevice.isTapoProtocolEnergy()) {
                return 8;
            }
        }
        return 0;
    }

    private final boolean M(String deviceId) {
        SubscribeItemBean subscribeItemBeanZ = z(deviceId);
        return subscribeItemBeanZ != null && subscribeItemBeanZ.isSubscribeCameraMotion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q<Boolean> N(String deviceId) {
        CameraComponent cameraComponent;
        q<Boolean> qVarH0 = q.h0(Boolean.TRUE);
        j.g(qVarH0, "just(true)");
        String strH = ac0.a.h(deviceId);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
        if (!(baseALIoTDeviceW0 instanceof ALCameraDevice) || (cameraComponent = ((ALCameraDevice) baseALIoTDeviceW0).getCameraComponent()) == null || !cameraComponent.isSupportMsgPush()) {
            return qVarH0;
        }
        MsgPushRepository msgPushRepository = (MsgPushRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(strH, MsgPushRepository.class);
        q<Boolean> qVarP = msgPushRepository.P(true, msgPushRepository.I().d());
        j.g(qVarP, "msgPushRepository.setMsg…Enabled\n                )");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SubscribeItemBean z(String deviceId) {
        return this.mMessagePushRepository.y(deviceId);
    }

    public final List<BaseALIoTDevice> A(List<? extends BaseALIoTDevice> alIoTDevices, int deviceType) {
        if (alIoTDevices == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : alIoTDevices) {
            if (E(baseALIoTDevice) == deviceType) {
                arrayList.add(baseALIoTDevice);
            }
        }
        return arrayList;
    }

    public final MutableLiveData<List<FamilyInfo>> B() {
        return this.familyInfoListLiveData;
    }

    public final MutableLiveData<SilentModeRule> C() {
        return this.mSileModeRuleLiveData;
    }

    public final void D() {
        TCAccountBean tCAccountBeanE;
        SilentModeGetParams silentModeGetParams = new SilentModeGetParams();
        silentModeGetParams.setIndex(0);
        zp.a aVarG = u10.a.g();
        silentModeGetParams.setLoginToken((aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getToken());
        this.mMessagePushRepository.A(silentModeGetParams).L0();
    }

    public final boolean F(List<? extends BaseALIoTDevice> deviceList) {
        if (deviceList != null && !deviceList.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : deviceList) {
                if ((baseALIoTDevice instanceof ALKasaDevice) && baseALIoTDevice.isKasaCamera()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G() {
        return w10.c.O();
    }

    public final boolean H(String familyId) {
        return this.mFamilyManagerRepository.r0(familyId);
    }

    public final boolean I() {
        return w10.c.J();
    }

    public final boolean J() {
        return w10.c.K();
    }

    public final boolean K() {
        return w10.c.L();
    }

    public final boolean L() {
        return w10.c.N();
    }

    public final void O(final List<? extends BaseALIoTDevice> alIoTDevices, final boolean z11) {
        j.h(alIoTDevices, "alIoTDevices");
        q qVarR0 = q.h0(0).R0(jf0.a.c());
        final l<Integer, pf0.j> lVar = new l<Integer, pf0.j>() { // from class: com.tplink.iot.viewmodel.notification.MessagePushViewModel$setAllDevicesSubscribeStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                w10.c.m0(z11);
                for (BaseALIoTDevice baseALIoTDevice : alIoTDevices) {
                    SubscribeItemBean subscribeItemBean = new SubscribeItemBean(baseALIoTDevice.getDeviceId());
                    MessagePushViewModel messagePushViewModel = this;
                    String deviceId = baseALIoTDevice.getDeviceId();
                    j.g(deviceId, "device.deviceId");
                    SubscribeItemBean subscribeItemBeanZ = messagePushViewModel.z(deviceId);
                    if (subscribeItemBeanZ != null) {
                        subscribeItemBean.setDeviceSubscribeOffBit(subscribeItemBeanZ.getDeviceSubscribeOffBit());
                    } else if (!z11) {
                        subscribeItemBean.setDeviceSubscribeOffBit(1);
                    }
                    String deviceId2 = baseALIoTDevice.getDeviceId();
                    j.g(deviceId2, "device.deviceId");
                    arrayList.add(deviceId2);
                    arrayList2.add(subscribeItemBean);
                }
                this.mMessagePushRepository.X(arrayList, arrayList2).C();
            }
        };
        qVarR0.G(new g() { // from class: com.tplink.iot.viewmodel.notification.d
            @Override // df0.g
            public final void accept(Object obj) {
                MessagePushViewModel.P(lVar, obj);
            }
        }).L0();
    }

    public final void Q(boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (!w10.c.L()) {
            arrayList.add("marketPromotion");
        }
        if (!z11) {
            String name = EnumMsgSubscribeType.DEVICE_SHARE.getName();
            j.g(name, "DEVICE_SHARE.getName()");
            arrayList.add(name);
        }
        w10.c.d1(z11);
        if (!w10.c.N()) {
            String name2 = EnumMsgSubscribeType.FFS_NEW_DEVICE_FOUND.getName();
            j.g(name2, "FFS_NEW_DEVICE_FOUND.getName()");
            arrayList.add(name2);
        }
        com.tplink.libbaseui.base.utils.j.b(arrayList);
        UnsubscribeMsgParams unsubscribeMsgParams = new UnsubscribeMsgParams();
        unsubscribeMsgParams.setMsgTypes(arrayList);
        this.mMessagePushRepository.Z(unsubscribeMsgParams).L0();
    }

    public final void R(boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (!z11) {
            arrayList.add("marketPromotion");
        }
        w10.c.f1(z11);
        if (!w10.c.J()) {
            String name = EnumMsgSubscribeType.DEVICE_SHARE.getName();
            j.g(name, "DEVICE_SHARE.getName()");
            arrayList.add(name);
        }
        if (!w10.c.N()) {
            String name2 = EnumMsgSubscribeType.FFS_NEW_DEVICE_FOUND.getName();
            j.g(name2, "FFS_NEW_DEVICE_FOUND.getName()");
            arrayList.add(name2);
        }
        com.tplink.libbaseui.base.utils.j.b(arrayList);
        UnsubscribeMsgParams unsubscribeMsgParams = new UnsubscribeMsgParams();
        unsubscribeMsgParams.setMsgTypes(arrayList);
        this.mMessagePushRepository.Z(unsubscribeMsgParams).L0();
    }

    public final void S(boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (!w10.c.L()) {
            arrayList.add("marketPromotion");
        }
        if (!w10.c.J()) {
            String name = EnumMsgSubscribeType.DEVICE_SHARE.getName();
            j.g(name, "DEVICE_SHARE.getName()");
            arrayList.add(name);
        }
        if (!z11) {
            String name2 = EnumMsgSubscribeType.FFS_NEW_DEVICE_FOUND.getName();
            j.g(name2, "FFS_NEW_DEVICE_FOUND.getName()");
            arrayList.add(name2);
        }
        w10.c.g1(z11);
        com.tplink.libbaseui.base.utils.j.b(arrayList);
        UnsubscribeMsgParams unsubscribeMsgParams = new UnsubscribeMsgParams();
        unsubscribeMsgParams.setMsgTypes(arrayList);
        this.mMessagePushRepository.Z(unsubscribeMsgParams).L0();
    }

    public final void T(List<? extends BaseALIoTDevice> deviceList, boolean z11) {
        j.h(deviceList, "deviceList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        w10.c.h1(z11);
        for (BaseALIoTDevice baseALIoTDevice : deviceList) {
            SubscribeItemBean subscribeItemBean = new SubscribeItemBean(baseALIoTDevice.getDeviceId());
            String deviceId = baseALIoTDevice.getDeviceId();
            j.g(deviceId, "device.deviceId");
            SubscribeItemBean subscribeItemBeanZ = z(deviceId);
            if (subscribeItemBeanZ != null) {
                subscribeItemBean.setDeviceSubscribeOffBit(subscribeItemBeanZ.getDeviceSubscribeOffBit());
            }
            String deviceId2 = baseALIoTDevice.getDeviceId();
            j.g(deviceId2, "device.deviceId");
            arrayList.add(deviceId2);
            arrayList2.add(subscribeItemBean);
        }
        this.mMessagePushRepository.X(arrayList, arrayList2).C();
    }

    public final void U(String deviceId, EnumMsgSubscribeType enumMsgSubscribeType, boolean z11) {
        j.h(deviceId, "deviceId");
        SubscribeItemBean subscribeItemBean = new SubscribeItemBean(deviceId);
        SubscribeItemBean subscribeItemBeanZ = z(deviceId);
        if (subscribeItemBeanZ != null) {
            subscribeItemBean.setDeviceSubscribeOffBit(subscribeItemBeanZ.getDeviceSubscribeOffBit());
        }
        if (z11) {
            subscribeItemBean.addSubscribeFunc(enumMsgSubscribeType);
        } else {
            subscribeItemBean.removeSubscribeFunc(enumMsgSubscribeType);
        }
        q<Boolean> qVarY = this.mMessagePushRepository.Y(deviceId, subscribeItemBean);
        final MessagePushViewModel$setSubscribeDeviceTriggered$1 messagePushViewModel$setSubscribeDeviceTriggered$1 = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.notification.MessagePushViewModel$setSubscribeDeviceTriggered$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }
        };
        qVarY.H(new g() { // from class: com.tplink.iot.viewmodel.notification.c
            @Override // df0.g
            public final void accept(Object obj) {
                MessagePushViewModel.W(messagePushViewModel$setSubscribeDeviceTriggered$1, obj);
            }
        }).L0();
    }

    public final void V(final String str, EnumMsgSubscribeType enumMsgSubscribeType, final boolean z11, final boolean z12) {
        SubscribeItemBean subscribeItemBean = new SubscribeItemBean(str);
        j.e(str);
        SubscribeItemBean subscribeItemBeanZ = z(str);
        if (subscribeItemBeanZ != null) {
            subscribeItemBean.setDeviceSubscribeOffBit(subscribeItemBeanZ.getDeviceSubscribeOffBit());
        }
        if (z11) {
            subscribeItemBean.addSubscribeFunc(enumMsgSubscribeType);
        } else {
            subscribeItemBean.removeSubscribeFunc(enumMsgSubscribeType);
        }
        q<Boolean> qVarY = this.mMessagePushRepository.Y(str, subscribeItemBean);
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.notification.MessagePushViewModel$setSubscribeDeviceTriggered$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                if (z12 && z11) {
                    this.N(str).L0();
                }
            }
        };
        qVarY.H(new g() { // from class: com.tplink.iot.viewmodel.notification.b
            @Override // df0.g
            public final void accept(Object obj) {
                MessagePushViewModel.X(lVar, obj);
            }
        }).L0();
    }

    public final void Y(List<? extends BaseALIoTDevice> deviceList, boolean z11) {
        j.h(deviceList, "deviceList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        w10.c.e1(z11);
        for (BaseALIoTDevice baseALIoTDevice : deviceList) {
            SubscribeItemBean subscribeItemBean = new SubscribeItemBean(baseALIoTDevice.getDeviceId());
            String deviceId = baseALIoTDevice.getDeviceId();
            j.g(deviceId, "device.deviceId");
            SubscribeItemBean subscribeItemBeanZ = z(deviceId);
            if (subscribeItemBeanZ != null) {
                subscribeItemBean.setDeviceSubscribeOffBit(subscribeItemBeanZ.getDeviceSubscribeOffBit());
            }
            String deviceId2 = baseALIoTDevice.getDeviceId();
            j.g(deviceId2, "device.deviceId");
            arrayList.add(deviceId2);
            arrayList2.add(subscribeItemBean);
        }
        this.mMessagePushRepository.X(arrayList, arrayList2).C();
    }

    public final List<DeviceNotificationBean> Z(List<? extends BaseALIoTDevice> alIoTDevices) {
        if (alIoTDevices == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : alIoTDevices) {
            String deviceId = baseALIoTDevice.getDeviceId();
            j.g(deviceId, "device.deviceId");
            arrayList.add(new DeviceNotificationBean(baseALIoTDevice, M(deviceId)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.tplink.iot.model.notification.DeviceNotificationFamilyBean> a0(android.content.Context r13, java.util.List<? extends com.tplink.libbasenetwork.base.BaseALIoTDevice> r14, java.util.List<com.tplink.iot.cloud.bean.family.common.FamilyInfo> r15) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.notification.MessagePushViewModel.a0(android.content.Context, java.util.List, java.util.List):java.util.List");
    }

    public final boolean w() {
        return w10.c.b();
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> y() {
        return this.cloudIoTDevicesLiveData;
    }
}
