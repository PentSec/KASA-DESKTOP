package com.tplink.libtapoiotapi.repository.child;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.iot.cloud.bean.thing.result.ThingEventLogResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubRequest;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleRequest;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleResponse;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.IoTDeviceFeatureCache;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLogsParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLogsResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.HiddenStatusBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TempHumidityAlertMainSwitchBean;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import com.tplinkra.iot.devices.DeviceRegistry;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class AbstractSubThingRepository extends ThingBaseRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r10.d f67046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f67047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f67048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.subjects.c<IoTDataWrapper<LocalIoTBaseDevice>> f67049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.subjects.c<IoTDataWrapper<DeviceRunningInfoResult>> f67050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Class<? extends LocalIoTBaseDevice> f67051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class<? extends DeviceRunningInfoResult> f67052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MutableLiveData<NextEvent> f67053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<ThingFirmware> f67054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final MutableLiveData<ThingUsage> f67055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<TriggerLog> f67056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MutableLiveData<BatteryDetectInfoResult> f67057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final MutableLiveData<RealTimeBatteryInfoResult> f67058m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final MutableLiveData<FirmwareDownloadState> f67059n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final MutableLiveData<TempHumidityAlertMainSwitchBean> f67060o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableLiveData<HiddenStatusBean> f67061p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MutableLiveData<AutoUpdateBean> f67062q;

    class a implements df0.l<Throwable, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AutoUpdateBean f67063a;

        a(AutoUpdateBean autoUpdateBean) {
            this.f67063a = autoUpdateBean;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(Throwable th2) throws Exception {
            return AbstractSubThingRepository.this.updateThingFeature(EnumFeatureType.AUTO_UPDATE_MODE.getName(), this.f67063a).b0();
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.f("FFS", "set time fail");
        }
    }

    class c implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeParams f67066a;

        c(DeviceTimeParams deviceTimeParams) {
            this.f67066a = deviceTimeParams;
        }

        @Override // df0.a
        public void run() throws Exception {
            LocalIoTBaseDevice localIoTDevice;
            qb0.a.f("FFS", "set time success");
            ALIoTDevice ioTDevice = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) AbstractSubThingRepository.this).mThingContext).getIoTDevice();
            if (!(ioTDevice instanceof ALIoTDevice) || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return;
            }
            localIoTDevice.setRegion(this.f67066a.getRegion());
            localIoTDevice.setTimeDiff(this.f67066a.getTimeDiff());
        }
    }

    public AbstractSubThingRepository(ThingContext thingContext, Class<? extends LocalIoTBaseDevice> cls, Class<? extends DeviceRunningInfoResult> cls2) {
        super(thingContext);
        this.f67046a = r10.d.H0();
        this.f67047b = false;
        this.f67048c = false;
        this.f67049d = PublishSubject.x1();
        this.f67050e = PublishSubject.x1();
        this.f67053h = new MutableLiveData<>();
        this.f67054i = new MutableLiveData<>();
        this.f67055j = new MutableLiveData<>();
        this.f67056k = new MutableLiveData<>();
        this.f67057l = new MutableLiveData<>();
        this.f67058m = new MutableLiveData<>();
        this.f67059n = new MutableLiveData<>();
        this.f67060o = new MutableLiveData<>();
        this.f67061p = new MutableLiveData<>();
        this.f67062q = new MutableLiveData<>();
        this.f67051f = cls;
        this.f67052g = cls2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TriggerLog A2(ThingEventLogResult thingEventLogResult) throws Exception {
        List<ThingEventLog> events = thingEventLogResult.getEvents();
        if (events == null || events.isEmpty()) {
            return null;
        }
        return new TriggerLog(events.get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B2(TriggerLog triggerLog) throws Exception {
        this.f67056k.postValue(triggerLog);
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t C2(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.d0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D2(NextEvent nextEvent) throws Exception {
        this.f67053h.postValue(nextEvent);
    }

    private void E1() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        boolean zIsSupportComponent = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().isSupportComponent(EnumIoTComponent.TRIGGER_LOG);
        boolean zIsTapoProtocolSwitch = ((ThingContext) this.mThingContext).getIoTDevice().isTapoProtocolSwitch();
        if (!zIsSupportComponent || zIsTapoProtocolSwitch) {
            return;
        }
        D1().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E2(Throwable th2) throws Exception {
        this.f67053h.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RealTimeBatteryInfoResult F2(com.google.gson.h hVar) throws Exception {
        return (RealTimeBatteryInfoResult) xc0.b.a(hVar, RealTimeBatteryInfoResult.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t G2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.BATTERY_DETECTION.getName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.v1
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.F2((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H2(RealTimeBatteryInfoResult realTimeBatteryInfoResult) throws Exception {
        this.mClientManager.b3();
    }

    private void I1() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null || !((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().isSupportComponent(EnumIoTComponent.BATTERY_DETECT)) {
            return;
        }
        H1().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67367a.H2((RealTimeBatteryInfoResult) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I2(SubMultipleResponse subMultipleResponse) throws Exception {
        for (IoTSubResponse<?> ioTSubResponse : subMultipleResponse.getResponses()) {
            String method = ioTSubResponse.getMethod();
            if (method != null) {
                switch (method) {
                    case "get_rt_battery_info":
                        RealTimeBatteryInfoResult realTimeBatteryInfoResult = (RealTimeBatteryInfoResult) w3(ioTSubResponse, RealTimeBatteryInfoResult.class);
                        if (realTimeBatteryInfoResult != null) {
                            this.f67058m.postValue(realTimeBatteryInfoResult);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "get_battery_detect_info":
                        BatteryDetectInfoResult batteryDetectInfoResult = (BatteryDetectInfoResult) w3(ioTSubResponse, BatteryDetectInfoResult.class);
                        if (batteryDetectInfoResult != null) {
                            LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
                            if (localIoTDevice instanceof IoTSubDevice) {
                                ((IoTSubDevice) localIoTDevice).setAtLowBattery(batteryDetectInfoResult.isLow());
                            }
                            this.mDeviceInfoLiveData.postValue(localIoTDevice);
                            this.f67057l.postValue(batteryDetectInfoResult);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "get_fw_download_state":
                        FirmwareDownloadState firmwareDownloadState = (FirmwareDownloadState) w3(ioTSubResponse, FirmwareDownloadState.class);
                        if (firmwareDownloadState != null) {
                            this.f67059n.postValue(firmwareDownloadState);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
        }
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(ze0.v vVar) {
        L1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ HiddenStatusBean K2(com.google.gson.h hVar) throws Exception {
        return (HiddenStatusBean) xc0.b.a(hVar, HiddenStatusBean.class);
    }

    private void L1() {
        E1();
        y1();
        I1();
        v1();
        R1();
        O1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t L2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.HIDDEN_STATUS_INFO.getName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.b2
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.K2((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    private void M1(@NonNull d80.j jVar) {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null) {
            return;
        }
        jVar.H(((ThingContext) this.mThingContext).getIoTDevice().getDeviceId(), w1()).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.x0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67421a.I2((SubMultipleResponse) obj);
            }
        }).r0(new ze0.t() { // from class: com.tplink.libtapoiotapi.repository.child.y0
            @Override // ze0.t
            public final void subscribe(ze0.v vVar) {
                this.f67431a.J2(vVar);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M2(HiddenStatusBean hiddenStatusBean) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice instanceof IoTSubDevice) {
            ((IoTSubDevice) localIoTDevice).setHidden(hiddenStatusBean.getHidden());
        }
        this.mDeviceInfoLiveData.postValue(localIoTDevice);
        this.f67061p.postValue(hiddenStatusBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N2(HiddenStatusBean hiddenStatusBean) throws Exception {
        this.mClientManager.b3();
    }

    private void O1() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null || !DeviceRegistry.Energy.KE100.equals(((ThingContext) this.mThingContext).getIoTDevice().getDeviceModel())) {
            return;
        }
        N1().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.a0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67106a.N2((HiddenStatusBean) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TempHumidityAlertMainSwitchBean O2(com.google.gson.h hVar) throws Exception {
        return (TempHumidityAlertMainSwitchBean) xc0.b.a(hVar, TempHumidityAlertMainSwitchBean.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t P2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.SET_TEMP_HUMIDITY_NOTIFICATION.getName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.O2((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q2(TempHumidityAlertMainSwitchBean tempHumidityAlertMainSwitchBean) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice instanceof IoTSubDevice) {
            ((IoTSubDevice) localIoTDevice).setTempHumNotification(tempHumidityAlertMainSwitchBean.getEnable());
        }
        this.mDeviceInfoLiveData.postValue(localIoTDevice);
        this.f67060o.postValue(tempHumidityAlertMainSwitchBean);
    }

    private void R1() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        boolean zIsSupportComponent = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().isSupportComponent(EnumIoTComponent.TEMP_HUMIDITY_RECORD);
        boolean zEquals = DeviceRegistry.Energy.KE110.equals(((ThingContext) this.mThingContext).getIoTDevice().getDeviceModel());
        if (zIsSupportComponent && zEquals) {
            Q1().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.l0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f67259a.R2((TempHumidityAlertMainSwitchBean) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(TempHumidityAlertMainSwitchBean tempHumidityAlertMainSwitchBean) throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t S2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.AUTO_UPDATE_MODE.getName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t T1(ThingServiceExecResult thingServiceExecResult) throws Exception {
        FirmwareDownloadState firmwareDownloadState;
        if (thingServiceExecResult.getData() != null) {
            try {
                firmwareDownloadState = (FirmwareDownloadState) xc0.b.c(thingServiceExecResult.getData().f().s("result"), FirmwareDownloadState.class);
            } catch (Exception unused) {
                firmwareDownloadState = null;
            }
        } else {
            firmwareDownloadState = null;
        }
        if (firmwareDownloadState == null) {
            return getFirmwareDownloadStateByCloud();
        }
        qb0.a.q("Firmware", "Exec getFwDownloadState service result: " + xc0.b.g(firmwareDownloadState));
        return ze0.q.h0(firmwareDownloadState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AutoUpdateBean T2(com.google.gson.h hVar) throws Exception {
        return (AutoUpdateBean) xc0.b.a(hVar, AutoUpdateBean.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t U1(Throwable th2) throws Exception {
        return getFirmwareDownloadStateByCloud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U2(AutoUpdateBean autoUpdateBean) throws Exception {
        this.f67062q.postValue(autoUpdateBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t V1(Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.q.L(th2);
        }
        if (((ThingContext) this.mThingContext).getThingModel().getThingService("getFwDownloadState") != null) {
            return this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("getFwDownloadState")).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.f1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f67180a.T1((ThingServiceExecResult) obj);
                }
            }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.g1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f67192a.U1((Throwable) obj);
                }
            });
        }
        return getFirmwareDownloadStateByCloud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2(io.reactivex.disposables.b bVar) throws Exception {
        doGetDeviceInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1() throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t W2(IoTDataWrapper ioTDataWrapper) throws Exception {
        return ioTDataWrapper.getData() == null ? ze0.q.L(ioTDataWrapper.getThrowable()) : ze0.q.h0((LocalIoTBaseDevice) ioTDataWrapper.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean X1(Integer num) throws Exception {
        return !this.f67047b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(io.reactivex.disposables.b bVar) throws Exception {
        doGetDeviceRunningInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Y1(Integer num) throws Exception {
        this.f67047b = true;
        return getDeviceInfo(this.f67051f).f(LocalIoTBaseDevice.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Y2(IoTDataWrapper ioTDataWrapper) throws Exception {
        return ioTDataWrapper.getData() == null ? ze0.q.L(ioTDataWrapper.getThrowable()) : ze0.q.h0((DeviceRunningInfoResult) ioTDataWrapper.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        this.f67047b = false;
        this.f67049d.onNext(new IoTDataWrapper<>(localIoTBaseDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Z2(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        K1();
        updateComponentNegotiation(deviceRunningInfoResult);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a2(Throwable th2) throws Exception {
        this.f67047b = false;
        this.f67049d.onNext(new IoTDataWrapper<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a3(Boolean bool) throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b2(Integer num) throws Exception {
        return !this.f67048c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t b3(Boolean bool) throws Exception {
        return bool.booleanValue() ? multiplexingDeviceRunningInfo().i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.z0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67445a.Z2((DeviceRunningInfoResult) obj);
            }
        }) : syncComponentInfoAndDeviceInfo().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.a1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67107a.a3((Boolean) obj);
            }
        });
    }

    private List<ComponentBean> buildComponentList(List<ThingComponent> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ThingComponent> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ComponentBean(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t c2(Integer num) throws Exception {
        this.f67048c = true;
        return B1(this.f67052g, false).f(DeviceRunningInfoResult.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        this.f67048c = false;
        this.f67050e.onNext(new IoTDataWrapper<>(deviceRunningInfoResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d3() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    @SuppressLint({"CheckResult"})
    private void doGetDeviceInfo() {
        ze0.q.h0(1).R0(jf0.a.e()).N(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.child.r1
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f67344a.X1((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.s1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67357a.Y1((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67369a.Z1((LocalIoTBaseDevice) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.u1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67383a.a2((Throwable) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    private void doGetDeviceRunningInfo() {
        ze0.q.h0(1).R0(jf0.a.e()).N(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.child.c2
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f67139a.b2((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.d2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67156a.c2((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.e2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67168a.d2((DeviceRunningInfoResult) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.f2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67181a.e2((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e2(Throwable th2) throws Exception {
        this.f67048c = false;
        this.f67050e.onNext(new IoTDataWrapper<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e e3(DeviceInfoParams deviceInfoParams, Throwable th2) throws Exception {
        return tryRemote(th2) ? updateThingSetting(deviceInfoParams.toThingSetting()) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ BatteryDetectInfoResult f2(ThingShadowResult thingShadowResult) throws Exception {
        boolean z11 = false;
        if (thingShadowResult.getState() == null || thingShadowResult.getState().getReported() == null) {
            return new BatteryDetectInfoResult(false);
        }
        Object obj = thingShadowResult.getState().getReported().get("at_low_battery");
        if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            z11 = true;
        }
        return new BatteryDetectInfoResult(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(DeviceInfoParams deviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        postDeviceInfoData(deviceInfoParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t g2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingShadow(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.w1
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.f2((ThingShadowResult) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(DeviceInfoParams deviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        postDeviceInfoData(deviceInfoParams);
    }

    private ze0.q<FirmwareDownloadState> getFirmwareDownloadStateByCloud() {
        return this.mThingCloudRepository.X(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h2(BatteryDetectInfoResult batteryDetectInfoResult) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice instanceof IoTSubDevice) {
            ((IoTSubDevice) localIoTDevice).setAtLowBattery(batteryDetectInfoResult.isLow());
        }
        this.mDeviceInfoLiveData.postValue(localIoTDevice);
        this.f67057l.postValue(batteryDetectInfoResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e h3(DeviceInfoParams deviceInfoParams, Throwable th2) throws Exception {
        return (tryRemote(th2) && isMatchThingModel(deviceInfoParams)) ? this.mThingShadowQueue.B(buildThingShadowUpdateParams(deviceInfoParams)) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i2(BatteryDetectInfoResult batteryDetectInfoResult) throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3(boolean z11, DeviceInfoParams deviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        if (z11) {
            postDeviceInfoData(deviceInfoParams);
        }
    }

    private <T extends DeviceInfoParams> boolean isMatchThingModel(T t11) {
        ThingModel thingModel = ((ThingContext) this.mThingContext).getThingModel();
        return thingModel == null || t11.isMatchThingModel(thingModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List j2(ThingComponentResult thingComponentResult) throws Exception {
        return buildComponentList(thingComponentResult.getComponentList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j3(boolean z11, Throwable th2) throws Exception {
        if (z11) {
            rollbackDeviceInfoData(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t k2(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.o0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e k3(DeviceTimeParams deviceTimeParams, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setRegion(deviceTimeParams.getRegion());
        thingSetting.setTimeDiff(Integer.valueOf(deviceTimeParams.getTimeDiff()));
        return this.mThingCloudRepository.v1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l2(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        ((ThingContext) this.mThingContext).setDataFromThing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3() throws Exception {
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof LocalIoTBaseDevice)) {
            return;
        }
        LocalIoTBaseDevice localIoTBaseDevice = (LocalIoTBaseDevice) ioTDevice.getLocalIoTDevice();
        localIoTBaseDevice.setHasSetLocationInfo(true);
        this.mDeviceInfoLiveData.postValue(localIoTBaseDevice);
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t m2(Class cls, Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingInfo(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), cls) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m3() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    private ze0.q<LocalIoTBaseDevice> multiplexingDeviceInfo() {
        return this.f67049d.W0(1L).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.h1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67205a.V2((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.i1
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.W2((IoTDataWrapper) obj);
            }
        });
    }

    private ze0.q<DeviceRunningInfoResult> multiplexingDeviceRunningInfo() {
        return this.f67050e.W0(1L).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.k1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67246a.X2((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.l1
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.Y2((IoTDataWrapper) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n2(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        this.mDeviceInfoLiveData.postValue(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n3() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o2(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        ((ThingContext) this.mThingContext).setDataFromThing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o3(AutoUpdateBean autoUpdateBean) throws Exception {
        this.f67062q.postValue(autoUpdateBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t p2(Class cls, boolean z11, Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingRunningInfo(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), cls, z11) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean p3(LocalIoTBaseDevice localIoTBaseDevice, List list) throws Exception {
        localIoTBaseDevice.setComponents(list);
        if (((ThingContext) this.mThingContext).getIoTDevice() != null) {
            ((ThingContext) this.mThingContext).getIoTDevice().updateLocalIoTDevice(localIoTBaseDevice);
        }
        updateLatestIoTDeviceCache(localIoTBaseDevice.getFwVer(), list);
        qz.d.e("AbstractSubThingRepository#syncComponentInfoAndDeviceInfo", this.mThingContext);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q2(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        ((ThingContext) this.mThingContext).getIoTDevice().updateIoTDeviceStateOnline();
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice != null) {
            localIoTDevice.updateDeviceRunningInfo(deviceRunningInfoResult, ((ThingContext) this.mThingContext).isDataFromThing());
            this.mDeviceInfoLiveData.postValue(localIoTDevice);
        }
        this.mClientManager.b3();
        qz.d.e("AbstractSubThingRepository#getDeviceRunningInfo", this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean q3(Throwable th2) throws Exception {
        return th2 instanceof IoTTransportException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(Throwable th2) throws Exception {
        if (!IoTTransportException.isCancelException(th2)) {
            ((ThingContext) this.mThingContext).getIoTDevice().setDeviceState(EnumIoTDeviceState.OFFLINE);
            this.mClientManager.b3();
        }
        qz.d.d("AbstractSubThingRepository#getDeviceRunningInfo", th2, this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r3(Boolean bool) throws Exception {
        K1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t s2(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.G0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s3(Throwable th2) throws Exception {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null) {
            ((ThingContext) this.mThingContext).getIoTDevice().setDeviceState(EnumIoTDeviceState.OFFLINE);
        }
        qz.d.d("AbstractSubThingRepository#syncComponentInfoAndDeviceInfo", th2, this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(ThingUsage thingUsage) throws Exception {
        this.f67055j.postValue(thingUsage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3(List list) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice != null) {
            localIoTDevice.setComponents(list);
            updateLatestIoTDeviceCache(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().getFwVer(), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t u2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getFirmwareDownloadStateByCloud() : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(List list) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice != null) {
            localIoTDevice.setComponents(list);
            updateLatestIoTDeviceCache(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().getFwVer(), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void updateComponentNegotiation(DeviceRunningInfoResult deviceRunningInfoResult) {
        if (deviceRunningInfoResult == null || TextUtils.isEmpty(deviceRunningInfoResult.getFwVer())) {
            return;
        }
        String strM0 = this.f67046a.m0(((ThingContext) this.mThingContext).getDeviceIdMD5());
        IoTDeviceFeatureCache ioTDeviceFeatureCache = strM0 != null ? (IoTDeviceFeatureCache) xc0.b.b(strM0, IoTDeviceFeatureCache.class) : null;
        if (ioTDeviceFeatureCache == null || !deviceRunningInfoResult.getFwVer().equals(ioTDeviceFeatureCache.getFirmwareVersion())) {
            getComponentNegotiation().R0(jf0.a.c()).M0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.c0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f67136a.t3((List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void updateComponentNegotiationAfterUpdated(DeviceRunningInfoResult deviceRunningInfoResult) {
        if (deviceRunningInfoResult == null || TextUtils.isEmpty(deviceRunningInfoResult.getFwVer())) {
            return;
        }
        getComponentNegotiation().R0(jf0.a.c()).M0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.p0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67315a.u3((List) obj);
            }
        });
    }

    private void updateLatestIoTDeviceCache(String str, List<ComponentBean> list) {
        this.f67046a.P1(((ThingContext) this.mThingContext).getDeviceIdMD5(), xc0.b.i(new IoTDeviceFeatureCache(str, list)));
    }

    private void v1() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().isUserRoleTypeDevice() || !((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().isSupportComponent(EnumIoTComponent.FIRMWARE)) {
            return;
        }
        checkFirmwareDownloadState().B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.k0
            @Override // df0.a
            public final void run() throws Exception {
                this.f67245a.W1();
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t v2(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.u0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e v3(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.y1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.a.p(th2);
    }

    private SubMultipleRequest w1() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) {
            return new SubMultipleRequest(Collections.emptyList());
        }
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        ArrayList arrayList = new ArrayList();
        if (localIoTDevice.isSupportComponent(EnumIoTComponent.BATTERY_DETECT)) {
            arrayList.add(new IoTSubRequest("get_battery_detect_info", null));
            arrayList.add(new IoTSubRequest("get_rt_battery_info", null));
        }
        if (((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().isSupportComponent(EnumIoTComponent.FIRMWARE)) {
            arrayList.add(new IoTSubRequest("get_fw_download_state", null));
        }
        return new SubMultipleRequest(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w2(ThingFirmware thingFirmware) throws Exception {
        this.f67054i.postValue(thingFirmware);
        this.mClientManager.t0(((ThingContext) this.mThingContext).getDeviceIdMD5(), thingFirmware);
    }

    @Nullable
    private <T> T w3(@Nullable IoTSubResponse<?> ioTSubResponse, @NonNull Class<T> cls) {
        if (ioTSubResponse != null && ioTSubResponse.getErrorCode() == 0) {
            try {
                return (T) xc0.b.b(xc0.b.g(ioTSubResponse.getResult()), cls);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private ze0.q<BatteryDetectInfoResult> x1() {
        return postRequest("get_battery_detect_info", BatteryDetectInfoResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.p1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67316a.g2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.q1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67330a.h2((BatteryDetectInfoResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TriggerLog x2(TriggerLogsResult triggerLogsResult) throws Exception {
        if (triggerLogsResult.getLogs().isEmpty()) {
            return null;
        }
        return triggerLogsResult.getLogs().get(0);
    }

    private void y1() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null || !((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().isSupportComponent(EnumIoTComponent.BATTERY_DETECT)) {
            return;
        }
        x1().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67328a.i2((BatteryDetectInfoResult) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(TriggerLog triggerLog) throws Exception {
        this.f67056k.postValue(triggerLog);
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean z2(ThingEventLogResult thingEventLogResult) throws Exception {
        return (thingEventLogResult.getEvents() == null || thingEventLogResult.getEvents().isEmpty()) ? false : true;
    }

    public MutableLiveData<FirmwareDownloadState> A1() {
        return this.f67059n;
    }

    protected <T extends DeviceRunningInfoResult> ze0.q<T> B1(final Class<T> cls, final boolean z11) {
        return postRequest("get_device_running_info", cls).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67368a.o2((DeviceRunningInfoResult) obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67380a.p2(cls, z11, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.v0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67395a.q2((DeviceRunningInfoResult) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.w0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67409a.r2((Throwable) obj);
            }
        });
    }

    public MutableLiveData<ThingFirmware> C1() {
        return this.f67054i;
    }

    public ze0.q<TriggerLog> D1() {
        return ((ThingContext) this.mThingContext).getIoTDevice().isNoCloud() ? postRequest("get_trigger_logs", new TriggerLogsParams(((ThingContext) this.mThingContext).getThingName(), 0, 1), TriggerLogsResult.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.x2((TriggerLogsResult) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.v
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67394a.y2((TriggerLog) obj);
            }
        }) : this.mThingCloudRepository.s0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), null, null, 1, null, "DESC", "normal").N(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.child.x
            @Override // df0.n
            public final boolean test(Object obj) {
                return AbstractSubThingRepository.z2((ThingEventLogResult) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.A2((ThingEventLogResult) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.z
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67444a.B2((TriggerLog) obj);
            }
        });
    }

    public MutableLiveData<TriggerLog> F1() {
        return this.f67056k;
    }

    public MutableLiveData<NextEvent> G1() {
        return this.f67053h;
    }

    public ze0.q<RealTimeBatteryInfoResult> H1() {
        ze0.q qVarQ0 = postRequest("get_rt_battery_info", RealTimeBatteryInfoResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67341a.G2((Throwable) obj);
            }
        });
        final MutableLiveData<RealTimeBatteryInfoResult> mutableLiveData = this.f67058m;
        Objects.requireNonNull(mutableLiveData);
        return qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.s
            @Override // df0.g
            public final void accept(Object obj) {
                mutableLiveData.postValue((RealTimeBatteryInfoResult) obj);
            }
        });
    }

    public LiveData<RealTimeBatteryInfoResult> J1() {
        return this.f67058m;
    }

    public void K1() {
        qb0.a.d("AbstractSubThingRepo", "getSubDeviceFeatureForHomeIfNeeded");
        g30.b ioTClient = getIoTClient();
        if (!(ioTClient instanceof d80.j) || !ioTClient.s()) {
            L1();
        } else {
            E1();
            M1((d80.j) ioTClient);
        }
    }

    public ze0.q<HiddenStatusBean> N1() {
        return postRequest("get_hidden_status_info", HiddenStatusBean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.m1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67273a.L2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.n1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67287a.M2((HiddenStatusBean) obj);
            }
        });
    }

    public MutableLiveData<HiddenStatusBean> P1() {
        return this.f67061p;
    }

    public ze0.q<TempHumidityAlertMainSwitchBean> Q1() {
        return postRequest("get_temp_humidity_notification", TempHumidityAlertMainSwitchBean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67178a.P2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67191a.Q2((TempHumidityAlertMainSwitchBean) obj);
            }
        });
    }

    public LiveData<TempHumidityAlertMainSwitchBean> S1() {
        return this.f67060o;
    }

    public ze0.q<FirmwareDownloadState> checkFirmwareDownloadState() {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().isUserRoleTypeDevice()) {
            return ze0.q.h0(new FirmwareDownloadState());
        }
        ze0.q qVarQ0 = postRequest("get_fw_download_state", FirmwareDownloadState.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.d1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67155a.V1((Throwable) obj);
            }
        });
        final MutableLiveData<FirmwareDownloadState> mutableLiveData = this.f67059n;
        Objects.requireNonNull(mutableLiveData);
        return qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.o1
            @Override // df0.g
            public final void accept(Object obj) {
                mutableLiveData.postValue((FirmwareDownloadState) obj);
            }
        });
    }

    public LiveData<AutoUpdateBean> getAutoUpdateInfoLiveData() {
        return this.f67062q;
    }

    public ze0.q<List<ComponentBean>> getComponentNegotiation() {
        return postRequest("component_nego", ThingComponentResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67154a.k2((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67166a.j2((ThingComponentResult) obj);
            }
        });
    }

    protected <T extends LocalIoTBaseDevice> ze0.q<T> getDeviceInfo(final Class<T> cls) {
        return postRequest("get_device_info", cls).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.x1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67422a.l2((LocalIoTBaseDevice) obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.y1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67432a.m2(cls, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.a2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67108a.n2((LocalIoTBaseDevice) obj);
            }
        }).R0(jf0.a.c());
    }

    public LiveData<LocalIoTBaseDevice> getDeviceInfoLiveData() {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() != null) {
            g80.l.g(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice());
            this.mDeviceInfoLiveData.postValue(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice());
        }
        return this.mDeviceInfoLiveData;
    }

    public ze0.q<? extends DeviceRunningInfoResult> getDeviceRunningInfo() {
        return this.mNicknameAvatarIsSetting.get() ? ze0.q.K() : B1(this.f67052g, false).G(new s0(this));
    }

    public ze0.q<? extends DeviceRunningInfoResult> getDeviceRunningInfoAfterUpdated() {
        return this.mNicknameAvatarIsSetting.get() ? ze0.q.K() : B1(this.f67052g, false).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.e
            @Override // df0.g
            public final void accept(Object obj) {
                this.f67165a.updateComponentNegotiationAfterUpdated((DeviceRunningInfoResult) obj);
            }
        });
    }

    public ze0.q<? extends DeviceRunningInfoResult> getDeviceRunningInfoWithRealTimeInfo() {
        return this.mNicknameAvatarIsSetting.get() ? ze0.q.K() : B1(this.f67052g, true).G(new s0(this));
    }

    public ze0.q<ThingUsage> getDeviceUsage() {
        return postRequest("get_device_usage", ThingUsage.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.z1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67446a.s2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.g2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67193a.t2((ThingUsage) obj);
            }
        });
    }

    public LiveData<ThingUsage> getDeviceUsageLiveData() {
        return this.f67055j;
    }

    public ze0.q<FirmwareDownloadState> getFirmwareDownloadState() {
        return postRequest("get_fw_download_state", FirmwareDownloadState.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67329a.u2((Throwable) obj);
            }
        });
    }

    public ze0.q<ThingFirmware> getFirmwareLatestInfo() {
        T t11 = this.mThingContext;
        if (t11 == 0) {
            return ze0.q.h0(new ThingFirmware());
        }
        ALIoTDevice ioTDevice = ((ThingContext) t11).getIoTDevice();
        return (ioTDevice == null || ioTDevice.isUserRoleTypeDevice()) ? ze0.q.h0(new ThingFirmware()) : postRequest("get_latest_fw", ThingFirmware.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67244a.v2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67271a.w2((ThingFirmware) obj);
            }
        });
    }

    public ze0.q<NextEvent> getNextEvent() {
        return postRequest("get_next_event", NextEvent.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.m0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67272a.C2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.n0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67286a.D2((NextEvent) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.o0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67302a.E2((Throwable) obj);
            }
        });
    }

    public ze0.q<AutoUpdateBean> getThingAutoUpdateInfo() {
        return postRequest("get_auto_update_info", com.google.gson.h.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.f0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67179a.S2((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractSubThingRepository.T2((com.google.gson.h) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.i0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67218a.U2((AutoUpdateBean) obj);
            }
        });
    }

    public void modifyFirmwareLatestInfo(boolean z11) {
        ThingFirmware value = this.f67054i.getValue();
        if (value != null) {
            value.setNeedToUpgrade(z11);
        }
        this.f67054i.postValue(value);
        this.mClientManager.t0(((ThingContext) this.mThingContext).getDeviceIdMD5(), value);
    }

    protected <T extends DeviceInfoParams> void postDeviceInfoData(T t11) {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        this.mCacheDeviceInfoParams = localIoTDevice.getDeviceInfoParams();
        localIoTDevice.updateDeviceInfoParam(t11);
        this.mDeviceInfoLiveData.postValue(localIoTDevice);
        this.mClientManager.b3();
    }

    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        qb0.a.d("AbstractSubThingRepo", "refreshComponentInfoAndDeviceInfo: " + ((ThingContext) this.mThingContext).getDeviceId());
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        if (ioTDevice != null) {
            BaseALIoTDevice baseALIoTDeviceS1 = ioTDevice.getParentDeviceIDMD5() != null ? this.mClientManager.s1(ioTDevice.getParentDeviceIDMD5()) : null;
            if (baseALIoTDeviceS1 == null || !TextUtils.equals(ioTDevice.getFamilyId(), baseALIoTDeviceS1.getFamilyId())) {
                qb0.a.d("AbstractSubThingRepo", "refreshComponentInfoAndDeviceInfo by self. " + ((ThingContext) this.mThingContext).getDeviceId());
                return ze0.q.h0(Boolean.valueOf(((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().isOnline())).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.d
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return this.f67153a.b3((Boolean) obj);
                    }
                }).t0(Boolean.FALSE);
            }
        }
        return ze0.q.h0(Boolean.TRUE);
    }

    protected void rollbackDeviceInfoData(Throwable th2) {
        if (IoTTransportException.isCancelException(th2) || ((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        localIoTDevice.updateDeviceInfoParam(this.mCacheDeviceInfoParams);
        this.mDeviceInfoLiveData.postValue(localIoTDevice);
        this.mClientManager.b3();
    }

    public ze0.a setAvatar(String str) {
        this.mNicknameAvatarIsSetting.set(true);
        return ((ThingContext) this.mThingContext).getThingDevice() != null ? setDeviceInfoRemotely(new DeviceInfoParams((String) null, str)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.o
            @Override // df0.a
            public final void run() throws Exception {
                this.f67301a.c3();
            }
        }) : setDeviceInfo(new DeviceInfoParams((String) null, str)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.p
            @Override // df0.a
            public final void run() throws Exception {
                this.f67314a.d3();
            }
        });
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceInfo(final T t11) {
        return setDeviceInfoLocally(t11).x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.b1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67123a.e3(t11, (Throwable) obj);
            }
        }).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.c1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67137a.f3(t11, (io.reactivex.disposables.b) obj);
            }
        }).m(new e1(this));
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceInfoLocally(T t11) {
        return postRequest("set_device_info", t11, Boolean.class).b0();
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceInfoRemotely(final T t11) {
        return updateThingSetting(t11.toThingSetting()).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.j1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67230a.g3(t11, (io.reactivex.disposables.b) obj);
            }
        }).m(new e1(this));
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceShadow(T t11) {
        return setDeviceShadow(t11, true);
    }

    public ze0.a setDeviceTime(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        TimeZone timeZone = TimeZone.getTimeZone(str);
        final DeviceTimeParams deviceTimeParams = new DeviceTimeParams(jCurrentTimeMillis, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
        return postRequest("set_device_time", deviceTimeParams, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67284a.k3(deviceTimeParams, (Throwable) obj);
            }
        }).l(new c(deviceTimeParams)).m(new b());
    }

    public ze0.a setGeographicLocation(int i11, int i12) {
        return setDeviceInfo(new DeviceInfoParams(Integer.valueOf(i11), Integer.valueOf(i12))).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.h
            @Override // df0.a
            public final void run() throws Exception {
                this.f67203a.l3();
            }
        });
    }

    public ze0.a setNickname(String str) {
        this.mNicknameAvatarIsSetting.set(true);
        return ((ThingContext) this.mThingContext).getThingDevice() != null ? setDeviceInfoRemotely(new DeviceInfoParams(str, (String) null)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.i
            @Override // df0.a
            public final void run() throws Exception {
                this.f67217a.m3();
            }
        }) : setDeviceInfo(new DeviceInfoParams(str, (String) null)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.j
            @Override // df0.a
            public final void run() throws Exception {
                this.f67229a.n3();
            }
        });
    }

    public ze0.a setThingAutoUpdateInfo(final AutoUpdateBean autoUpdateBean) {
        return postRequest("set_auto_update_info", autoUpdateBean, Boolean.class).b0().x(new a(autoUpdateBean)).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.r0
            @Override // df0.a
            public final void run() throws Exception {
                this.f67342a.o3(autoUpdateBean);
            }
        });
    }

    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        qb0.a.d("AbstractSubThingRepo", "syncComponentInfoAndDeviceInfo: " + ((ThingContext) this.mThingContext).getDeviceId());
        return ze0.q.m1(multiplexingDeviceInfo().R0(jf0.a.c()), getComponentNegotiation().R0(jf0.a.c()), new df0.c() { // from class: com.tplink.libtapoiotapi.repository.child.a
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f67105a.p3((LocalIoTBaseDevice) obj, (List) obj2);
            }
        }).A0(1L, new df0.n() { // from class: com.tplink.libtapoiotapi.repository.child.l
            @Override // df0.n
            public final boolean test(Object obj) {
                return AbstractSubThingRepository.q3((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67408a.r3((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.h0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67204a.s3((Throwable) obj);
            }
        }).t0(Boolean.FALSE);
    }

    public ze0.a upgradeThingFirmware() {
        return postRequest("fw_download", Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67122a.v3((Throwable) obj);
            }
        });
    }

    public LiveData<BatteryDetectInfoResult> z1() {
        return this.f67057l;
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceShadow(final T t11, final boolean z11) {
        return setDeviceInfoLocally(t11).x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.h2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67206a.h3(t11, (Throwable) obj);
            }
        }).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67119a.i3(z11, t11, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67134a.j3(z11, (Throwable) obj);
            }
        });
    }
}
