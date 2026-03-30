package com.tplink.libtapoiotapi.repository.base;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;
import com.tplink.iot.cloud.bean.thing.params.ThingShadowUpdateParams;
import com.tplink.iot.cloud.bean.thing.result.ThingFailResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.cloud.mqtt.MqttRepository;
import com.tplink.libbasenetwork.bean.sub.common.ChildRequestData;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubRequest;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleRequest;
import com.tplink.libiotcloud.bean.ThingModelShadowResult;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameranetwork.net.CameraTransportException;
import com.tplink.libtapoiotapi.repository.base.s1;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTTransportType;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.DeviceResetParams;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class ThingBaseRepository extends IoTBaseRepository implements s1.c {
    private boolean cacheCommonDeviceStatus;
    protected DeviceInfoParams mCacheDeviceInfoParams;
    protected ThingSetting mCacheThingSetting;
    protected MutableLiveData<LocalIoTBaseDevice> mDeviceInfoLiveData;
    protected io.reactivex.subjects.c<IoTDataWrapper<ThingShadowResult>> mGetThingShadowSubject;
    private boolean mIsGettingThingShadow;
    protected MqttRepository mMqttRepository;
    protected AtomicBoolean mNicknameAvatarIsSetting;
    protected ThingCloudRepository mThingCloudRepository;
    protected MutableLiveData<ThingRealTimeInfo> mThingRealInfoLiveData;
    protected AtomicInteger mThingSettingUpdatingCount;
    protected s1 mThingShadowQueue;

    /* JADX INFO: Add missing generic type declarations: [R] */
    class a<R> implements df0.g<R> {
        a() {
        }

        @Override // df0.g
        public void accept(R r11) throws Exception {
            ThingBaseRepository.this.unsubscribeTopic();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    class b<R> implements df0.l<IoTSubResponse<R>, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f66893a;

        b(Class cls) {
            this.f66893a = cls;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(IoTSubResponse<R> ioTSubResponse) throws Exception {
            return (ioTSubResponse.getResult() == null && this.f66893a == Boolean.class) ? (R) Boolean.TRUE : ioTSubResponse.getResult() == null ? (R) this.f66893a.newInstance() : ioTSubResponse.getResult();
        }
    }

    class c implements df0.g<ThingRealTimeInfo> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingRealTimeInfo thingRealTimeInfo) throws Exception {
            ALIoTDevice ioTDevice;
            LocalIoTBaseDevice localIoTDevice;
            LocalIoTBaseDevice localIoTDevice2;
            ThingBaseRepository.this.mThingRealInfoLiveData.postValue(thingRealTimeInfo);
            ALIoTDevice ioTDevice2 = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) ThingBaseRepository.this).mThingContext).getIoTDevice();
            if (ioTDevice2 != null) {
                LocalIoTBaseDevice localIoTDevice3 = ioTDevice2.getLocalIoTDevice();
                if (localIoTDevice3 != null) {
                    localIoTDevice3.updateThingRealTimeInfo(thingRealTimeInfo);
                }
                if (ioTDevice2.isTapoPowerStrip()) {
                    ALIoTDevice ioTDevice3 = ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(ioTDevice2.getOriginalDeviceIdMD5(), PowerStripRepository.class)).getIoTDeviceContext().getIoTDevice();
                    if (ioTDevice3 != null && (localIoTDevice2 = ioTDevice3.getLocalIoTDevice()) != null) {
                        localIoTDevice2.updateThingRealTimeInfo(thingRealTimeInfo);
                    }
                } else if (ioTDevice2.isTapoSwitchStrip() && (ioTDevice = ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(ioTDevice2.getOriginalDeviceIdMD5(), SwitchStripRepository.class)).getIoTDeviceContext().getIoTDevice()) != null && (localIoTDevice = ioTDevice.getLocalIoTDevice()) != null) {
                    localIoTDevice.updateThingRealTimeInfo(thingRealTimeInfo);
                }
            }
            LocalIoTBaseDevice value = ThingBaseRepository.this.mDeviceInfoLiveData.getValue();
            if (value != null) {
                value.updateThingRealTimeInfo(thingRealTimeInfo);
                ThingBaseRepository.this.mDeviceInfoLiveData.postValue(value);
            }
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            ThingBaseRepository thingBaseRepository = ThingBaseRepository.this;
            thingBaseRepository.updateAndPostContextThingSetting(thingBaseRepository.mCacheThingSetting);
        }
    }

    public ThingBaseRepository(ThingContext thingContext) {
        super(thingContext);
        this.mIsGettingThingShadow = false;
        this.mGetThingShadowSubject = PublishSubject.x1();
        this.mThingSettingUpdatingCount = new AtomicInteger(0);
        this.mNicknameAvatarIsSetting = new AtomicBoolean(false);
        this.mDeviceInfoLiveData = new MutableLiveData<>();
        this.mThingRealInfoLiveData = new MutableLiveData<>();
        p7.b bVarC = s7.b.c(thingContext.getAccountContext());
        this.mThingCloudRepository = (ThingCloudRepository) bVarC.a(ThingCloudRepository.class);
        this.mMqttRepository = (MqttRepository) bVarC.a(MqttRepository.class);
        this.mThingShadowQueue = new s1(thingContext, this.mThingCloudRepository, this, this);
    }

    private <T> T buildThingInfo(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel, Class<T> cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        if (thingModel != null) {
            ((ThingContext) this.mThingContext).setThingModel(thingModel);
        }
        return cls.getConstructor(ThingDetail.class, ThingSetting.class, ThingShadowResult.class, ThingModel.class).newInstance(thingDetail, thingSetting, thingShadowResult, thingModel);
    }

    private String getThingGatewayUrlV2() {
        T t11 = this.mThingContext;
        if (t11 != 0) {
            return ((ThingContext) t11).getThingGatewayUrlV2();
        }
        return null;
    }

    private ze0.q<ThingModel> getThingModel() {
        return this.mThingCloudRepository.y0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingModelId());
    }

    private ze0.q<ThingModelShadowResult> getThingModelAndShadow(final String str, final String str2) {
        final ThingModelShadowResult thingModelShadowResult = new ThingModelShadowResult();
        return getThingModel().P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66985a.lambda$getThingModelAndShadow$15(thingModelShadowResult, str, str2, (ThingModel) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ThingBaseRepository.lambda$getThingModelAndShadow$16(thingModelShadowResult, (ThingShadowResult) obj);
            }
        });
    }

    private String getThingName() {
        T t11 = this.mThingContext;
        if (t11 != 0) {
            return ((ThingContext) t11).getThingName();
        }
        return null;
    }

    private ze0.q<ThingRealTimeInfo> getThingRealTimeInfo(String str, String str2) {
        return this.mThingCloudRepository.A0(str, str2).G(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$doGetThingShadow$6(Integer num) throws Exception {
        return !this.mIsGettingThingShadow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$doGetThingShadow$7(String str, String str2, Integer num) throws Exception {
        this.mIsGettingThingShadow = true;
        return getThingShadow(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doGetThingShadow$8(ThingShadowResult thingShadowResult) throws Exception {
        this.mIsGettingThingShadow = false;
        this.mGetThingShadowSubject.onNext(new IoTDataWrapper<>(thingShadowResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doGetThingShadow$9(Throwable th2) throws Exception {
        this.mIsGettingThingShadow = false;
        this.mGetThingShadowSubject.onNext(new IoTDataWrapper<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LocalIoTBaseDevice lambda$getThingInfo$13(Class cls, ThingDetail thingDetail, ThingSetting thingSetting, ThingModelShadowResult thingModelShadowResult) throws Exception {
        ((ThingContext) this.mThingContext).setDataFromThing(true);
        return (LocalIoTBaseDevice) buildThingInfo(thingDetail, thingSetting, checkThingShadowResult(thingModelShadowResult.getShadowResult()), thingModelShadowResult.getThingModel(), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getThingModelAndShadow$15(ThingModelShadowResult thingModelShadowResult, String str, String str2, ThingModel thingModel) throws Exception {
        thingModelShadowResult.setThingModel(thingModel);
        return (thingModel == null || thingModel.getProperties() == null || thingModel.getProperties().isEmpty()) ? ze0.q.h0(new ThingShadowResult()) : multiplexingThingShadow(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ThingModelShadowResult lambda$getThingModelAndShadow$16(ThingModelShadowResult thingModelShadowResult, ThingShadowResult thingShadowResult) throws Exception {
        thingModelShadowResult.setShadowResult(thingShadowResult);
        return thingModelShadowResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DeviceRunningInfoResult lambda$getThingRunningInfo$14(boolean z11, Class cls, ThingDetail thingDetail, ThingSetting thingSetting, ThingModelShadowResult thingModelShadowResult) throws Exception {
        ((ThingContext) this.mThingContext).setDataFromThing(true);
        ThingShadowResult thingShadowResultCheckThingShadowResult = checkThingShadowResult(thingModelShadowResult.getShadowResult());
        if (z11) {
            refreshThingRealTimeInfo(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName());
        }
        return (DeviceRunningInfoResult) buildThingInfo(thingDetail, thingSetting, thingShadowResultCheckThingShadowResult, thingModelShadowResult.getThingModel(), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getThingSetting$17() throws Exception {
        return Boolean.valueOf(this.mThingSettingUpdatingCount.get() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getThingSetting$18(ThingSetting thingSetting) throws Exception {
        ((ThingContext) this.mThingContext).setThingSetting(thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getThingSetting$19(String str, String str2, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return this.mThingCloudRepository.B0(str, str2).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.e1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f66921a.lambda$getThingSetting$18((ThingSetting) obj);
                }
            });
        }
        ThingSetting thingSetting = ((ThingContext) this.mThingContext).getThingSetting();
        if (thingSetting == null) {
            thingSetting = new ThingSetting();
        }
        return ze0.q.h0(thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getThingShadow$10() throws Exception {
        return Boolean.valueOf(this.mThingShadowQueue.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThingShadowResult lambda$getThingShadow$11(String str, ThingShadowListResult thingShadowListResult) throws Exception {
        ThingShadowResult thingShadowResult = thingShadowListResult.getThingShadowResult(((ThingContext) this.mThingContext).getThingName());
        List<ThingFailResult> failThingList = thingShadowListResult.getFailThingList();
        if (failThingList != null && !failThingList.isEmpty()) {
            throw new IoTCloudException(-1, "get shadow failed");
        }
        if (thingShadowResult == null) {
            thingShadowResult = new ThingShadowResult();
            thingShadowResult.setThingName(str);
        }
        this.mThingShadowQueue.A(thingShadowResult);
        return checkThingShadowResult(thingShadowResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getThingShadow$12(String str, final String str2, Boolean bool) throws Exception {
        return bool.booleanValue() ? this.mThingCloudRepository.E0(str, str2).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.i1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66941a.lambda$getThingShadow$11(str2, (ThingShadowListResult) obj);
            }
        }) : ze0.q.h0(getCurrentThingShadowResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$multiplexingThingShadow$4(String str, String str2, io.reactivex.disposables.b bVar) throws Exception {
        doGetThingShadow(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t lambda$multiplexingThingShadow$5(IoTDataWrapper ioTDataWrapper) throws Exception {
        return ioTDataWrapper.getData() == null ? ze0.q.L(ioTDataWrapper.getThrowable()) : ze0.q.h0((ThingShadowResult) ioTDataWrapper.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$postRequest$0(String str, Object obj, Class cls, EnumIoTTransportType enumIoTTransportType, Boolean bool) throws Exception {
        return getIoTClient().w(str, obj, cls, enumIoTTransportType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$postRequest$1(Class cls, IoTResult ioTResult) throws Exception {
        return (ioTResult.getResult() == null && cls == Boolean.class) ? Boolean.TRUE : ioTResult.getResult() == null ? cls.newInstance() : ioTResult.getResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$postRequestChild$2(Class cls, IoTSubResponse ioTSubResponse) throws Exception {
        return (ioTSubResponse.getResult() == null && cls == Boolean.class) ? Boolean.TRUE : ioTSubResponse.getResult() == null ? cls.newInstance() : ioTSubResponse.getResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$routingRepositoryTransport$3(EnumIoTTransportType enumIoTTransportType) throws Exception {
        if (enumIoTTransportType == null && isThingCloudSupported() && !getIoTClient().s()) {
            throw new IoTTransportException(1112);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateDeviceCommonDeviceSubscribe$22(Throwable th2) throws Exception {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null) {
            ((ThingContext) this.mThingContext).getIoTDevice().setCommonDevice(this.cacheCommonDeviceStatus);
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateThingSetting$20(ThingSetting thingSetting, io.reactivex.disposables.b bVar) throws Exception {
        updateAndPostContextThingSetting(thingSetting);
        this.mThingSettingUpdatingCount.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateThingSetting$21() throws Exception {
        this.mThingSettingUpdatingCount.decrementAndGet();
    }

    private ThingShadowState mergeThingShadowState(ThingShadowState thingShadowState, ThingShadowState thingShadowState2) {
        if (thingShadowState == null || thingShadowState.getDesired() == null) {
            return new ThingShadowState(thingShadowState2.getDesired(), thingShadowState2.getDesired());
        }
        Map<String, Object> desired = thingShadowState2.getDesired();
        Map<String, Object> reported = thingShadowState.getReported();
        if (desired != null) {
            Object obj = desired.get("on");
            if (obj instanceof Boolean) {
                reported.put("on", Boolean.valueOf(((Boolean) obj).booleanValue()));
            }
            Object obj2 = desired.get(DefaultStatesBean.KEY_BRIGHTNESS);
            if (obj2 instanceof Number) {
                reported.put(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(((Number) obj2).intValue()));
            }
            Object obj3 = desired.get(CurrentSmartMode.AUTO_MODE);
            if (obj3 instanceof Boolean) {
                reported.put(CurrentSmartMode.AUTO_MODE, Boolean.valueOf(((Boolean) obj3).booleanValue()));
            }
            Object obj4 = desired.get("color_temp");
            if (obj4 instanceof Number) {
                reported.put("color_temp", Integer.valueOf(((Number) obj4).intValue()));
            }
            Object obj5 = desired.get("hue");
            if (obj5 instanceof Number) {
                reported.put("hue", Integer.valueOf(((Number) obj5).intValue()));
            }
            Object obj6 = desired.get("saturation");
            if (obj6 instanceof Number) {
                reported.put("saturation", Integer.valueOf(((Number) obj6).intValue()));
            }
            Object obj7 = desired.get("dynamic_light_effect_enable");
            if (obj7 instanceof Boolean) {
                reported.put("dynamic_light_effect_enable", Boolean.valueOf(((Boolean) obj7).booleanValue()));
            }
            Object obj8 = desired.get("dynamic_light_effect_id");
            if (obj8 instanceof String) {
                reported.put("dynamic_light_effect_id", (String) obj8);
            }
        }
        return thingShadowState;
    }

    private void refreshThingRealTimeInfo(String str, String str2) {
        if (((ThingContext) this.mThingContext).isThingOnline()) {
            getThingRealTimeInfo(str, str2).L0();
        }
    }

    private ze0.a subscribeThingTopic() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.mMqttRepository.J0(thingGatewayUrlV2, thingName, this.mThingShadowQueue);
    }

    private ze0.a unsubscribeThingTopic() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.mMqttRepository.M0(thingGatewayUrlV2, thingName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAndPostContextThingSetting(ThingSetting thingSetting) {
        ThingSetting thingSetting2 = ((ThingContext) this.mThingContext).getThingSetting();
        if (thingSetting2 == null || thingSetting == null) {
            return;
        }
        if (!TextUtils.isEmpty(thingSetting.getAvatarUrl())) {
            thingSetting2.setAvatarUrl(thingSetting.getAvatarUrl());
        }
        if (!TextUtils.isEmpty(thingSetting.getNickname())) {
            thingSetting2.setNickname(thingSetting.getNickname());
        }
        if (thingSetting.getCommonDevice() != null) {
            thingSetting2.setCommonDevice(thingSetting.getCommonDevice());
        }
        if (!TextUtils.isEmpty(thingSetting.getRegion())) {
            thingSetting2.setRegion(thingSetting.getRegion());
        }
        if (!TextUtils.isEmpty(thingSetting.getLang())) {
            thingSetting2.setLang(thingSetting.getLang());
        }
        if (thingSetting.getTimeDiff() != null) {
            thingSetting2.setTimeDiff(thingSetting.getTimeDiff());
        }
        if (thingSetting.getLongitude() != null) {
            thingSetting2.setLongitude(thingSetting.getLongitude());
        }
        if (thingSetting.getLatitude() != null) {
            thingSetting2.setLatitude(thingSetting.getLatitude());
        }
        if (!TextUtils.isEmpty(thingSetting.getSpecs())) {
            thingSetting2.setSpecs(thingSetting.getSpecs());
        }
        if (thingSetting.getDefaultStates() != null) {
            thingSetting2.setDefaultStates(thingSetting.getDefaultStates());
        }
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends DeviceInfoParams> ThingShadowUpdateParams buildThingShadowUpdateParams(T t11) {
        return new ThingShadowUpdateParams(((ThingContext) this.mThingContext).getThingShadowVersion() + 1, new ThingShadowState(t11.toMap()));
    }

    protected void checkAndSubscribeTopic() {
        subscribeThingTopic().G(jf0.a.c()).C();
    }

    protected ThingShadowResult checkThingShadowResult(ThingShadowResult thingShadowResult) {
        if (!this.mThingShadowQueue.o() && thingShadowResult.getVersion() > ((ThingContext) this.mThingContext).getThingShadowVersion()) {
            thingShadowResult = updateResultShadow(thingShadowResult);
        }
        ((ThingContext) this.mThingContext).setThingShadow(thingShadowResult);
        return thingShadowResult;
    }

    @SuppressLint({"CheckResult"})
    protected void doGetThingShadow(final String str, final String str2) {
        ze0.q.h0(1).R0(jf0.a.e()).N(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.base.t0
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f67011a.lambda$doGetThingShadow$6((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67012a.lambda$doGetThingShadow$7(str, str2, (Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.v0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67017a.lambda$doGetThingShadow$8((ThingShadowResult) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.w0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67020a.lambda$doGetThingShadow$9((Throwable) obj);
            }
        });
    }

    protected ThingShadowResult getCurrentThingShadowResult() {
        ThingShadowResult thingShadowResult = new ThingShadowResult();
        thingShadowResult.setThingName(((ThingContext) this.mThingContext).getThingName());
        ThingShadow thingShadow = ((ThingContext) this.mThingContext).getThingShadow();
        if (thingShadow != null) {
            thingShadowResult.setVersion(thingShadow.getVersion());
            ThingShadowState state = thingShadow.getState();
            if (state != null) {
                HashMap map = new HashMap();
                if (state.getReported() != null) {
                    map.putAll(state.getReported());
                }
                if (state.getDesired() != null) {
                    map.putAll(state.getDesired());
                }
                thingShadowResult.setState(new ThingShadowState(state.getDesired(), map));
            }
        }
        return thingShadowResult;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ze0.q<com.google.gson.h> getThingFeature(String str) {
        return this.mThingCloudRepository.t0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), str);
    }

    protected <T extends LocalIoTBaseDevice> ze0.q<T> getThingInfo(String str, String str2, final Class<T> cls) {
        return ze0.q.n1(this.mThingCloudRepository.p0(str, str2), getThingSetting(str, str2), getThingModelAndShadow(str, str2), new df0.h() { // from class: com.tplink.libtapoiotapi.repository.base.z0
            @Override // df0.h
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.f67029a.lambda$getThingInfo$13(cls, (ThingDetail) obj, (ThingSetting) obj2, (ThingModelShadowResult) obj3);
            }
        });
    }

    protected <T extends DeviceRunningInfoResult> ze0.q<T> getThingRunningInfo(String str, String str2, final Class<T> cls, final boolean z11) {
        return ze0.q.n1(this.mThingCloudRepository.p0(str, str2), getThingSetting(str, str2), getThingModelAndShadow(str, str2), new df0.h() { // from class: com.tplink.libtapoiotapi.repository.base.a1
            @Override // df0.h
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.f66898a.lambda$getThingRunningInfo$14(z11, cls, (ThingDetail) obj, (ThingSetting) obj2, (ThingModelShadowResult) obj3);
            }
        });
    }

    protected ze0.q<ThingSetting> getThingSetting(final String str, final String str2) {
        return ze0.q.Z(new Callable() { // from class: com.tplink.libtapoiotapi.repository.base.n0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f66962a.lambda$getThingSetting$17();
            }
        }).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66967a.lambda$getThingSetting$19(str, str2, (Boolean) obj);
            }
        }).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ze0.q<ThingShadowResult> getThingShadow(final String str, final String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? ze0.q.h0(getCurrentThingShadowResult()) : ze0.q.Z(new Callable() { // from class: com.tplink.libtapoiotapi.repository.base.f1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f66927a.lambda$getThingShadow$10();
            }
        }).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.g1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66932a.lambda$getThingShadow$12(str, str2, (Boolean) obj);
            }
        }).R0(jf0.a.c());
    }

    public boolean isBLETMPAvailable() {
        g30.b ioTClient = getIoTClient();
        return ioTClient != null && ioTClient.r();
    }

    public boolean isHttpTMPAvailable() {
        g30.b ioTClient = getIoTClient();
        return ioTClient != null && ioTClient.s();
    }

    protected boolean isMQTTConnectedAndThingTopicSubscribed() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        if (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) {
            return false;
        }
        return this.mMqttRepository.S(thingGatewayUrlV2, thingName);
    }

    protected boolean isThingCloudSupported() {
        return ((ThingContext) this.mThingContext).getThingDevice() != null;
    }

    public ze0.q<ThingShadowResult> multiplexingThingShadow(final String str, final String str2) {
        return this.mGetThingShadowSubject.W0(1L).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.p0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66974a.lambda$multiplexingThingShadow$4(str, str2, (io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ThingBaseRepository.lambda$multiplexingThingShadow$5((IoTDataWrapper) obj);
            }
        });
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        getIoTClient().l();
        this.mThingSettingUpdatingCount.set(0);
        unsubscribeTopic();
        super.onCleared();
    }

    @Override // com.tplink.libtapoiotapi.repository.base.s1.c
    public void onThingShadowUpdated() {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() != null) {
            this.mDeviceInfoLiveData.postValue(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice());
        }
        this.mClientManager.b3();
    }

    protected <R> ze0.q<R> postRequest(String str, Class<R> cls) {
        return postRequest(str, null, cls);
    }

    protected <T, R> ze0.q<R> postRequestChild(String str, T t11, final Class<R> cls, EnumIoTTransportType enumIoTTransportType) {
        String deviceId = ((ThingContext) this.mThingContext).getIoTDevice().getDeviceId();
        g30.b ioTClient = getIoTClient();
        if (ioTClient instanceof d80.j) {
            qb0.a.d("ThingBaseRepository", "ThingBaseRepository postRequestChild Camera Hub Delegate. method: " + str);
            return ((d80.j) ioTClient).I(deviceId, str, t11, cls).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.h1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return ThingBaseRepository.lambda$postRequestChild$2(cls, (IoTSubResponse) obj);
                }
            });
        }
        qb0.a.d("ThingBaseRepository", "ThingBaseRepository postRequestChild IoT Hub. method: " + str);
        return postRequest("control_child", new ChildRequestData(new IoTSubRequest("multipleRequest", new SubMultipleRequest(Collections.singletonList(new IoTSubRequest(str, t11)))), deviceId), com.google.gson.h.class, enumIoTTransportType).k(q30.b.d(str, cls)).i0(new b<>(cls));
    }

    public ze0.q<Boolean> reset() {
        return resetDeviceLocal(0).N();
    }

    public ze0.a resetDeviceLocal(int i11) {
        return postRequest("device_reset", new DeviceResetParams(i11), Boolean.class).b0();
    }

    protected ze0.q<Boolean> routingRepositoryTransport(final EnumIoTTransportType enumIoTTransportType) {
        return ze0.q.Z(new Callable() { // from class: com.tplink.libtapoiotapi.repository.base.m0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f66956a.lambda$routingRepositoryTransport$3(enumIoTTransportType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean tryRemote(Throwable th2) {
        boolean z11 = isThingCloudSupported() && (IoTTransportException.isTransportNotAvailableException(th2) || (th2 instanceof CameraTransportException));
        if (z11) {
            checkAndSubscribeTopic();
        }
        return z11;
    }

    protected void unsubscribeTopic() {
        unsubscribeThingTopic().G(jf0.a.c()).C();
    }

    public ze0.a updateDeviceCommonDeviceSubscribe(boolean z11) {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null) {
            this.cacheCommonDeviceStatus = ((ThingContext) this.mThingContext).getIoTDevice().isCommonDevice();
            this.mClientManager.b3();
            ((ThingContext) this.mThingContext).getIoTDevice().setCommonDevice(z11);
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setCommonDevice(Boolean.valueOf(z11));
        return this.mThingCloudRepository.v1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingSetting).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.y0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67026a.lambda$updateDeviceCommonDeviceSubscribe$22((Throwable) obj);
            }
        });
    }

    protected ThingShadowResult updateResultShadow(ThingShadowResult thingShadowResult) {
        ThingShadowState state;
        ThingShadowResult thingShadowResult2 = new ThingShadowResult();
        thingShadowResult2.setThingName(thingShadowResult.getThingName());
        thingShadowResult2.setVersion(thingShadowResult.getVersion());
        thingShadowResult2.setState(thingShadowResult.getState());
        ThingShadow thingShadow = ((ThingContext) this.mThingContext).getThingShadow();
        if (thingShadow != null && (state = thingShadow.getState()) != null) {
            thingShadowResult2.setState(mergeThingShadowState(thingShadowResult.getState(), state));
        }
        return thingShadowResult2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> ze0.q<com.google.gson.h> updateThingFeature(String str, T t11) {
        return this.mThingCloudRepository.s1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), str, xc0.b.j(t11));
    }

    protected ze0.a updateThingSetting(final ThingSetting thingSetting) {
        this.mCacheThingSetting = thingSetting;
        return this.mThingCloudRepository.v1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingSetting).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.x0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67023a.lambda$updateThingSetting$20(thingSetting, (io.reactivex.disposables.b) obj);
            }
        }).m(new d()).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.base.b1
            @Override // df0.a
            public final void run() throws Exception {
                this.f66903a.lambda$updateThingSetting$21();
            }
        });
    }

    protected <T, R> ze0.q<R> postRequest(String str, T t11, Class<R> cls) {
        return (((ThingContext) this.mThingContext).isSubDevice() || ((ThingContext) this.mThingContext).isTapoPowerStripChildDevice() || ((ThingContext) this.mThingContext).isTapoSwitchChildDevice()) ? postRequestChild(str, t11, cls, null) : postRequest(str, t11, cls, null);
    }

    protected <T, R> ze0.q<R> postRequest(final String str, final T t11, final Class<R> cls, final EnumIoTTransportType enumIoTTransportType) {
        return routingRepositoryTransport(enumIoTTransportType).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66909a.lambda$postRequest$0(str, t11, cls, enumIoTTransportType, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.d1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ThingBaseRepository.lambda$postRequest$1(cls, (IoTResult) obj);
            }
        }).G(new a());
    }
}
