package com.tplink.iot.viewmodel.iotcommon.feature;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleAwayMode;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import df0.g;
import java.util.Calendar;
import x7.i;

/* JADX INFO: loaded from: classes5.dex */
public class AwayModeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTCommonFeatureRepository f58667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f58668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f58669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Integer> f58670d;

    class a implements g<ThingRuleUpdateResult> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
            if (TextUtils.isEmpty(thingRuleUpdateResult.getId())) {
                AwayModeViewModel.this.f58670d.postValue(-1);
            } else if (thingRuleUpdateResult.getConflictId() == null) {
                AwayModeViewModel.this.f58670d.postValue(0);
            } else {
                AwayModeViewModel.this.f58670d.postValue(10000);
            }
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                AwayModeViewModel.this.f58670d.postValue(-1012);
            } else {
                AwayModeViewModel.this.f58670d.postValue(-1);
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
                AwayModeViewModel.this.f58670d.postValue(-1012);
            } else {
                AwayModeViewModel.this.f58670d.postValue(-1);
            }
        }
    }

    public AwayModeViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58668b = false;
        this.f58670d = new SingleLiveEvent<>();
        this.f58667a = (IoTCommonFeatureRepository) d.c(thingContext, IoTCommonFeatureRepository.class);
        if (thingContext.getIoTDevice() != null) {
            ALIoTDevice ioTDevice = thingContext.getIoTDevice();
            this.f58668b = ioTDevice.isSupportDeviceLocalTime();
            if (ioTDevice.getLocalIoTDevice() != null) {
                this.f58669c = ioTDevice.getLocalIoTDevice().getRegion();
            }
        }
    }

    private int z(Calendar calendar) {
        if (calendar == null) {
            return 0;
        }
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public boolean A() {
        return this.f58667a.V0();
    }

    public boolean B() {
        return this.f58668b;
    }

    public void C(ThingRuleAwayMode thingRuleAwayMode) {
        this.f58667a.C0(thingRuleAwayMode).E(new c()).L0();
    }

    @SuppressLint({"CheckResult"})
    public void p(ThingRuleAwayMode thingRuleAwayMode) {
        this.f58670d.postValue(1);
        this.f58667a.z0(thingRuleAwayMode).o0(bf0.a.a()).N0(new a(), new b());
    }

    public LiveData<ThingRuleAwayMode> q() {
        return this.f58667a.I0();
    }

    public void r() {
        this.f58667a.J0().L0();
    }

    public int s(int i11) {
        return z.b(i11, this.f58668b, this.f58669c);
    }

    public String t() {
        return this.f58669c;
    }

    public int u(int i11) {
        return z.c(i11, this.f58668b, this.f58669c);
    }

    public SingleLiveEvent<Integer> v() {
        return this.f58670d;
    }

    public int w(int i11) {
        return z(com.tplink.hellotp.util.z.INSTANCE.a(i.u().i().a().g())) + i11;
    }

    public int y(int i11) {
        return z(com.tplink.hellotp.util.z.INSTANCE.e(i.u().i().a().g())) + i11;
    }
}
