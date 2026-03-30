package com.tplink.iot.viewmodel.iotcommon.feature;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleTimer;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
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
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CountdownRuleBean;
import df0.g;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TimerViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTCommonFeatureRepository f58710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData<Integer> f58711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThingContext f58712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f58713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f58714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f58715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f58716g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f58717i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f58718k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f58719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f58720p;

    class a implements Function<ThingRuleTimer, CountdownRuleBean> {
        a() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CountdownRuleBean apply(ThingRuleTimer thingRuleTimer) {
            return new CountdownRuleBean(thingRuleTimer);
        }
    }

    class b implements g<ThingRuleUpdateResult> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
            if (TextUtils.isEmpty(thingRuleUpdateResult.getId())) {
                TimerViewModel.this.f58711b.postValue(-1);
            } else if (thingRuleUpdateResult.getConflictId() == null) {
                TimerViewModel.this.f58711b.postValue(0);
            } else {
                TimerViewModel.this.f58711b.postValue(10000);
            }
        }
    }

    class c implements g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                TimerViewModel.this.f58711b.postValue(-1012);
            } else {
                TimerViewModel.this.f58711b.postValue(-1);
            }
        }
    }

    class d implements g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                TimerViewModel.this.f58711b.postValue(-1012);
            } else {
                TimerViewModel.this.f58711b.postValue(-1);
            }
        }
    }

    public TimerViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58711b = new MutableLiveData<>();
        this.f58713d = false;
        this.f58714e = false;
        this.f58715f = false;
        this.f58716g = false;
        this.f58717i = false;
        this.f58718k = false;
        this.f58719o = false;
        this.f58720p = false;
        this.f58712c = thingContext;
        this.f58710a = (IoTCommonFeatureRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
        if (thingContext.getIoTDevice() == null || thingContext.getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        LocalIoTBaseDevice localIoTDevice = thingContext.getIoTDevice().getLocalIoTDevice();
        this.f58713d = localIoTDevice.getComponentVersion(EnumIoTComponent.COUNTDOWN) >= 2;
        this.f58714e = localIoTDevice.isSupportComponent(EnumIoTComponent.BRIGHTNESS);
        this.f58715f = localIoTDevice.isSupportColorAndColorTemp();
        this.f58716g = localIoTDevice.isSupportComponent(EnumIoTComponent.AUTO_LIGHT);
        this.f58717i = thingContext.getIoTDevice().isTapoLightStrip();
        this.f58718k = localIoTDevice.isSupportComponent(EnumIoTComponent.TEMP_CONTROL);
        this.f58719o = localIoTDevice.isSupportComponent(EnumIoTComponent.FROST_PROTECTION);
        this.f58720p = localIoTDevice.isSupportComponent(EnumIoTComponent.FAN_CONTROL);
    }

    public LiveData<? extends LocalIoTBaseDevice> A() {
        return (this.f58712c.getIoTDevice() == null || !tr.a.q(this.f58712c.getIoTDevice())) ? new MutableLiveData() : ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, TRVRepository.class)).getDeviceInfoLiveData();
    }

    public boolean B() {
        return this.f58710a.W0();
    }

    public boolean C() {
        return this.f58713d;
    }

    public boolean D() {
        ThingContext thingContext = this.f58712c;
        return (thingContext == null || thingContext.getIoTDevice() == null || !this.f58712c.getIoTDevice().isTapoProtocolSwitch()) ? false : true;
    }

    public void E(CountdownRuleBean countdownRuleBean) {
        this.f58710a.D0(countdownRuleBean).E(new d()).L0();
    }

    @SuppressLint({"CheckResult"})
    public void p(CountdownRuleBean countdownRuleBean) {
        this.f58711b.postValue(1);
        this.f58710a.A0(countdownRuleBean).o0(bf0.a.a()).N0(new b(), new c());
    }

    public String q() {
        if (this.f58712c.getIoTDevice() == null || !this.f58712c.getIoTDevice().isTapoBulb()) {
            return null;
        }
        if (this.f58712c.getIoTDevice().isTapoLightStrip()) {
            return ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, LightStripRepository.class)).z2();
        }
        ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, BulbRepository.class)).W1();
        return null;
    }

    public LiveData<List<Integer>> r() {
        ALIoTDevice ioTDevice = this.f58712c.getIoTDevice();
        if (ioTDevice != null) {
            if (ioTDevice.isTapoBulb()) {
                return ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, BulbRepository.class)).X1();
            }
            if (ioTDevice.isWiFiSwitchDevice()) {
                return ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, WiFiSwitchRepository.class)).Q2();
            }
            if (ioTDevice.isTapoDimmerPlug()) {
                return ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, DimmerPlugRepository.class)).c2();
            }
        }
        return new MutableLiveData();
    }

    public LiveData<List<LightStateBean>> s() {
        return (this.f58712c.getIoTDevice() == null || !this.f58712c.getIoTDevice().isTapoBulb()) ? new MutableLiveData() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, BulbRepository.class)).Z1();
    }

    public LiveData<CountdownRuleBean> t() {
        return Transformations.map(this.f58710a.K0(), new a());
    }

    public void u() {
        this.f58710a.L0().L0();
    }

    public int v() {
        Integer value = this.f58710a.U0().getValue();
        if (value == null) {
            return 0;
        }
        return value.intValue();
    }

    public boolean w() {
        LocalIoTBaseDevice localIoTDevice;
        ThingContext ioTDeviceContext = this.f58710a.getIoTDeviceContext();
        if (ioTDeviceContext == null || ioTDeviceContext.getIoTDevice() == null || (localIoTDevice = ioTDeviceContext.getIoTDevice().getLocalIoTDevice()) == null) {
            return false;
        }
        return localIoTDevice.isDeviceOn();
    }

    public LiveData<List<LightStateBean>> y() {
        return (this.f58712c.getIoTDevice() == null || !this.f58712c.getIoTDevice().isTapoLightStrip()) ? new MutableLiveData() : ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.f58712c, LightStripRepository.class)).F2();
    }

    public LiveData<Integer> z() {
        return this.f58711b;
    }
}
