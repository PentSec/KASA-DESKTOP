package com.tplink.libtapoiotapi.repository.parent;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportAlarm;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingSupportInfoResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.hub.IoTHubDevice;
import com.tplink.libtapoiotnetwork.bean.hub.result.HubDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.DeviceIdListParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.PlayAlarmParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class HubRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<List<String>> f67517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediatorLiveData<LoadInfoBean> f67518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<List<SubThingCategoryBean>> f67519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private String f67520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private AlarmConfigure f67521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableLiveData<AlarmConfigure> f67522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f67523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TimeZone f67524h;

    class a implements Comparator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f67525a = Pattern.compile("(.*) ([0-9]*)");

        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            Matcher matcher = this.f67525a.matcher(str);
            Matcher matcher2 = this.f67525a.matcher(str2);
            if (matcher.matches() && matcher2.matches() && matcher.groupCount() == 2 && matcher2.groupCount() == 2 && TextUtils.equals(matcher.group(1), matcher2.group(1))) {
                try {
                    return Integer.parseInt(matcher.group(2)) - Integer.parseInt(matcher2.group(2));
                } catch (NumberFormatException e11) {
                    e11.printStackTrace();
                }
            }
            return str.compareTo(str2);
        }
    }

    public HubRepository(ThingContext thingContext) {
        super(thingContext, IoTHubDevice.class, HubDeviceRunningInfoResult.class);
        this.f67517a = new MutableLiveData<>();
        this.f67518b = new MediatorLiveData<>();
        this.f67519c = new MutableLiveData<>();
        this.f67520d = null;
        this.f67521e = null;
        this.f67522f = new MutableLiveData<>(null);
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTHubDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTHubDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTHubDevice) ioTDevice.getLocalIoTDevice());
        }
        this.f67518b.addSource(this.mThingRealInfoLiveData, new Observer() { // from class: com.tplink.libtapoiotapi.repository.parent.d5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f67649a.C2((ThingRealTimeInfo) obj);
            }
        });
        if (thingContext.getIoTDevice() != null) {
            this.f67523g = thingContext.getIoTDevice().getDeviceRegion();
        }
        String str = this.f67523g;
        this.f67524h = str == null ? TimeZone.getDefault() : TimeZone.getTimeZone(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t A2(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.F0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), yc0.a.c("support_categories")).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.a5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((ThingSupportInfoResult) obj).getSupportCategories();
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B2(ThingSupportCategory thingSupportCategory) throws Exception {
        this.f67520d = ((ThingContext) this.mThingContext).getIoTDevice() != null ? ((ThingContext) this.mThingContext).getIoTDevice().getDeviceFwVer() : null;
        this.f67519c.postValue(thingSupportCategory.getDeviceCategoryList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C2(ThingRealTimeInfo thingRealTimeInfo) {
        if (thingRealTimeInfo == null || thingRealTimeInfo.getTotalMemory() == null) {
            return;
        }
        this.f67518b.postValue(new LoadInfoBean(thingRealTimeInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D2(io.reactivex.disposables.b bVar) throws Exception {
        f3(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E2(Throwable th2) throws Exception {
        f3(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AlarmConfigure F2(Throwable th2) throws Exception {
        List<String> value = l2().getValue();
        return new AlarmConfigure((value == null || value.isEmpty()) ? "" : value.get(0), AlarmVolume.HIGH.getValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e G2(AlarmConfigure alarmConfigure) throws Exception {
        return V2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean H2(ThingServiceExecResult thingServiceExecResult) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t I2(PlayAlarmParams playAlarmParams, Throwable th2) throws Exception {
        return tryRemote(th2) ? T2(playAlarmParams).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.n4
            @Override // df0.l
            public final Object apply(Object obj) {
                return HubRepository.H2((ThingServiceExecResult) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(Boolean bool) throws Exception {
        if (bool.booleanValue() && this.f67521e == null) {
            c2().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean K2(com.google.gson.h hVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t L2(AlarmConfigure alarmConfigure, Throwable th2) throws Exception {
        return tryRemote(th2) ? updateThingFeature(EnumFeatureType.ALARMER_CONFIG.getValue(), alarmConfigure).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.u4
            @Override // df0.l
            public final Object apply(Object obj) {
                return HubRepository.K2((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M2(AlarmConfigure alarmConfigure, Boolean bool) throws Exception {
        X2(alarmConfigure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e N2(Throwable th2) throws Exception {
        return tryRemote(th2) ? T2(new PlayAlarmParams("", AlarmVolume.MUTE.getValue(), 0)).b0() : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O2(io.reactivex.disposables.b bVar) throws Exception {
        f3(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P2(Throwable th2) throws Exception {
        f3(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e Q2(Throwable th2) throws Exception {
        return tryRemote(th2) ? T2(new PlayAlarmParams("", AlarmVolume.MUTE.getValue(), 0)).b0() : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(Boolean bool) throws Exception {
        if (bool.booleanValue() && this.f67521e == null) {
            c2().L0();
        }
    }

    private ze0.q<ThingServiceExecResult> T2(PlayAlarmParams playAlarmParams) {
        if (playAlarmParams == null) {
            return ze0.q.L(new Throwable("PlayAlarmParams is null"));
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", playAlarmParams.getAlarmType());
        jVar.r("volume", playAlarmParams.getAlarmVolume());
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(playAlarmParams.getAlarmDuration()));
        return this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("ring", jVar));
    }

    private ze0.a V2() {
        String type;
        AlarmConfigure alarmConfigure = this.f67521e;
        if (alarmConfigure != null) {
            type = alarmConfigure.getType();
        } else {
            List<String> value = l2().getValue();
            type = (value == null || value.isEmpty()) ? "" : value.get(0);
        }
        String value2 = AlarmVolume.NORMAL.getValue();
        AlarmConfigure alarmConfigure2 = this.f67521e;
        if (alarmConfigure2 != null) {
            value2 = alarmConfigure2.getVolume();
        }
        AlarmConfigure alarmConfigure3 = this.f67521e;
        return S2(new PlayAlarmParams(type, value2, alarmConfigure3 != null ? alarmConfigure3.getDuration() : 300));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2(AlarmConfigure alarmConfigure) {
        this.f67521e = alarmConfigure;
        this.f67522f.postValue(alarmConfigure);
    }

    @NonNull
    private List<String> Z2() {
        List<String> listC = yb0.a.c(ac0.a.h(u10.a.g().e().getCloudUserName()), "hub_support_alarm_type_list", ((ThingContext) this.mThingContext).getDeviceIdMD5(), String.class);
        return listC != null ? listC : new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> b3(@NonNull List<String> list) {
        a aVar = new a();
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, aVar);
        return arrayList;
    }

    private void e3(@NonNull List<String> list) {
        yb0.a.j(ac0.a.h(u10.a.g().e().getCloudUserName()), list, "hub_support_alarm_type_list", ((ThingContext) this.mThingContext).getDeviceIdMD5());
    }

    private void f3(boolean z11) {
        if (this.mDeviceInfoLiveData.getValue() instanceof IoTHubDevice) {
            IoTHubDevice ioTHubDevice = (IoTHubDevice) this.mDeviceInfoLiveData.getValue();
            ioTHubDevice.setInAlarm(z11);
            this.mDeviceInfoLiveData.postValue(ioTHubDevice);
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AlarmConfigure o2(com.google.gson.h hVar) throws Exception {
        return (AlarmConfigure) xc0.b.a(hVar, AlarmConfigure.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t p2(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.ALARMER_CONFIG.getValue()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.i4
            @Override // df0.l
            public final Object apply(Object obj) {
                return HubRepository.o2((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List q2(String str, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
                if (baseALIoTDevice.isSubDevice() && TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), str)) {
                    arrayList.add(baseALIoTDevice);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(LoadInfoBean loadInfoBean) throws Exception {
        this.f67518b.postValue(loadInfoBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t s2(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.A0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.b5
            @Override // df0.l
            public final Object apply(Object obj) {
                return new LoadInfoBean((ThingRealTimeInfo) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(LoadInfoBean loadInfoBean) throws Exception {
        this.f67518b.postValue(loadInfoBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u2(List list) throws Exception {
        this.f67517a.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v2(List list) throws Exception {
        this.f67517a.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t w2(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.F0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), yc0.a.c("support_alarms")).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.o4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((ThingSupportInfoResult) obj).getSupportAlarms();
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List x2(ThingSupportAlarm thingSupportAlarm) throws Exception {
        return thingSupportAlarm.getAlarmTypeList() != null ? thingSupportAlarm.getAlarmTypeList() : new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(List list) throws Exception {
        this.f67517a.postValue(list);
        if (list.isEmpty()) {
            return;
        }
        e3(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z2(Throwable th2) throws Exception {
        this.f67517a.postValue(new ArrayList());
    }

    public ze0.a S2(PlayAlarmParams playAlarmParams) {
        return W2(playAlarmParams).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.y4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67932a.D2((io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.z4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67943a.E2((Throwable) obj);
            }
        });
    }

    public ze0.a U2() {
        return this.f67521e == null ? c2().z0(1L).s0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.p4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67818a.F2((Throwable) obj);
            }
        }).T(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.q4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67834a.G2((AlarmConfigure) obj);
            }
        }) : V2();
    }

    public ze0.a W2(final PlayAlarmParams playAlarmParams) {
        return postRequest("play_alarm", playAlarmParams, Boolean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.h5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67711a.I2(playAlarmParams, (Throwable) obj);
            }
        }).b0();
    }

    public ze0.a Y2(DeviceIdListParams deviceIdListParams) {
        return postRequest("remove_child_device_list", deviceIdListParams, Boolean.class).b0();
    }

    public ze0.a a3(final AlarmConfigure alarmConfigure) {
        return postRequest("set_alarm_configure", alarmConfigure, Boolean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.l4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67759a.L2(alarmConfigure, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.w4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67906a.M2(alarmConfigure, (Boolean) obj);
            }
        }).b0();
    }

    public ze0.q<AlarmConfigure> c2() {
        return postRequest("get_alarm_configure", AlarmConfigure.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.f5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67679a.p2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.g5
            @Override // df0.g
            public final void accept(Object obj) {
                this.f67694a.X2((AlarmConfigure) obj);
            }
        });
    }

    public ze0.a c3() {
        return postRequest("stop_alarm", null, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.r4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67843a.N2((Throwable) obj);
            }
        }).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.s4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67855a.O2((io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.t4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67869a.P2((Throwable) obj);
            }
        });
    }

    public LiveData<AlarmConfigure> d2() {
        return this.f67522f;
    }

    public ze0.a d3() {
        return postRequest("stop_alarm", null, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.a4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67608a.Q2((Throwable) obj);
            }
        });
    }

    public MutableLiveData<List<BaseALIoTDevice>> e2() {
        final String deviceIdMD5 = ((ThingContext) this.mThingContext).getDeviceIdMD5();
        return (MutableLiveData) Transformations.map(this.mClientManager.Q0(), new Function() { // from class: com.tplink.libtapoiotapi.repository.parent.j4
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return HubRepository.q2(deviceIdMD5, (List) obj);
            }
        });
    }

    @Nullable
    public AlarmConfigure f2() {
        return this.f67521e;
    }

    public ze0.q<LoadInfoBean> g2() {
        return postRequest("get_device_load_info", null, LoadInfoBean.class).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.e5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67664a.r2((LoadInfoBean) obj);
            }
        });
    }

    public ze0.q<LoadInfoBean> h2() {
        return postRequest("get_device_load_info", null, LoadInfoBean.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.v4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67893a.s2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.x4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67916a.t2((LoadInfoBean) obj);
            }
        });
    }

    @Nullable
    public String i2() {
        return this.f67520d;
    }

    public LiveData<LoadInfoBean> j2() {
        return this.f67518b;
    }

    public ze0.q<List<String>> k2() {
        if (this.f67517a.getValue() != null && !this.f67517a.getValue().isEmpty()) {
            return ze0.q.h0(this.f67517a.getValue()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.b4
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f67620a.b3((List) obj);
                }
            }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.c4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f67634a.u2((List) obj);
                }
            });
        }
        List<String> listZ2 = Z2();
        return !listZ2.isEmpty() ? ze0.q.h0(listZ2).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.b4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67620a.b3((List) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.d4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67648a.v2((List) obj);
            }
        }) : postRequest("get_support_alarm_type_list", null, ThingSupportAlarm.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.e4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67663a.w2((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.f4
            @Override // df0.l
            public final Object apply(Object obj) {
                return HubRepository.x2((ThingSupportAlarm) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.b4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67620a.b3((List) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.g4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67693a.y2((List) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.h4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67710a.z2((Throwable) obj);
            }
        });
    }

    public MutableLiveData<List<String>> l2() {
        return this.f67517a;
    }

    public ze0.q<ThingSupportCategory> m2() {
        return postRequest("get_support_child_device_category", null, ThingSupportCategory.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.k4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67744a.A2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.m4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67777a.B2((ThingSupportCategory) obj);
            }
        });
    }

    public LiveData<List<SubThingCategoryBean>> n2() {
        return this.f67519c;
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository, com.tplink.libtapoiotapi.repository.base.ThingBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        getIoTClient().l();
        super.onCleared();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        return super.refreshComponentInfoAndDeviceInfo().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.c5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67635a.J2((Boolean) obj);
            }
        });
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        return super.syncComponentInfoAndDeviceInfo().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.i5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67723a.R2((Boolean) obj);
            }
        });
    }
}
