package com.tplink.iot.devices.powerstrip.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PlugNextEvent;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripChildDetailViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPIoTClientManager f40780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PowerStripRepository f40781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PowerStripRepository f40782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MediatorLiveData<BaseALIoTDevice> f40783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final NextEventFeature.b f40784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final LocalControlRefreshTimer.b f40785g;

    class a implements NextEventFeature.b {

        /* JADX INFO: renamed from: com.tplink.iot.devices.powerstrip.viewmodel.PowerStripChildDetailViewModel$a$a, reason: collision with other inner class name */
        class C0374a implements Function<NextEvent, NextEvent> {
            C0374a() {
            }

            @Override // androidx.arch.core.util.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public NextEvent apply(NextEvent nextEvent) {
                return new PlugNextEvent(nextEvent);
            }
        }

        a() {
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void a() {
            PowerStripChildDetailViewModel.this.f40781c.getDeviceRunningInfo().L0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public LiveData<NextEvent> b() {
            return Transformations.map(PowerStripChildDetailViewModel.this.f40781c.getNextEventLiveData(), new C0374a());
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void c() {
            PowerStripChildDetailViewModel.this.f40781c.getNextEvent().L0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public String d() {
            return PowerStripChildDetailViewModel.this.f40781c.getIoTDeviceContext().getIoTDevice().getLocalIoTDevice().getRegion();
        }
    }

    class b implements LocalControlRefreshTimer.b {
        b() {
        }

        @Override // com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer.b
        public boolean a() {
            return PowerStripChildDetailViewModel.this.f40782d.isHttpTMPAvailable();
        }

        @Override // com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer.b
        public void b() {
            PowerStripChildDetailViewModel.this.f40781c.getDeviceRunningInfo().L0();
        }
    }

    public PowerStripChildDetailViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        MediatorLiveData<BaseALIoTDevice> mediatorLiveData = new MediatorLiveData<>();
        this.f40783e = mediatorLiveData;
        this.f40784f = new a();
        this.f40785g = new b();
        this.f40779a = thingContext.getDeviceIdMD5();
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(thingContext.getAccountContext(), TPIoTClientManager.class);
        this.f40780b = tPIoTClientManager;
        PowerStripRepository powerStripRepository = (PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PowerStripRepository.class);
        this.f40781c = powerStripRepository;
        if (thingContext.getIoTDevice() != null) {
            this.f40782d = (PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(thingContext.getIoTDevice().getOriginalDeviceIdMD5(), PowerStripRepository.class);
        } else {
            this.f40782d = powerStripRepository;
        }
        mediatorLiveData.addSource(tPIoTClientManager.Q0(), new Observer() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f40802a.w((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
            if (TextUtils.equals(this.f40779a, baseALIoTDevice.getDeviceIdMD5())) {
                this.f40783e.postValue(baseALIoTDevice);
                return;
            }
        }
    }

    public LiveData<String> r() {
        return Transformations.distinctUntilChanged(Transformations.map(this.f40783e, new com.tplink.iot.devices.powerstrip.viewmodel.b()));
    }

    public MediatorLiveData<BaseALIoTDevice> s() {
        return this.f40783e;
    }

    public void t() {
        this.f40781c.getDeviceUsage().L0();
    }

    public LiveData<ThingUsage> u() {
        return this.f40781c.getDeviceUsageLiveData();
    }

    public NextEventFeature.b v() {
        return this.f40784f;
    }

    public void y(int i11) {
        this.f40781c.P1(i11).C();
    }

    public void z(boolean z11) {
        this.f40781c.R1(z11).C();
    }
}
