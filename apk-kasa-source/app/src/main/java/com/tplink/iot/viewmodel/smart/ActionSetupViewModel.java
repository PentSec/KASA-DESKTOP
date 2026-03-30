package com.tplink.iot.viewmodel.smart;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.u0;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.PlaceCondition;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLocation;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.f;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.GeofencingRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import df0.g;
import df0.l;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import m00.c;
import s7.b;
import ze0.q;
import zp.a;

/* JADX INFO: loaded from: classes5.dex */
public class ActionSetupViewModel extends AndroidViewModel {
    private boolean A;
    private String B;
    private boolean H;

    @Nullable
    private String I;
    private boolean L;
    private boolean M;
    private MutableLiveData<SmartInfo> M1;
    private BaseALIoTDevice P;
    private Boolean Q;
    private SingleLiveEvent<Boolean> V1;
    private MutableLiveData<String> V2;
    private SmartInfo W;
    private SmartInfo X;
    private SmartInfo Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SmartRepository f62187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPIoTClientManager f62188b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f62189b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f62190b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CloudVideoRepository f62191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GroupRepository f62192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GeofencingRepository f62193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62195g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62196i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f62197i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private MediatorLiveData<List<BaseALIoTDevice>> f62198i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62199k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    public LiveData<Boolean> f62200m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public LiveData<String> f62201n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62202o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public MutableLiveData<Boolean> f62203o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62204p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f62205p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f62206p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private MediatorLiveData<List<GroupInfo>> f62207p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public LiveData<String> f62208p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public MediatorLiveData<Boolean> f62209p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f62210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f62211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f62212s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private BaseALIoTDevice f62213v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Place f62214v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private MutableLiveData<Integer> f62215v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public LiveData<String> f62216v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private GroupInfo f62217w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f62218x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private HashMap<String, Place> f62219x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private MutableLiveData<String> f62220x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Integer f62221y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f62222y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private MutableLiveData<Boolean> f62223y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Integer f62224z;

    public ActionSetupViewModel(@NonNull final Application application) {
        super(application);
        this.f62194f = 0;
        this.f62195g = 1;
        this.f62196i = false;
        this.f62199k = false;
        this.f62202o = 0;
        this.f62204p = 0;
        this.f62210q = false;
        this.f62211r = false;
        this.f62212s = (byte) 0;
        this.A = true;
        this.B = SmartRepository.G[0];
        this.H = false;
        this.I = null;
        this.L = false;
        this.M = false;
        this.Y = new SmartInfo();
        this.Z = true;
        this.f62205p0 = -1;
        this.f62189b1 = true;
        this.f62197i1 = true;
        this.f62206p1 = -1;
        this.f62219x1 = new LinkedHashMap();
        this.f62222y1 = false;
        this.M1 = new MutableLiveData<>();
        this.V1 = new SingleLiveEvent<>();
        this.f62190b2 = new SingleLiveEvent<>();
        this.f62198i2 = new MediatorLiveData<>();
        this.f62207p2 = new MediatorLiveData<>();
        this.f62215v2 = new MutableLiveData<>(1);
        this.f62220x2 = new MutableLiveData<>("");
        this.f62223y2 = new MutableLiveData<>();
        this.V2 = new MutableLiveData<>("");
        this.f62208p3 = Transformations.map(this.M1, new Function() { // from class: cz.h
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f74089a.q0((SmartInfo) obj);
            }
        });
        this.f62216v3 = Transformations.map(this.M1, new Function() { // from class: cz.i
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f74090a.o0((SmartInfo) obj);
            }
        });
        this.f62200m4 = Transformations.map(this.M1, new Function() { // from class: cz.j
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f74091a.n0((SmartInfo) obj));
            }
        });
        this.f62201n4 = Transformations.map(this.M1, new Function() { // from class: cz.k
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f74092a.m0((SmartInfo) obj);
            }
        });
        this.f62203o4 = new MutableLiveData<>();
        this.f62209p4 = new MediatorLiveData<>();
        a aVarG = u10.a.g();
        this.f62187a = (SmartRepository) b.a(aVarG, SmartRepository.class);
        this.f62188b = (TPIoTClientManager) b.a(aVarG, TPIoTClientManager.class);
        this.f62191c = (CloudVideoRepository) b.a(aVarG, CloudVideoRepository.class);
        this.f62192d = (GroupRepository) b.a(aVarG, GroupRepository.class);
        this.f62193e = (GeofencingRepository) b.a(aVarG, GeofencingRepository.class);
        this.f62198i2.addSource(this.f62188b.Q0(), new Observer() { // from class: cz.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74093a.c1((List) obj);
            }
        });
        this.f62207p2.addSource(this.f62192d.J(), new Observer() { // from class: cz.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74094a.d1((List) obj);
            }
        });
        this.f62209p4.addSource(this.f62193e.L(), new Observer() { // from class: cz.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74078a.e1(application, (Boolean) obj);
            }
        });
    }

    private boolean H() {
        qb0.a.d("ActionSetupViewModel", "checkIsTempHmdtSensorTriggerEffectiveInternal");
        SmartTrigger triggerSetting = this.Y.getTriggerSetting();
        boolean z11 = false;
        if (triggerSetting != null && triggerSetting.isManual()) {
            qb0.a.d("ActionSetupViewModel", "checkIsTempHmdtSensorTriggerEffectiveInternal is Shortcut");
            return false;
        }
        if (!this.Y.isEnabled()) {
            qb0.a.d("ActionSetupViewModel", "checkIsTempHmdtSensorTriggerEffectiveInternal Smart not enabled");
            return false;
        }
        List<SmartThingTrigger> things = triggerSetting != null ? triggerSetting.getThings() : null;
        if (things != null && !things.isEmpty()) {
            boolean zU = false;
            for (SmartThingTrigger smartThingTrigger : things) {
                if (SmartThingTriggerUtils.x(smartThingTrigger.getStateReported())) {
                    BaseALIoTDevice baseALIoTDeviceO = O(smartThingTrigger.getThingName());
                    if (baseALIoTDeviceO != null && rr.a.e(baseALIoTDeviceO) && baseALIoTDeviceO.isOnline()) {
                        Float fE0 = e0(baseALIoTDeviceO);
                        EnumTemperatureUnit enumTemperatureUnitF0 = f0(baseALIoTDeviceO);
                        qb0.a.d("ActionSetupViewModel", "checkIsTempHmdtSensorTriggerEffectiveInternal curTemp=" + fE0 + " curTempUnit=" + enumTemperatureUnitF0);
                        if (fE0 != null && enumTemperatureUnitF0 != null) {
                            zU = SmartThingTriggerUtils.y(smartThingTrigger, fE0.floatValue(), enumTemperatureUnitF0);
                        }
                    }
                } else if (SmartThingTriggerUtils.t(smartThingTrigger.getStateReported())) {
                    BaseALIoTDevice baseALIoTDeviceO2 = O(smartThingTrigger.getThingName());
                    if (baseALIoTDeviceO2 != null && rr.a.e(baseALIoTDeviceO2) && baseALIoTDeviceO2.isOnline()) {
                        Float fD0 = d0(baseALIoTDeviceO2);
                        qb0.a.d("ActionSetupViewModel", "checkIsTempHmdtSensorTriggerEffectiveInternal curHmdt=" + fD0);
                        if (fD0 != null) {
                            zU = SmartThingTriggerUtils.u(smartThingTrigger, fD0.floatValue());
                        }
                    }
                }
                if (zU) {
                    break;
                }
            }
            z11 = zU;
        }
        qb0.a.d("ActionSetupViewModel", "checkIsTempHmdtSensorTriggerEffectiveInternal isEffective=" + z11);
        return z11;
    }

    private boolean I(SmartInfo smartInfo) {
        boolean z11;
        SmartTrigger triggerSetting = smartInfo.getTriggerSetting();
        boolean z12 = true;
        if (triggerSetting == null) {
            return true;
        }
        if (triggerSetting.isManual()) {
            return false;
        }
        List<SmartScheduleSetting> schedules = triggerSetting.getSchedules();
        if (schedules != null) {
            Iterator<SmartScheduleSetting> it = schedules.iterator();
            while (it.hasNext()) {
                if (it.next().getMode() != 0) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        } else {
            z11 = false;
        }
        SmartPeriodSetting effectivePeriod = smartInfo.getEffectivePeriod();
        if (effectivePeriod == null) {
            return z11;
        }
        if (effectivePeriod.getStartType() == 0 && effectivePeriod.getEndType() == 0) {
            z12 = false;
        }
        return z12;
    }

    private void K0(boolean z11, SmartLocation smartLocation, boolean z12) {
        if (smartLocation == null) {
            smartLocation = new SmartLocation();
        }
        TimeZone timeZone = TimeZone.getDefault();
        smartLocation.setRegion(timeZone.getID());
        smartLocation.setTimeDiff(Integer.valueOf((timeZone.getRawOffset() / 1000) / 60));
        if (!z11 || this.A) {
            if (z11) {
                qb0.a.d("ActionSetupViewModel", "initAppLocationInfo needLatitudeInfo no appLocationInfo...");
                if (z12) {
                    M0(z12);
                    return;
                } else {
                    this.V1.postValue(Boolean.TRUE);
                    return;
                }
            }
            qb0.a.d("ActionSetupViewModel", "initAppLocationInfo no needLatitudeInfo");
            if (z12) {
                this.f62190b2.postValue(Boolean.FALSE);
                return;
            } else {
                this.V1.postValue(Boolean.FALSE);
                return;
            }
        }
        smartLocation.setLatitude(this.f62221y);
        smartLocation.setLongitude(this.f62224z);
        qb0.a.d("ActionSetupViewModel", "initAppLocationInfo has appLocationInfo, mLatitude = " + this.f62221y + "   mLongitude = " + this.f62224z);
        if (z12) {
            this.f62190b2.postValue(Boolean.FALSE);
        } else {
            this.V1.postValue(Boolean.FALSE);
        }
    }

    private void L0(int i11) {
        SmartPeriodSetting smartPeriodSetting = new SmartPeriodSetting();
        smartPeriodSetting.setPeriodType("ALL_DAY");
        smartPeriodSetting.setDaysOfWeek((byte) 127);
        if (this.Y.getId() == null) {
            SmartInfo smartInfo = new SmartInfo(this.f62187a.k0(), "", "avatarUrl", true, null, null);
            this.Y = smartInfo;
            smartInfo.setEffectivePeriod(smartPeriodSetting);
        }
        int i12 = this.f62195g;
        if (i12 == 1 || i12 == 2 || i11 < 0) {
            this.f62218x = this.Y.getName();
            return;
        }
        if (i12 == 3 || i12 == 4) {
            if (this.f62196i) {
                List<SmartTemplate> value = this.f62187a.L0().getValue();
                if (value == null || value.isEmpty() || i11 >= value.size()) {
                    return;
                } else {
                    this.Y = z0(value.get(i11));
                }
            } else {
                List<SmartInfo> value2 = this.f62187a.l0().getValue();
                if (value2 == null || value2.isEmpty() || i11 >= value2.size()) {
                    return;
                }
                SmartInfo smartInfo2 = value2.get(i11);
                if (!this.f62222y1) {
                    this.f62222y1 = true;
                    J1(smartInfo2);
                }
                SmartInfo smartInfo3 = new SmartInfo(smartInfo2.getId(), smartInfo2.getName(), smartInfo2.getAvatarUrl(), smartInfo2.isEnabled(), smartInfo2.getAppLocationInfo(), smartInfo2.getTriggerSetting(), smartInfo2.getActionSetting());
                this.Y = smartInfo3;
                smartInfo3.setLocalEdgeThingName(smartInfo2.getLocalEdgeThingName());
                SmartPeriodSetting effectivePeriod = smartInfo2.getEffectivePeriod();
                if (effectivePeriod != null) {
                    if ("ALL_DAY".equals(effectivePeriod.getPeriodType())) {
                        effectivePeriod.setDaysOfWeek((byte) 127);
                    }
                    this.Y.setEffectivePeriod(effectivePeriod);
                } else {
                    this.Y.setEffectivePeriod(smartPeriodSetting);
                }
            }
        }
        this.f62218x = this.Y.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Y0(PatrolModeRepository patrolModeRepository, Boolean bool) throws Exception {
        return Boolean.valueOf(patrolModeRepository.U());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Z0(Integer num) throws Exception {
        return Boolean.valueOf(H());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(boolean z11, DeviceLocationInfo deviceLocationInfo) throws Exception {
        if (deviceLocationInfo == null || !j.V(deviceLocationInfo.getLongitude(), deviceLocationInfo.getLatitude())) {
            this.A = true;
            if (z11) {
                this.f62190b2.postValue(Boolean.TRUE);
            }
            qb0.a.d("ActionSetupViewModel", "initLongitudeLatitude no Location or inVaild Location");
            return;
        }
        this.f62221y = deviceLocationInfo.getLatitude();
        this.f62224z = deviceLocationInfo.getLongitude();
        this.A = false;
        if (z11) {
            this.f62190b2.postValue(Boolean.FALSE);
        }
        qb0.a.d("ActionSetupViewModel", "initLongitudeLatitude vaild Location info, mLatitude = " + this.f62221y + "  mLongitude = " + this.f62224z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(Throwable th2) throws Exception {
        this.A = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1(List list) {
        this.f62198i2.postValue(list);
    }

    @Nullable
    private Float d0(BaseALIoTDevice baseALIoTDevice) {
        if ((baseALIoTDevice instanceof ALIoTDevice) && (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return Float.valueOf(((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()).getCurrentHumidity());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d1(List list) {
        this.f62207p2.postValue(list);
    }

    @Nullable
    private Float e0(BaseALIoTDevice baseALIoTDevice) {
        if ((baseALIoTDevice instanceof ALIoTDevice) && (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return Float.valueOf(((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()).getCurrentTemp());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(Application application, Boolean bool) {
        this.f62209p4.postValue(Boolean.valueOf(f.b(application) && bool.booleanValue()));
    }

    @Nullable
    private EnumTemperatureUnit f0(BaseALIoTDevice baseALIoTDevice) {
        if ((baseALIoTDevice instanceof ALIoTDevice) && (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return ((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()).getEnumTempUnit();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(SmartLocation smartLocation, boolean z11, boolean z12, ThingSetting thingSetting) throws Exception {
        if (thingSetting == null || thingSetting.getRegion() == null || thingSetting.getTimeDiff() == null || !j.V(thingSetting.getLongitude(), thingSetting.getLatitude())) {
            K0(z12, smartLocation, z11);
            return;
        }
        smartLocation.setRegion(thingSetting.getRegion());
        smartLocation.setTimeDiff(thingSetting.getTimeDiff());
        smartLocation.setLatitude(thingSetting.getLatitude());
        smartLocation.setLongitude(thingSetting.getLongitude());
        qb0.a.d("ActionSetupViewModel", "setLocationInfoIfNeed has thingSetting");
        if (z11) {
            this.f62190b2.postValue(Boolean.FALSE);
        } else {
            this.V1.postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g1(boolean z11, SmartLocation smartLocation, boolean z12, Throwable th2) throws Exception {
        K0(z11, smartLocation, z12);
    }

    private void i1(int i11) {
        SmartInfo smartInfo = this.Y;
        if (smartInfo.getActionSetting() == null) {
            return;
        }
        List<SmartReferAction> smarts = smartInfo.getActionSetting().getSmarts();
        if (smarts != null && !smarts.isEmpty()) {
            Iterator<SmartReferAction> it = smarts.iterator();
            while (it.hasNext()) {
                it.next().setDelaySeconds(i11);
            }
            smartInfo.getActionSetting().setSmarts(smarts);
        }
        List<SmartThingAction> things = smartInfo.getActionSetting().getThings();
        if (things != null && !things.isEmpty()) {
            Iterator<SmartThingAction> it2 = things.iterator();
            while (it2.hasNext()) {
                it2.next().setDelaySeconds(i11);
            }
            smartInfo.getActionSetting().setThings(things);
        }
        List<SmartGroupAction> groups = smartInfo.getActionSetting().getGroups();
        if (groups != null && !groups.isEmpty()) {
            Iterator<SmartGroupAction> it3 = groups.iterator();
            while (it3.hasNext()) {
                it3.next().setDelaySeconds(i11);
            }
            smartInfo.getActionSetting().setGroups(groups);
        }
        N1(smartInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m0(SmartInfo smartInfo) {
        if (smartInfo == null || smartInfo.getEffectivePeriod() == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(q0(smartInfo));
        if ("ALL_DAY".equals(smartInfo.getEffectivePeriod().getPeriodType())) {
            return sb2.toString();
        }
        sb2.append(", ");
        sb2.append(o0(smartInfo));
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n0(SmartInfo smartInfo) {
        if (smartInfo == null || smartInfo.getEffectivePeriod() == null) {
            return false;
        }
        return !"ALL_DAY".equals(smartInfo.getEffectivePeriod().getPeriodType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String o0(SmartInfo smartInfo) {
        if (smartInfo == null || smartInfo.getEffectivePeriod() == null) {
            return "";
        }
        SmartPeriodSetting effectivePeriod = smartInfo.getEffectivePeriod();
        return "ALL_DAY".equals(effectivePeriod.getPeriodType()) ? "" : u0.a(getApplication(), effectivePeriod.getDaysOfWeek());
    }

    private String p0(int i11, int i12) {
        if (i11 == 1) {
            if (i12 == 0) {
                return getApplication().getString(R.string.sunrise);
            }
            return getApplication().getString(R.string.sunrise) + SSLClient.WHITE_SPACE + y.q(getApplication(), i12);
        }
        if (i11 != 2) {
            return y.a(getApplication(), i12);
        }
        if (i12 == 0) {
            return getApplication().getString(R.string.sunset);
        }
        return getApplication().getString(R.string.sunset) + SSLClient.WHITE_SPACE + y.q(getApplication(), i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String q0(SmartInfo smartInfo) {
        if (smartInfo == null || smartInfo.getEffectivePeriod() == null) {
            return "";
        }
        SmartPeriodSetting effectivePeriod = smartInfo.getEffectivePeriod();
        if ("ALL_DAY".equals(effectivePeriod.getPeriodType())) {
            return getApplication().getString(R.string.common_always);
        }
        SmartTimeSetting customTime = effectivePeriod.getCustomTime();
        if (customTime == null) {
            customTime = new SmartTimeSetting();
        }
        return p0(effectivePeriod.getStartType(), customTime.getStartTime()) + "~" + p0(effectivePeriod.getEndType(), customTime.getEndTime());
    }

    private void q1(SmartInfo smartInfo) {
        if (smartInfo == null || smartInfo.getTriggerSetting() == null) {
            return;
        }
        if (!smartInfo.getTriggerSetting().isManual()) {
            smartInfo.setAvatarUrl(h.i(smartInfo));
            return;
        }
        this.B = smartInfo.getAvatarUrl();
        String[] strArr = SmartRepository.G;
        for (String str : strArr) {
            if (str.equals(this.B)) {
                smartInfo.setAvatarUrl(this.B);
                return;
            }
        }
        smartInfo.setAvatarUrl(strArr[0]);
    }

    public int A0() {
        return this.f62202o;
    }

    public void A1(boolean z11) {
        this.M = z11;
    }

    public int B0(SmartInfo smartInfo) {
        if (smartInfo.getActionSetting() == null) {
            return this.f62202o;
        }
        List<SmartReferAction> smarts = smartInfo.getActionSetting().getSmarts();
        if (smarts != null && !smarts.isEmpty()) {
            return smarts.get(0).getDelaySeconds();
        }
        List<SmartThingAction> things = smartInfo.getActionSetting().getThings();
        if (things != null && !things.isEmpty()) {
            return things.get(0).getDelaySeconds();
        }
        List<SmartGroupAction> groups = smartInfo.getActionSetting().getGroups();
        return (groups == null || groups.isEmpty()) ? this.f62202o : groups.get(0).getDelaySeconds();
    }

    public void B1(boolean z11) {
        this.H = z11;
    }

    public SmartInfo C(@NonNull SmartTemplate smartTemplate) {
        SmartInfo smartInfoZ0 = z0(smartTemplate);
        C1(smartInfoZ0, false);
        q1(smartInfoZ0);
        return smartInfoZ0;
    }

    public MutableLiveData<String> C0() {
        return this.f62220x2;
    }

    public void C1(SmartInfo smartInfo, final boolean z11) {
        SmartTrigger triggerSetting = smartInfo.getTriggerSetting();
        SmartThingAction smartThingAction = null;
        if (triggerSetting != null && triggerSetting.isManual()) {
            smartInfo.setEffectivePeriod(null);
            qb0.a.d("ActionSetupViewModel", "setLocationInfoIfNeed trigger isManual");
            if (z11) {
                this.f62190b2.postValue(Boolean.FALSE);
                return;
            } else {
                this.V1.postValue(Boolean.FALSE);
                return;
            }
        }
        SmartLocation appLocationInfo = smartInfo.getAppLocationInfo();
        if (appLocationInfo != null && appLocationInfo.getRegion() != null && h.u(appLocationInfo.getLongitude(), appLocationInfo.getLatitude())) {
            qb0.a.d("ActionSetupViewModel", "setLocationInfoIfNeed smartLocation has Latitude and Longitude");
            if (z11) {
                this.f62190b2.postValue(Boolean.FALSE);
                return;
            } else {
                this.V1.postValue(Boolean.FALSE);
                return;
            }
        }
        if (smartInfo.getActionSetting() != null) {
            if (smartInfo.getActionSetting().getThings() == null || smartInfo.getActionSetting().getThings().isEmpty()) {
                List<SmartReferAction> smarts = smartInfo.getActionSetting().getSmarts();
                if (smarts != null) {
                    Iterator<SmartReferAction> it = smarts.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        SmartInfo smartInfoQ = Q(it.next().getId());
                        if (smartInfoQ != null && smartInfoQ.getActionSetting().getThings() != null && !smartInfoQ.getActionSetting().getThings().isEmpty()) {
                            smartThingAction = smartInfoQ.getActionSetting().getThings().get(0);
                            break;
                        }
                    }
                }
            } else {
                smartThingAction = smartInfo.getActionSetting().getThings().get(0);
            }
        }
        final boolean zI = z11 ? true : I(smartInfo);
        final SmartLocation smartLocation = new SmartLocation();
        if (smartThingAction == null || TextUtils.isEmpty(smartThingAction.getThingName())) {
            K0(zI, smartLocation, z11);
        } else {
            this.f62187a.O0(smartThingAction.getThingName()).G(new g() { // from class: cz.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f74074a.f1(smartLocation, z11, zI, (ThingSetting) obj);
                }
            }).E(new g() { // from class: cz.e
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f74082a.g1(zI, smartLocation, z11, (Throwable) obj);
                }
            }).L0();
        }
        smartInfo.setAppLocationInfo(smartLocation);
    }

    public void D(boolean z11) {
        int i11 = this.f62204p;
        if (i11 <= 0) {
            i11 = 60;
        }
        if (!z11) {
            i11 = 0;
        }
        h1(i11, true);
    }

    public MutableLiveData<String> D0() {
        return this.V2;
    }

    public void D1(@Nullable BaseALIoTDevice baseALIoTDevice) {
        this.P = baseALIoTDevice;
    }

    public q<Boolean> E(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !baseALIoTDevice.isCamera()) {
            return q.h0(Boolean.FALSE);
        }
        final PatrolModeRepository patrolModeRepository = (PatrolModeRepository) d.e(baseALIoTDevice.getDeviceIdMD5(), PatrolModeRepository.class);
        return patrolModeRepository.P().t0(Boolean.TRUE).i0(new l() { // from class: cz.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return ActionSetupViewModel.Y0(patrolModeRepository, (Boolean) obj);
            }
        });
    }

    public int E0() {
        return this.f62206p1;
    }

    public void E1(Place place) {
        this.f62214v1 = place;
    }

    public boolean F() {
        if (this.Y.getActionSetting() != null && this.Y.getActionSetting().getSmarts() != null) {
            Iterator<SmartReferAction> it = this.Y.getActionSetting().getSmarts().iterator();
            while (it.hasNext()) {
                SmartInfo smartInfoQ = Q(it.next().getId());
                if (smartInfoQ != null && smartInfoQ.getTriggerSetting() != null && smartInfoQ.getTriggerSetting().isManual()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int F0() {
        return this.f62205p0;
    }

    public void F1(boolean z11) {
        this.f62211r = z11;
    }

    public q<Boolean> G() {
        return q.h0(1).R0(jf0.a.c()).o0(bf0.a.a()).i0(new l() { // from class: cz.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f74081a.Z0((Integer) obj);
            }
        });
    }

    public byte G0() {
        return this.f62212s;
    }

    public void G1(int i11) {
        this.f62206p1 = i11;
    }

    public boolean H0() {
        List<SmartInfo> value = this.f62187a.l0().getValue();
        if (value != null && !value.isEmpty()) {
            for (SmartInfo smartInfo : value) {
                if (smartInfo.getTriggerSetting() != null && !smartInfo.getTriggerSetting().isManual()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void H1(int i11) {
        this.f62205p0 = i11;
    }

    public boolean I0() {
        String id2 = this.Y.getId();
        SmartInfo smartInfo = this.Y;
        int size = (smartInfo == null || smartInfo.getTriggerSetting() == null) ? 0 : (this.Y.getTriggerSetting().getTerminals() != null ? this.Y.getTriggerSetting().getTerminals().size() : 0) + 0;
        for (SmartInfo smartInfo2 : this.f62187a.C0()) {
            if (smartInfo2.getId() == null || !smartInfo2.getId().equals(id2)) {
                if (smartInfo2.getTriggerSetting() != null) {
                    size += smartInfo2.getTriggerSetting().getTerminals() != null ? smartInfo2.getTriggerSetting().getTerminals().size() : 0;
                }
            }
        }
        return size >= 20;
    }

    public void I1(byte b11) {
        this.f62212s = b11;
    }

    public void J(SmartInfo smartInfo) {
        if (smartInfo == null) {
            return;
        }
        String name = smartInfo.getName();
        if (TextUtils.isEmpty(name) || name.length() <= 64) {
            return;
        }
        smartInfo.setName(name.substring(0, 64));
    }

    public boolean J0() {
        List<SmartInfo> value = this.f62187a.l0().getValue();
        if (value != null && !value.isEmpty()) {
            for (SmartInfo smartInfo : value) {
                if (smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().isManual()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void J1(SmartInfo smartInfo) {
        this.f62219x1.clear();
        if (smartInfo == null || smartInfo.getTriggerSetting() == null || smartInfo.getTriggerSetting().getTerminals() == null) {
            return;
        }
        Iterator<SmartTerminalTrigger> it = smartInfo.getTriggerSetting().getTerminals().iterator();
        while (it.hasNext()) {
            PlaceCondition placeCondition = it.next().getPlaceCondition();
            if (placeCondition != null) {
                Place place = new Place();
                place.setPlaceId(placeCondition.getPlaceId());
                f.c(placeCondition.getPlaceInfo(), place);
                this.f62219x1.put(place.getPlaceId(), place);
            }
        }
    }

    public void K() {
        this.f62193e.C();
    }

    @SuppressLint({"CheckResult"})
    public void K1() {
        String id2 = this.Y.getId();
        if (TextUtils.isEmpty(id2)) {
            return;
        }
        qb0.a.d("ActionSetupViewModel", "touchSmartInfoImmediately smartId: " + id2);
        this.f62187a.M1(id2).C();
    }

    public void L(SmartInfo smartInfo) {
        q1(smartInfo);
        J(smartInfo);
        r10.d.H0().k("new_smart_info", smartInfo.getId());
        this.f62187a.X(smartInfo).C();
    }

    public boolean L1(SmartInfo smartInfo) {
        if (smartInfo == null || smartInfo.getActionSetting() == null) {
            return false;
        }
        List<SmartThingAction> things = smartInfo.getActionSetting().getThings();
        List<SmartGroupAction> groups = smartInfo.getActionSetting().getGroups();
        List<SmartReferAction> smarts = smartInfo.getActionSetting().getSmarts();
        int size = things != null ? things.size() + 0 : 0;
        if (groups != null) {
            size += groups.size();
        }
        if (smarts != null) {
            size += smarts.size();
        }
        return size > 64;
    }

    public void M(SmartInfo smartInfo) {
        this.f62187a.a0(smartInfo.getId()).C();
    }

    public void M0(final boolean z11) {
        c.h().g(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME).G(new g() { // from class: cz.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74086a.a1(z11, (DeviceLocationInfo) obj);
            }
        }).E(new g() { // from class: cz.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74088a.b1((Throwable) obj);
            }
        }).L0();
    }

    public boolean M1() {
        List<SmartInfo> value = this.f62187a.l0().getValue();
        return value != null && value.size() >= 128;
    }

    public void N(SmartInfo smartInfo) {
        q1(smartInfo);
        J(smartInfo);
        if (this.f62196i) {
            r10.d.H0().k("new_smart_info", smartInfo.getId());
        }
        qb0.a.f("Smart", "editSmartInfo:" + smartInfo);
        this.f62187a.b0(smartInfo).C();
    }

    public boolean N0() {
        return this.Z;
    }

    public void N1(SmartInfo smartInfo) {
        this.Y = smartInfo;
        this.M1.postValue(smartInfo);
    }

    @Nullable
    public BaseALIoTDevice O(String str) {
        List<BaseALIoTDevice> value;
        if (TextUtils.isEmpty(str) || (value = this.f62188b.Q0().getValue()) == null) {
            return null;
        }
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (str.equals(baseALIoTDevice.getDeviceId())) {
                return baseALIoTDevice;
            }
        }
        return null;
    }

    public boolean O0() {
        return this.f62197i1;
    }

    @Nullable
    public GroupInfo P(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f62192d.H(str);
    }

    public boolean P0() {
        return this.L;
    }

    @Nullable
    public SmartInfo Q(String str) {
        return this.f62187a.h0(str);
    }

    public boolean Q0(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !baseALIoTDevice.isCamera()) {
            return false;
        }
        return ((PatrolModeRepository) d.e(baseALIoTDevice.getDeviceIdMD5(), PatrolModeRepository.class)).U();
    }

    public ThingInfo R(String str) {
        return this.f62187a.i0(str);
    }

    public boolean R0() {
        return this.f62210q;
    }

    public int S() {
        return this.f62195g;
    }

    public boolean S0() {
        return this.f62199k;
    }

    public MutableLiveData<Integer> T() {
        return this.f62215v2;
    }

    public boolean T0() {
        return this.f62196i;
    }

    public String U() {
        return this.f62218x;
    }

    public boolean U0() {
        return this.M;
    }

    public MediatorLiveData<List<GroupInfo>> V() {
        return this.f62207p2;
    }

    public boolean V0() {
        return yz.b.d(this.f62191c.A0().getValue(), u10.a.g().e().getAccountId());
    }

    public MutableLiveData<List<BaseALIoTDevice>> W() {
        return this.f62198i2;
    }

    public boolean W0() {
        return this.H;
    }

    public Boolean X() {
        return this.Q;
    }

    public boolean X0(@Nullable String str, @Nullable SmartThingAction smartThingAction, @Nullable String str2) {
        return this.f62187a.T0(str, smartThingAction, str2);
    }

    public SmartInfo Y() {
        return this.W;
    }

    public SmartInfo Z() {
        return this.Y;
    }

    public SmartInfo a0() {
        return this.X;
    }

    public MutableLiveData<List<ThingInfo>> b0() {
        return this.f62187a.u0();
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> c0() {
        return this.f62187a.v0();
    }

    public void g0() {
        L0(this.f62194f);
        N1(this.Y);
    }

    @Nullable
    public BaseALIoTDevice getBaseALIoTDevice() {
        return this.f62213v;
    }

    public String h0(int i11) {
        int i12 = i11 / 3600;
        int i13 = i11 % 3600;
        int i14 = i13 / 60;
        int i15 = i13 % 60;
        new Formatter();
        StringBuilder sb2 = new StringBuilder();
        if (i12 > 0) {
            sb2.append(i12 > 1 ? getApplication().getString(R.string.common_hours, Integer.valueOf(i12)) : getApplication().getString(R.string.common_hour, Integer.valueOf(i12)));
            sb2.append(SSLClient.WHITE_SPACE);
        }
        if (i14 > 0) {
            sb2.append(i14 > 1 ? getApplication().getString(R.string.time_minutes, Integer.valueOf(i14)) : getApplication().getString(R.string.time_minute, Integer.valueOf(i14)));
            sb2.append(SSLClient.WHITE_SPACE);
        }
        if (i15 > 0) {
            sb2.append(i15 > 1 ? getApplication().getString(R.string.time_seconds, Integer.valueOf(i15)) : getApplication().getString(R.string.time_second, Integer.valueOf(i15)));
            sb2.append(SSLClient.WHITE_SPACE);
        }
        return sb2.toString().trim();
    }

    public void h1(int i11, boolean z11) {
        this.f62202o = i11;
        if (i11 > 0) {
            this.f62204p = i11;
        }
        int i12 = this.f62195g;
        String string = (i12 == 1 || i12 == 3) ? i11 > 0 ? getApplication().getString(R.string.smart_action_tasks_delay_tips, h0(i11)) : getApplication().getString(R.string.smart_action_tasks_delay_none_tips) : i11 > 0 ? getApplication().getString(R.string.smart_trigger_tasks_delay_tips, h0(i11)) : getApplication().getString(R.string.smart_trigger_tasks_delay_none_tips);
        this.f62220x2.setValue(i0(i11));
        this.V2.setValue(string);
        this.f62223y2.setValue(Boolean.valueOf(i11 > 0));
        if (z11) {
            i1(i11);
        }
    }

    public String i0(int i11) {
        int i12 = i11 / 3600;
        int i13 = i11 % 3600;
        int i14 = i13 / 60;
        int i15 = i13 % 60;
        StringBuilder sb2 = new StringBuilder();
        if (i12 > 0) {
            Formatter formatter = new Formatter();
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i12);
            objArr[1] = getApplication().getString(i12 > 1 ? R.string.plug_time_unit_hrs : R.string.common_hr);
            sb2.append(formatter.format("%d %s ", objArr));
        }
        if (i14 > 0) {
            sb2.append(new Formatter().format("%d %s ", Integer.valueOf(i14), getApplication().getString(R.string.plug_time_unit_min)));
        }
        if (i15 > 0) {
            sb2.append(new Formatter().format("%d %s ", Integer.valueOf(i15), getApplication().getString(R.string.plug_time_unit_sec)));
        }
        return sb2.toString().trim();
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> j0() {
        return this.f62187a.x0();
    }

    public void j1(int i11) {
        this.f62195g = i11;
        this.f62215v2.setValue(Integer.valueOf(i11));
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> k0() {
        return this.f62187a.z0();
    }

    public void k1(int i11) {
        this.f62194f = i11;
    }

    @Nullable
    public String l0() {
        return this.I;
    }

    public void l1(String str) {
        this.f62218x = str;
    }

    public void m1(boolean z11) {
        this.f62189b1 = z11;
    }

    public void n1(boolean z11) {
        this.Z = z11;
    }

    public void o1(boolean z11) {
        this.f62197i1 = z11;
    }

    public void p1(boolean z11) {
        this.L = z11;
    }

    public MutableLiveData<Boolean> r0() {
        return this.f62209p4;
    }

    public void r1(BaseALIoTDevice baseALIoTDevice) {
        this.f62213v = baseALIoTDevice;
    }

    @Nullable
    public GroupInfo s0() {
        return this.f62217w;
    }

    public void s1(SmartInfo smartInfo) {
        this.Q = null;
        this.W = smartInfo;
    }

    public MutableLiveData<Boolean> t0() {
        return this.f62223y2;
    }

    public void t1(SmartInfo smartInfo, boolean z11) {
        this.Q = Boolean.valueOf(z11);
        this.W = smartInfo;
    }

    public SingleLiveEvent<Boolean> u0() {
        return this.V1;
    }

    public void u1(SmartInfo smartInfo) {
        this.X = smartInfo;
    }

    public SingleLiveEvent<Boolean> v0() {
        return this.f62190b2;
    }

    public void v1(boolean z11) {
        this.f62210q = z11;
    }

    @Nullable
    public BaseALIoTDevice w0() {
        return this.P;
    }

    public void w1(@Nullable String str) {
        this.I = str;
    }

    public Place x0() {
        return this.f62214v1;
    }

    public void x1(boolean z11) {
        this.f62199k = z11;
    }

    public MutableLiveData<SmartInfo> y0() {
        return this.M1;
    }

    public void y1(boolean z11) {
        this.f62196i = z11;
    }

    public SmartInfo z0(@NonNull SmartTemplate smartTemplate) {
        String name = smartTemplate.getName();
        if (!TextUtils.isEmpty(name) && name.length() > 64) {
            name = name.substring(0, 64);
        }
        SmartInfo smartInfo = new SmartInfo(this.f62187a.k0(), name, smartTemplate.getAvatarUrl(), true, com.tplink.iot.view.smart.utils.c.b(smartTemplate.getTriggerSetting()), null);
        if (smartInfo.getTriggerSetting() != null && !smartInfo.getTriggerSetting().isManual()) {
            SmartPeriodSetting smartPeriodSetting = new SmartPeriodSetting();
            smartPeriodSetting.setPeriodType("ALL_DAY");
            smartPeriodSetting.setDaysOfWeek((byte) 127);
            if (smartInfo.getEffectivePeriod() == null) {
                smartInfo.setEffectivePeriod(smartPeriodSetting);
            }
        }
        ArrayList arrayList = new ArrayList();
        SmartAction smartActionA = com.tplink.iot.view.smart.utils.c.a(smartTemplate.getActionSetting());
        List<SmartThingAction> things = smartActionA != null ? smartActionA.getThings() : new ArrayList<>();
        List<ThingInfo> value = b0().getValue();
        if (value != null && !value.isEmpty() && things != null && !things.isEmpty()) {
            int i11 = 0;
            for (SmartThingAction smartThingAction : things) {
                for (ThingInfo thingInfo : value) {
                    if (i11 <= 64 && com.tplink.iot.view.smart.utils.c.f(smartThingAction.getCategory(), thingInfo) && X0(thingInfo.getThingModelId(), smartThingAction, thingInfo.getThingName())) {
                        SmartThingAction smartThingAction2 = new SmartThingAction(thingInfo.getThingName(), smartThingAction.getStateDesired(), smartThingAction.getDelaySeconds());
                        smartThingAction2.setService(smartThingAction.getService());
                        smartThingAction2.setFutureAction(smartThingAction.getFutureAction());
                        smartThingAction2.setCategory(thingInfo.getCategory());
                        smartThingAction2.setNickname(thingInfo.getNickname());
                        smartThingAction2.setAvatarUrl(thingInfo.getAvatarUrl());
                        smartThingAction2.setSubThing(thingInfo.isSubThing());
                        smartThingAction2.setDeviceType(thingInfo.getDeviceType());
                        smartThingAction2.setModel(thingInfo.getModel());
                        smartThingAction2.setHwVer(thingInfo.getHwVer());
                        arrayList.add(smartThingAction2);
                        i11++;
                    }
                }
            }
        }
        SmartAction smartAction = new SmartAction();
        if (smartTemplate.getActionSetting() != null) {
            smartAction.setSmarts(smartTemplate.getActionSetting().getSmarts());
        }
        smartAction.setThings(arrayList);
        smartInfo.setActionSetting(smartAction);
        return smartInfo;
    }

    public void z1(GroupInfo groupInfo) {
        this.f62217w = groupInfo;
    }
}
