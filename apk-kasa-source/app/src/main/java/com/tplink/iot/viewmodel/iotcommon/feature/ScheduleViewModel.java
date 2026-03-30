package com.tplink.iot.viewmodel.iotcommon.feature;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleSchedule;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleItemEditResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import g80.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleViewModel extends AndroidViewModel {
    public boolean A;
    public BaseALIoTDevice B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTCommonFeatureRepository f58674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThingContext f58676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<Integer> f58677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<Integer> f58678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediatorLiveData<ScheduleItemEditResult> f58679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediatorLiveData<n<ScheduleRuleBean>> f58680g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58681i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediatorLiveData<Integer> f58682k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f58683o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f58684p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f58685q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f58686r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f58687s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f58688v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f58689w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f58690x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f58691y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f58692z;

    class a implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRuleBean f58693a;

        a(ScheduleRuleBean scheduleRuleBean) {
            this.f58693a = scheduleRuleBean;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                ScheduleViewModel.this.f58680g.setValue(new n(-1012, this.f58693a));
            } else {
                ScheduleViewModel.this.f58680g.setValue(new n(-1, this.f58693a));
            }
        }
    }

    class b implements Function<List<ThingRuleSchedule>, List<ScheduleRuleBean>> {
        b() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ScheduleRuleBean> apply(List<ThingRuleSchedule> list) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<ThingRuleSchedule> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ScheduleRuleBean(it.next()));
                }
            }
            return arrayList;
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (IoTTransportException.isCancelException(th2)) {
                return;
            }
            ScheduleViewModel.this.f58681i.postValue(Boolean.TRUE);
        }
    }

    class d implements df0.g<ThingRuleUpdateResult> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
            ScheduleViewModel.this.U();
            if (thingRuleUpdateResult.getConflictId() == null) {
                ScheduleViewModel.this.f58677d.setValue(0);
            } else {
                ScheduleViewModel.this.f58677d.setValue(10000);
            }
        }
    }

    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                ScheduleViewModel.this.f58677d.setValue(-1012);
            } else {
                ScheduleViewModel.this.f58677d.setValue(Integer.valueOf(u.a(th2)));
            }
        }
    }

    class f implements df0.g<ThingRuleUpdateResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58699a;

        f(boolean z11) {
            this.f58699a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
            ScheduleViewModel.this.U();
            if (thingRuleUpdateResult.getConflictId() == null) {
                ScheduleViewModel.this.f58678e.setValue(0);
            } else {
                ScheduleViewModel.this.f58678e.setValue(10000);
            }
            if (this.f58699a) {
                uo.i.O(ScheduleViewModel.this.f58675b, true);
            }
        }
    }

    class g implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58701a;

        g(boolean z11) {
            this.f58701a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                ScheduleViewModel.this.f58678e.setValue(-1012);
            } else {
                ScheduleViewModel.this.f58678e.setValue(Integer.valueOf(u.a(th2)));
            }
            if (this.f58701a) {
                uo.i.O(ScheduleViewModel.this.f58675b, false);
            }
        }
    }

    class h implements df0.g<ThingRuleUpdateResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleItemEditResult f58703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f58704b;

        h(ScheduleItemEditResult scheduleItemEditResult, boolean z11) {
            this.f58703a = scheduleItemEditResult;
            this.f58704b = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
            if (thingRuleUpdateResult.getConflictId() == null) {
                this.f58703a.setStateResult(0);
            } else {
                this.f58703a.setStateResult(10000);
            }
            ScheduleViewModel.this.f58679f.setValue(this.f58703a);
            if (this.f58704b) {
                uo.i.O(ScheduleViewModel.this.f58675b, true);
            }
        }
    }

    class i implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleItemEditResult f58706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f58707b;

        i(ScheduleItemEditResult scheduleItemEditResult, boolean z11) {
            this.f58706a = scheduleItemEditResult;
            this.f58707b = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                this.f58706a.setStateResult(-1012);
            } else {
                this.f58706a.setStateResult(Integer.valueOf(u.a(th2)));
            }
            ScheduleViewModel.this.f58679f.setValue(this.f58706a);
            if (this.f58707b) {
                uo.i.O(ScheduleViewModel.this.f58675b, false);
            }
        }
    }

    class j implements df0.a {
        j() {
        }

        @Override // df0.a
        public void run() throws Exception {
            ScheduleViewModel.this.U();
            ScheduleViewModel.this.f58680g.setValue(new n(0, null));
        }
    }

    public ScheduleViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58677d = new MediatorLiveData<>();
        this.f58678e = new MediatorLiveData<>();
        this.f58679f = new MediatorLiveData<>();
        this.f58680g = new MediatorLiveData<>();
        this.f58681i = new MediatorLiveData<>();
        this.f58682k = new MediatorLiveData<>();
        this.f58683o = false;
        this.f58686r = false;
        this.f58687s = false;
        this.f58688v = false;
        this.f58689w = false;
        this.f58690x = false;
        this.f58691y = false;
        this.f58692z = false;
        this.A = false;
        this.f58676c = thingContext;
        this.f58675b = thingContext.getDeviceIdMD5();
        this.f58674a = (IoTCommonFeatureRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
        this.B = thingContext.getIoTDevice();
        if (thingContext.getIoTDevice() == null || thingContext.getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        LocalIoTBaseDevice localIoTDevice = thingContext.getIoTDevice().getLocalIoTDevice();
        this.f58685q = localIoTDevice.getComponentVersion(EnumIoTComponent.SCHEDULE) >= 2;
        this.f58683o = localIoTDevice.isSupportComponent(EnumIoTComponent.DEVICE_LOCAL_TIME);
        this.f58684p = localIoTDevice.getRegion();
        this.f58686r = localIoTDevice.isSupportComponent(EnumIoTComponent.BRIGHTNESS);
        this.f58687s = localIoTDevice.isSupportColorAndColorTemp();
        this.f58688v = localIoTDevice.isSupportComponent(EnumIoTComponent.AUTO_LIGHT);
        this.f58689w = thingContext.getIoTDevice().isTapoLightStrip();
        this.f58690x = localIoTDevice.isSupportComponent(EnumIoTComponent.TEMP_CONTROL);
        this.f58691y = localIoTDevice.isSupportComponent(EnumIoTComponent.FROST_PROTECTION);
        this.f58692z = localIoTDevice.isSupportComponent(EnumIoTComponent.EARLY_START);
        this.A = localIoTDevice.isSupportComponent(EnumIoTComponent.FAN_CONTROL);
    }

    @SuppressLint({"CheckResult"})
    private void z() {
        this.f58674a.R0().o0(bf0.a.a()).E(new c()).L0();
    }

    public String A() {
        if (this.f58676c.getIoTDevice() == null || !this.f58676c.getIoTDevice().isTapoBulb()) {
            return null;
        }
        return this.f58676c.getIoTDevice().isTapoLightStrip() ? ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, LightStripRepository.class)).z2() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, BulbRepository.class)).W1();
    }

    public LiveData<List<Integer>> B() {
        ALIoTDevice ioTDevice = this.f58676c.getIoTDevice();
        if (ioTDevice != null) {
            if (ioTDevice.isTapoBulb()) {
                return ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, BulbRepository.class)).X1();
            }
            if (ioTDevice.isWiFiSwitchDevice()) {
                return ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, WiFiSwitchRepository.class)).Q2();
            }
            if (ioTDevice.isTapoDimmerPlug()) {
                return ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, DimmerPlugRepository.class)).c2();
            }
        }
        return new MutableLiveData();
    }

    public LiveData<List<LightStateBean>> C() {
        return (this.f58676c.getIoTDevice() == null || !this.f58676c.getIoTDevice().isTapoBulb()) ? new MutableLiveData() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, BulbRepository.class)).Z1();
    }

    public int D(int i11) {
        return z.b(i11, this.f58683o, this.f58684p);
    }

    public String E() {
        return this.f58684p;
    }

    public int F(int i11) {
        return z.c(i11, this.f58683o, this.f58684p);
    }

    public LiveData<Boolean> G() {
        return this.f58681i;
    }

    public LiveData<List<LightStateBean>> H() {
        return (this.f58676c.getIoTDevice() == null || !this.f58676c.getIoTDevice().isTapoLightStrip()) ? new MutableLiveData() : ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, LightStripRepository.class)).F2();
    }

    public LiveData<Integer> I() {
        return this.f58677d;
    }

    public LiveData<Integer> J() {
        return this.f58678e;
    }

    public MediatorLiveData<ScheduleItemEditResult> K() {
        return this.f58679f;
    }

    public int L() {
        return this.f58674a.P0();
    }

    public LiveData<n<ScheduleRuleBean>> M() {
        return this.f58680g;
    }

    public LiveData<List<ScheduleRuleBean>> N() {
        return Transformations.map(this.f58674a.Q0(), new b());
    }

    public LiveData<? extends LocalIoTBaseDevice> O() {
        return (this.f58676c.getIoTDevice() == null || !tr.a.q(this.f58676c.getIoTDevice())) ? new MutableLiveData() : ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58676c, TRVRepository.class)).getDeviceInfoLiveData();
    }

    public boolean P() {
        ThingContext thingContext = this.f58676c;
        return (thingContext == null || thingContext.getIoTDevice() == null || (!this.f58676c.getIoTDevice().isTapoProtocolSwitch() && !this.f58676c.getIoTDevice().isTapoPowerStrip())) ? false : true;
    }

    public boolean Q() {
        return this.f58685q;
    }

    public boolean R() {
        return this.f58683o;
    }

    public void S(String str, ScheduleRuleBean scheduleRuleBean) {
        uo.i.d(str, scheduleRuleBean);
    }

    public void T(String str, ScheduleRuleBean scheduleRuleBean) {
        uo.i.i(str, scheduleRuleBean);
    }

    public void U() {
        z();
    }

    @SuppressLint({"CheckResult"})
    public void V(ScheduleRuleBean scheduleRuleBean) {
        this.f58674a.H1(false, Arrays.asList(scheduleRuleBean.getId())).u(bf0.a.a()).E(new j(), new a(scheduleRuleBean));
    }

    @SuppressLint({"CheckResult"})
    public void u(ScheduleRuleBean scheduleRuleBean) {
        this.f58674a.B0(scheduleRuleBean.toThingRuleSchedule()).o0(bf0.a.a()).N0(new d(), new e());
    }

    @SuppressLint({"CheckResult"})
    public void v(ScheduleRuleBean scheduleRuleBean, int i11, boolean z11) {
        ScheduleItemEditResult scheduleItemEditResult = new ScheduleItemEditResult();
        scheduleItemEditResult.setPosition(i11);
        scheduleItemEditResult.setScheduleRule(scheduleRuleBean);
        this.f58674a.E0(scheduleRuleBean.toThingRuleSchedule()).o0(bf0.a.a()).N0(new h(scheduleItemEditResult, z11), new i(scheduleItemEditResult, z11));
    }

    public void w(ScheduleRuleBean scheduleRuleBean) {
        y(scheduleRuleBean, false);
    }

    @SuppressLint({"CheckResult"})
    public void y(ScheduleRuleBean scheduleRuleBean, boolean z11) {
        this.f58674a.F0(scheduleRuleBean.toThingRuleSchedule()).o0(bf0.a.a()).N0(new f(z11), new g(z11));
    }
}
