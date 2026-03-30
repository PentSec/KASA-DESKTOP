package com.tplink.libtapoiotapi.repository.parent;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.work.PeriodicWorkRequest;
import com.tplink.iot.cloud.bean.common.IoTRequestBody;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.plug.params.EnergyPowerDataParams;
import com.tplink.libtapoiotnetwork.bean.plug.params.PlugDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.plug.result.PlugDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatusV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.CurrentPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.MaxPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import com.tplink.libtpnetwork.enumerate.EnumPlugBillType;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class PlugRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<EnergyUsageResult> f67536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<CurrentPowerResult> f67537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<ElectricityPriceConfig> f67538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IoTComponentProxyRepository f67539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, MutableLiveData<EnergyPowerDataResult>> f67540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableLiveData<MaxPowerResult> f67541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<PowerProtectionConfig> f67542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MediatorLiveData<List<BaseALIoTDevice>> f67543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f67544i;

    class a implements Observer<List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f67545a;

        a(ThingContext thingContext) {
            this.f67545a = thingContext;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<BaseALIoTDevice> list) {
            ArrayList arrayList = new ArrayList();
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.isPlug() && !baseALIoTDevice.getDeviceId().equals(this.f67545a.getDeviceId()) && !baseALIoTDevice.isUserRoleTypeDevice() && baseALIoTDevice.getLocalIoTDevice() != null && (baseALIoTDevice.getLocalIoTDevice() instanceof LocalIoTBaseDevice) && ((LocalIoTBaseDevice) baseALIoTDevice.getLocalIoTDevice()).getComponentVersion(EnumIoTComponent.ENERGY_MONITORING) >= 2) {
                    arrayList.add(baseALIoTDevice);
                }
            }
            PlugRepository.this.f67543h.postValue(arrayList);
        }
    }

    class b implements Function<LocalIoTBaseDevice, IoTPlugDevice> {
        b() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTPlugDevice apply(LocalIoTBaseDevice localIoTBaseDevice) {
            if (localIoTBaseDevice instanceof IoTPlugDevice) {
                return (IoTPlugDevice) localIoTBaseDevice;
            }
            return null;
        }
    }

    class c implements df0.c<List<Integer>, List<Integer>, List<Integer>> {
        c() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Integer> apply(List<Integer> list, List<Integer> list2) throws Exception {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            arrayList.addAll(list2);
            return arrayList;
        }
    }

    class d implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ElectricityPriceConfig f67549a;

        d(ElectricityPriceConfig electricityPriceConfig) {
            this.f67549a = electricityPriceConfig;
        }

        @Override // df0.a
        public void run() throws Exception {
            PlugRepository.this.f67538c.postValue(this.f67549a);
        }
    }

    public PlugRepository(ThingContext thingContext) {
        super(thingContext, IoTPlugDevice.class, PlugDeviceRunningInfoResult.class);
        this.f67536a = new MutableLiveData<>();
        this.f67537b = new MutableLiveData<>();
        this.f67538c = new MutableLiveData<>();
        this.f67540e = new HashMap<>();
        this.f67541f = new MutableLiveData<>();
        this.f67542g = new MutableLiveData<>();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.f67543h = mediatorLiveData;
        this.f67544i = "";
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTPlugDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTPlugDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTPlugDevice) ioTDevice.getLocalIoTDevice());
        }
        this.f67539d = d30.b.d(thingContext);
        mediatorLiveData.addSource(this.mClientManager.Q0(), new a(thingContext));
        N2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean A3(com.google.gson.h hVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t B3(PowerProtectionConfig powerProtectionConfig, Throwable th2) throws Exception {
        return tryRemote(th2) ? updateThingFeature(EnumFeatureType.PROTECTION_POWER.getName(), powerProtectionConfig).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.v7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.A3((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    private ze0.q<List<Integer>> C2(boolean z11, final EnergyPowerDataParams energyPowerDataParams) {
        final ArrayList arrayList = new ArrayList();
        return postRequest(z11 ? "get_energy_data" : "get_power_data", energyPowerDataParams, EnergyPowerDataResult.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.f7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.i3(arrayList, energyPowerDataParams, (EnergyPowerDataResult) obj);
            }
        }).B0(new com.tplink.libtapocameraapi.repo.u4());
    }

    private EnergyUsageResult.PowerDataBeanV1 C3() {
        return (EnergyUsageResult.PowerDataBeanV1) yb0.a.b(ac0.a.h(u10.a.g().e().getCloudUserName()), EnergyUsageResult.PowerDataBeanV1.PLUG_POWER_DATA_V1_KEY, ((ThingContext) this.mThingContext).getDeviceIdMD5(), EnergyUsageResult.PowerDataBeanV1.class);
    }

    private void D3(EnergyPowerDataResult energyPowerDataResult) {
        EnergyUsageResult.PowerDataBeanV1 powerDataBeanV1C3 = C3();
        long timeInMillis = powerDataBeanV1C3.getTimeInMillis();
        if (energyPowerDataResult.getStartTimestamp() > timeInMillis) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMillis);
        int i11 = 0;
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (energyPowerDataResult.getInterval() == 5) {
            calendar.set(12, (calendar.get(12) / 5) * 5);
            int timeInMillis2 = (int) ((calendar.getTimeInMillis() - (energyPowerDataResult.getStartTimestamp() * 1000)) / PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS);
            int size = powerDataBeanV1C3.getPast24h().size();
            while (i11 < timeInMillis2) {
                energyPowerDataResult.getData().set(i11, powerDataBeanV1C3.getPast24h().get((size + i11) - timeInMillis2));
                i11++;
            }
            return;
        }
        if (energyPowerDataResult.getInterval() == 60) {
            calendar.set(12, 0);
            int timeInMillis3 = (int) ((calendar.getTimeInMillis() - (energyPowerDataResult.getStartTimestamp() * 1000)) / 3600000);
            int size2 = powerDataBeanV1C3.getPast7d().size();
            while (i11 < timeInMillis3) {
                energyPowerDataResult.getData().set(i11, powerDataBeanV1C3.getPast7d().get((size2 + i11) - timeInMillis3));
                i11++;
            }
        }
    }

    private void F3(EnergyUsageResult energyUsageResult) {
        yb0.a.j(ac0.a.h(u10.a.g().e().getCloudUserName()), new EnergyUsageResult.PowerDataBeanV1(l2(energyUsageResult.getPast24h(), energyUsageResult.getLocalTimeInMS()), m2(energyUsageResult.getPast7d(), energyUsageResult.getLocalTimeInMS()), energyUsageResult.getLocalTimeInMS()), EnergyUsageResult.PowerDataBeanV1.PLUG_POWER_DATA_V1_KEY, ((ThingContext) this.mThingContext).getDeviceIdMD5());
    }

    private ze0.q<List<Integer>> M2(final EnergyPowerDataParams energyPowerDataParams) {
        final long startTimestamp = energyPowerDataParams.getStartTimestamp();
        final long endTimestamp = energyPowerDataParams.getEndTimestamp();
        return C2(true, energyPowerDataParams).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.l7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67763a.w3(energyPowerDataParams, startTimestamp, endTimestamp, (Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    private void N2() {
        this.f67540e.put("day_energy", new MutableLiveData<>());
        this.f67540e.put("month_energy", new MutableLiveData<>());
        this.f67540e.put("year_energy", new MutableLiveData<>());
        this.f67540e.put("day_power", new MutableLiveData<>());
        this.f67540e.put("week_power", new MutableLiveData<>());
    }

    private boolean O2() {
        return ((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().isSupportIoTComponent(EnumIoTComponent.AUTO_OFF);
    }

    private boolean P2() {
        return com.tplink.libtapoiotapi.iotcomponent.autooff.b.d((ThingContext) this.mThingContext);
    }

    private boolean Q2() {
        return (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().getComponentVersion(EnumIoTComponent.ENERGY_MONITORING) < 2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(LocalIoTBaseDevice localIoTBaseDevice, io.reactivex.disposables.b bVar) throws Exception {
        if (localIoTBaseDevice instanceof IoTPlugDevice) {
            ((IoTPlugDevice) localIoTBaseDevice).setAutoOffStatus("off");
            this.mDeviceInfoLiveData.postValue(localIoTBaseDevice);
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(LocalIoTBaseDevice localIoTBaseDevice, String str, int i11, int i12, Throwable th2) throws Exception {
        if (localIoTBaseDevice instanceof IoTPlugDevice) {
            IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) localIoTBaseDevice;
            ioTPlugDevice.setAutoOffStatus(str);
            ioTPlugDevice.setAutoOffEndTime(i11);
            ioTPlugDevice.setAutoOffRemainTime(i12);
            this.mDeviceInfoLiveData.postValue(localIoTBaseDevice);
            this.mClientManager.b3();
        }
        getDeviceRunningInfo().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T2() throws Exception {
        if (isHttpTMPAvailable()) {
            getDeviceRunningInfo().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean U2(ThingServiceExecResult thingServiceExecResult) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t V2(Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.q.L(th2);
        }
        return this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("clearEnergyData", new com.google.gson.j())).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.z7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.U2((ThingServiceExecResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2() throws Exception {
        this.f67536a.postValue(null);
        Iterator<MutableLiveData<EnergyPowerDataResult>> it = this.f67540e.values().iterator();
        while (it.hasNext()) {
            it.next().postValue(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(AutoOffStatusV2 autoOffStatusV2) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice instanceof IoTPlugDevice) {
            qb0.a.d("PlugRepository", "getAutoOffRemainTimeFromCloud update remain time: " + autoOffStatusV2.getAutoOffRemainTime());
            ((IoTPlugDevice) localIoTDevice).setAutoOffRemainTime(autoOffStatusV2.getAutoOffRemainTime());
            this.mDeviceInfoLiveData.postValue(localIoTDevice);
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CurrentPowerResult Y2(com.google.gson.h hVar) throws Exception {
        return (CurrentPowerResult) xc0.b.a(hVar, CurrentPowerResult.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Z2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.CURRENT_POWER.getName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.y7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.Y2((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a3(CurrentPowerResult currentPowerResult) throws Exception {
        this.f67537b.postValue(currentPowerResult);
        if (currentPowerResult != null) {
            ((IoTPlugDevice) ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice()).setCurrentPower(currentPowerResult.getCurrentPower());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        t2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        t2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ElectricityPriceConfig d3(com.google.gson.h hVar) throws Exception {
        return (ElectricityPriceConfig) xc0.b.a(hVar, ElectricityPriceConfig.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t e3(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.ELECTRICITY_PRICE_CONFIG.getName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.j7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.d3((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(ElectricityPriceConfig electricityPriceConfig) throws Exception {
        this.f67538c.postValue(electricityPriceConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t g3(EnergyPowerDataParams energyPowerDataParams, long j11, long j12, boolean z11, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.q.L(th2);
        }
        energyPowerDataParams.setStartTimestamp(j11);
        energyPowerDataParams.setEndTimestamp(j12);
        return D2(z11, energyPowerDataParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(EnergyPowerDataParams energyPowerDataParams, boolean z11, long j11, long j12, List list) throws Exception {
        int interval = energyPowerDataParams.getInterval();
        String str = z11 ? interval == 60 ? "day_energy" : interval == 1440 ? "month_energy" : "year_energy" : interval == 5 ? "day_power" : "week_power";
        EnergyPowerDataResult energyPowerDataResult = new EnergyPowerDataResult(j11, j12, interval, list);
        MutableLiveData<EnergyPowerDataResult> mutableLiveData = this.f67540e.get(str);
        if (mutableLiveData == null) {
            mutableLiveData = new MutableLiveData<>();
        }
        if (!z11 && C3() != null) {
            D3(energyPowerDataResult);
        }
        mutableLiveData.postValue(energyPowerDataResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List i3(List list, EnergyPowerDataParams energyPowerDataParams, EnergyPowerDataResult energyPowerDataResult) throws Exception {
        list.addAll(energyPowerDataResult.getData());
        if (energyPowerDataResult.getEndTimestamp() == energyPowerDataParams.getEndTimestamp()) {
            return list;
        }
        energyPowerDataParams.setStartTimestamp(energyPowerDataResult.getEndTimestamp());
        throw g80.u.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List j3(boolean z11, List list, EnergyPowerDataParams energyPowerDataParams, IoTRequestBody ioTRequestBody, com.google.gson.h hVar) throws Exception {
        EnergyPowerDataResult energyPowerDataResult = (EnergyPowerDataResult) xc0.b.a(hVar.f().s(z11 ? "energy_data" : "power_data"), EnergyPowerDataResult.class);
        list.addAll(energyPowerDataResult.getData());
        if (energyPowerDataResult.getEndTimestamp() == energyPowerDataParams.getEndTimestamp()) {
            return list;
        }
        energyPowerDataParams.setStartTimestamp(energyPowerDataResult.getEndTimestamp());
        ioTRequestBody.setParams(xc0.b.j(energyPowerDataParams));
        throw g80.u.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ EnergyUsageResult k3(com.google.gson.h hVar) throws Exception {
        return (EnergyUsageResult) xc0.b.a(hVar.f().s("energy_usage"), EnergyUsageResult.class);
    }

    private List<Integer> l2(List<Integer> list, long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        int i11 = (calendar.get(12) / 5) + 1;
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < 12 - i11; i12++) {
            arrayList.add(-1);
        }
        for (int i13 = 0; i13 < list.size() - 1; i13++) {
            for (int i14 = 0; i14 < 12; i14++) {
                arrayList.add(list.get(i13));
            }
        }
        for (int i15 = 0; i15 < i11; i15++) {
            arrayList.add(list.get(list.size() - 1));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t l3(ThingUsage thingUsage) throws Exception {
        return thingUsage.getEnergyUsage() == null ? ze0.q.L(new Throwable("EnergyUsage is null.")) : ze0.q.h0(new EnergyUsageResult(thingUsage.getEnergyUsage()));
    }

    private List<Integer> m2(List<List<Integer>> list, long j11) {
        TimeZone timeZone;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.addAll(list.get(i11));
        }
        String deviceRegion = ((ThingContext) this.mThingContext).getIoTDevice() != null ? ((ThingContext) this.mThingContext).getIoTDevice().getDeviceRegion() : "";
        if (TextUtils.isEmpty(deviceRegion)) {
            timeZone = TimeZone.getDefault();
        } else {
            try {
                timeZone = TimeZone.getTimeZone(deviceRegion);
            } catch (Exception unused) {
                timeZone = TimeZone.getDefault();
            }
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j11);
        int i12 = 23 - calendar.get(11);
        for (int i13 = 0; i13 < i12; i13++) {
            arrayList.add(0, -1);
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t m3(boolean z11, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.q.L(th2);
        }
        if (!z11) {
            return this.mThingCloudRepository.G0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.i7
                @Override // df0.l
                public final Object apply(Object obj) {
                    return PlugRepository.l3((ThingUsage) obj);
                }
            });
        }
        return this.mThingCloudRepository.H0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), new IoTRequestBody("get_energy_usage", null)).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.g7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.k3((com.google.gson.h) obj);
            }
        });
    }

    private void n2() {
        Integer numS2;
        com.tplink.libtapoiotapi.iotcomponent.autooff.a aVarQ2 = q2();
        if (!(aVarQ2.getMAutoOffConfig() != null && aVarQ2.getMAutoOffConfig().getEnable()) || (numS2 = s2()) == null) {
            return;
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() + (((long) numS2.intValue()) * 60000)) / 1000);
        int iIntValue = numS2.intValue() * 60;
        LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
        if (value instanceof IoTPlugDevice) {
            IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) value;
            ioTPlugDevice.setAutoOffStatus("on");
            ioTPlugDevice.setAutoOffEndTime(iCurrentTimeMillis);
            ioTPlugDevice.setAutoOffRemainTime(iIntValue);
            this.mDeviceInfoLiveData.postValue(value);
            this.mClientManager.b3();
        }
    }

    private void o2() {
        com.tplink.libtapoiotapi.iotcomponent.autooff.a aVarQ2 = q2();
        if (aVarQ2.getMAutoOffConfig() != null && aVarQ2.getMAutoOffConfig().getEnable()) {
            LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
            if (value instanceof IoTPlugDevice) {
                ((IoTPlugDevice) value).setAutoOffStatus("off");
                this.mDeviceInfoLiveData.postValue(value);
                this.mClientManager.b3();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o3(boolean z11, EnergyUsageResult energyUsageResult) throws Exception {
        if (!z11) {
            F3(energyUsageResult);
        }
        this.f67536a.postValue(energyUsageResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MaxPowerResult p3(com.google.gson.h hVar) throws Exception {
        return (MaxPowerResult) xc0.b.a(hVar, MaxPowerResult.class);
    }

    @NonNull
    private com.tplink.libtapoiotapi.iotcomponent.autooff.a q2() {
        return this.f67539d.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t q3(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.MAX_POWER.getName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.d7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.p3((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r3(MaxPowerResult maxPowerResult) throws Exception {
        if (maxPowerResult != null) {
            ((IoTPlugDevice) ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice()).setMaxPower(maxPowerResult.getMaxPower());
        }
        this.f67541f.postValue(maxPowerResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PowerProtectionConfig s3(com.google.gson.h hVar) throws Exception {
        return (PowerProtectionConfig) xc0.b.a(hVar, PowerProtectionConfig.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void t2() {
        /*
            r4 = this;
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            java.lang.String r1 = "PlugRepository"
            if (r0 == 0) goto L22
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            com.tplink.libtapoiotnetwork.common.ALIoTDevice r0 = (com.tplink.libtapoiotnetwork.common.ALIoTDevice) r0
            com.tplink.libbasenetwork.bean.TPDiscoverDevice r0 = r0.getTDPDevice()
            if (r0 == 0) goto L22
            java.lang.String r0 = "getAutoOffRemainTimeFromCloud local passs."
            qb0.a.d(r1, r0)
            return
        L22:
            boolean r0 = r4.P2()
            if (r0 == 0) goto L9a
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            if (r0 == 0) goto L4f
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            com.tplink.libtapoiotnetwork.common.ALIoTDevice r0 = (com.tplink.libtapoiotnetwork.common.ALIoTDevice) r0
            com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice r0 = r0.getLocalIoTDevice()
            boolean r2 = r0 instanceof com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice
            if (r2 == 0) goto L4f
            com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice r0 = (com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice) r0
            java.lang.String r0 = r0.getAutoOffStatus()
            boolean r0 = com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatus.isOn(r0)
            goto L50
        L4f:
            r0 = 0
        L50:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getAutoOffRemainTimeFromCloud isAutoOffStatusOn: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            qb0.a.d(r1, r2)
            if (r0 == 0) goto L9a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "getAutoOffRemainTimeFromCloud component proxy: "
            r0.append(r2)
            com.tplink.libtapoiotapi.iotcomponent.autooff.a r2 = r4.q2()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            qb0.a.d(r1, r0)
            com.tplink.libtapoiotapi.iotcomponent.autooff.a r0 = r4.q2()
            ze0.q r0 = r0.r()
            ze0.w r1 = jf0.a.c()
            ze0.q r0 = r0.R0(r1)
            com.tplink.libtapoiotapi.repository.parent.e7 r1 = new com.tplink.libtapoiotapi.repository.parent.e7
            r1.<init>()
            ze0.q r0 = r0.G(r1)
            r0.L0()
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.parent.PlugRepository.t2():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t t3(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.PROTECTION_POWER.getName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.c7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.s3((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3(PowerProtectionConfig powerProtectionConfig) throws Exception {
        this.f67542g.postValue(powerProtectionConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(EnergyPowerDataParams energyPowerDataParams, EnergyPowerDataParams energyPowerDataParams2, List list) throws Exception {
        EnergyPowerDataResult energyPowerDataResult = new EnergyPowerDataResult(energyPowerDataParams.getStartTimestamp(), energyPowerDataParams2.getEndTimestamp(), 43200, list);
        MutableLiveData<EnergyPowerDataResult> mutableLiveData = this.f67540e.get("year_energy");
        if (mutableLiveData == null) {
            mutableLiveData = new MutableLiveData<>();
        }
        mutableLiveData.postValue(energyPowerDataResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t w3(EnergyPowerDataParams energyPowerDataParams, long j11, long j12, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.q.L(th2);
        }
        energyPowerDataParams.setStartTimestamp(j11);
        energyPowerDataParams.setEndTimestamp(j12);
        return D2(true, energyPowerDataParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(boolean z11) throws Exception {
        if (!z11) {
            if (O2()) {
                o2();
            }
        } else if (O2() && isHttpTMPAvailable()) {
            n2();
            getDeviceRunningInfo().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean y3(com.google.gson.h hVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t z3(ElectricityPriceConfig electricityPriceConfig, Throwable th2) throws Exception {
        return tryRemote(th2) ? updateThingFeature(EnumFeatureType.ELECTRICITY_PRICE_CONFIG.getName(), electricityPriceConfig).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.q7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.y3((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    public ze0.a A2(final boolean z11, final EnergyPowerDataParams energyPowerDataParams) {
        final long startTimestamp = energyPowerDataParams.getStartTimestamp();
        final long endTimestamp = energyPowerDataParams.getEndTimestamp();
        return C2(z11, energyPowerDataParams).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.g8
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67696a.g3(energyPowerDataParams, startTimestamp, endTimestamp, z11, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.x6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67918a.h3(energyPowerDataParams, z11, startTimestamp, endTimestamp, (List) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).b0();
    }

    public MutableLiveData<EnergyPowerDataResult> B2(String str) {
        return this.f67540e.get(str);
    }

    public ze0.q<List<Integer>> D2(final boolean z11, final EnergyPowerDataParams energyPowerDataParams) {
        final ArrayList arrayList = new ArrayList();
        final IoTRequestBody ioTRequestBody = new IoTRequestBody(z11 ? "get_energy_data" : "get_power_data", xc0.b.j(energyPowerDataParams));
        return this.mThingCloudRepository.H0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ioTRequestBody).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.k7
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlugRepository.j3(z11, arrayList, energyPowerDataParams, ioTRequestBody, (com.google.gson.h) obj);
            }
        }).B0(new com.tplink.libtapocameraapi.repo.u4());
    }

    public ze0.q<EnergyUsageResult> E2(final boolean z11) {
        return postRequest("get_energy_usage", null, EnergyUsageResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.c8
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67638a.m3(z11, (Throwable) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.d8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PlugRepository.n3((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.e8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67667a.o3(z11, (EnergyUsageResult) obj);
            }
        });
    }

    public void E3() {
        IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (ioTPlugDevice == null) {
            return;
        }
        ioTPlugDevice.setPowerProtectionStatus(EnumPowerProtectionStatus.NORMAL.getValue());
        this.mDeviceInfoLiveData.postValue(ioTPlugDevice);
    }

    public LiveData<EnergyUsageResult> F2() {
        return this.f67536a;
    }

    public ze0.q<MaxPowerResult> G2() {
        return postRequest("get_max_power", null, MaxPowerResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.w6
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67909a.q3((Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.h7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67714a.r3((MaxPowerResult) obj);
            }
        });
    }

    public ze0.a G3(DefaultStatesBean defaultStatesBean) {
        return setDeviceInfo(new PlugDeviceInfoParams(defaultStatesBean));
    }

    public MutableLiveData<MaxPowerResult> H2() {
        return this.f67541f;
    }

    public ze0.a H3(final boolean z11) {
        return setDeviceShadow(new PlugDeviceInfoParams(Boolean.valueOf(z11))).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.s7
            @Override // df0.a
            public final void run() throws Exception {
                this.f67858a.x3(z11);
            }
        });
    }

    public ze0.q<PowerProtectionConfig> I2() {
        return postRequest("get_protection_power", null, PowerProtectionConfig.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.a7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67610a.t3((Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.b7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67622a.u3((PowerProtectionConfig) obj);
            }
        });
    }

    public ze0.a I3(String str) {
        return setDeviceInfo(new PlugDeviceInfoParams(str));
    }

    public MutableLiveData<PowerProtectionConfig> J2() {
        return this.f67542g;
    }

    public ze0.a J3(final ElectricityPriceConfig electricityPriceConfig) {
        if (TextUtils.equals(electricityPriceConfig.getType(), EnumPlugBillType.CONSTANT.getType())) {
            electricityPriceConfig.setTimeOfUseConfig(null);
        } else {
            electricityPriceConfig.setConstantPrice(null);
        }
        return postRequest("set_electricity_price_config", electricityPriceConfig, Boolean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.p7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67821a.z3(electricityPriceConfig, (Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).B(new d(electricityPriceConfig)).b0();
    }

    public MediatorLiveData<List<BaseALIoTDevice>> K2() {
        return this.f67543h;
    }

    public ze0.a K3(final PowerProtectionConfig powerProtectionConfig) {
        return postRequest("set_protection_power", powerProtectionConfig, Boolean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.u7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67882a.B3(powerProtectionConfig, (Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).b0();
    }

    public ze0.a L2(final EnergyPowerDataParams energyPowerDataParams, final EnergyPowerDataParams energyPowerDataParams2) {
        return ze0.q.m1(M2(energyPowerDataParams), M2(energyPowerDataParams2), new c()).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.b8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67623a.v3(energyPowerDataParams, energyPowerDataParams2, (List) obj);
            }
        }).b0();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected void getDeviceFeatureForHomeIfNeeded() {
        if (Q2()) {
            y2().L0();
        }
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends LocalIoTBaseDevice> ze0.q<T> getDeviceInfo(Class<T> cls) {
        return super.getDeviceInfo(cls).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.f8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67683a.b3((LocalIoTBaseDevice) obj);
            }
        });
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends DeviceRunningInfoResult> ze0.q<T> getDeviceRunningInfo(Class<T> cls, boolean z11, boolean z12) {
        return super.getDeviceRunningInfo(cls, z11, z12).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.a8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67611a.c3((DeviceRunningInfoResult) obj);
            }
        });
    }

    public ze0.a j2() {
        final int i11;
        final int autoOffRemainTime;
        final String str;
        final LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
        if (value instanceof IoTPlugDevice) {
            IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) value;
            String autoOffStatus = ioTPlugDevice.getAutoOffStatus();
            int autoOffEndTime = ioTPlugDevice.getAutoOffEndTime();
            autoOffRemainTime = ioTPlugDevice.getAutoOffRemainTime();
            str = autoOffStatus;
            i11 = autoOffEndTime;
        } else {
            i11 = 0;
            autoOffRemainTime = 0;
            str = null;
        }
        return q2().k().o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.m7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67780a.R2(value, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.n7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67794a.S2(value, str, i11, autoOffRemainTime, (Throwable) obj);
            }
        }).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.o7
            @Override // df0.a
            public final void run() throws Exception {
                this.f67810a.T2();
            }
        });
    }

    public ze0.a k2() {
        return postRequest("clear_energy_data", null, Boolean.class).R0(jf0.a.c()).o0(bf0.a.a()).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.w7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67910a.V2((Throwable) obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.x7
            @Override // df0.a
            public final void run() throws Exception {
                this.f67923a.W2();
            }
        }).b0();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository, com.tplink.libtapoiotapi.repository.base.ThingBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        getIoTClient().l();
        super.onCleared();
    }

    public ze0.q<ThingHistoryDataReportResult> p2(ThingHistoryDataReportParams thingHistoryDataReportParams) {
        return this.mThingCloudRepository.O(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), "energy-power", thingHistoryDataReportParams);
    }

    public ze0.q<AutoOffConfig> r2() {
        return q2().v();
    }

    public Integer s2() {
        AutoOffConfig autoOffConfigI = q2().getMAutoOffConfig();
        if (autoOffConfigI != null) {
            return Integer.valueOf(autoOffConfigI.getDelayMin());
        }
        return null;
    }

    public String u2() {
        return this.f67544i;
    }

    public ze0.q<CurrentPowerResult> v2() {
        return postRequest("get_current_power", null, CurrentPowerResult.class).R0(jf0.a.c()).o0(bf0.a.a()).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.r7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67846a.Z2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.t7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67872a.a3((CurrentPowerResult) obj);
            }
        });
    }

    public LiveData<CurrentPowerResult> w2() {
        return this.f67537b;
    }

    public LiveData<IoTPlugDevice> x2() {
        return Transformations.map(super.getDeviceInfoLiveData(), new b());
    }

    public ze0.q<ElectricityPriceConfig> y2() {
        return postRequest("get_electricity_price_config", null, ElectricityPriceConfig.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.y6
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67934a.e3((Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.z6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67945a.f3((ElectricityPriceConfig) obj);
            }
        });
    }

    public LiveData<ElectricityPriceConfig> z2() {
        return this.f67538c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n3(Throwable th2) throws Exception {
    }
}
