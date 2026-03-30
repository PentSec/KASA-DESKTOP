package com.tplink.iot.viewmodel.iotplug;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.n0;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;

/* JADX INFO: loaded from: classes5.dex */
public class LedStatusViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTCommonFeatureRepository f58780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediatorLiveData<LedInfoBean> f58781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<Integer> f58782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f58783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f58784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f58785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private BaseALIoTDevice f58786g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f58787i;

    class a implements Observer<LedInfoBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            LedStatusViewModel.this.f58781b.postValue(ledInfoBean);
        }
    }

    class b implements df0.g<Boolean> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            LedStatusViewModel.this.f58782c.postValue(0);
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                LedStatusViewModel.this.f58782c.postValue(-1012);
            } else {
                LedStatusViewModel.this.f58782c.postValue(-1);
            }
        }
    }

    public LedStatusViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58781b = new MediatorLiveData<>();
        this.f58782c = new MediatorLiveData<>();
        this.f58783d = false;
        this.f58784e = false;
        this.f58787i = thingContext.getDeviceIdMD5();
        IoTCommonFeatureRepository ioTCommonFeatureRepository = (IoTCommonFeatureRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
        this.f58780a = ioTCommonFeatureRepository;
        this.f58781b.addSource(ioTCommonFeatureRepository.O0(), new a());
        if (thingContext.getIoTDevice() != null) {
            ALIoTDevice ioTDevice = thingContext.getIoTDevice();
            this.f58783d = ioTDevice.isSupportDeviceLocalTime();
            if (ioTDevice.getLocalIoTDevice() != null) {
                this.f58785f = ioTDevice.getLocalIoTDevice().getRegion();
            }
            this.f58784e = ioTDevice.isSupportSunriseSunset();
        }
        this.f58786g = thingContext.getIoTDevice();
    }

    @SuppressLint({"CheckResult"})
    public void A(LedInfoBean ledInfoBean) {
        this.f58780a.I1(ledInfoBean).N0(new b(), new c());
    }

    @Nullable
    public BaseALIoTDevice getBaseALIoTDevice() {
        return this.f58786g;
    }

    public int q(int i11) {
        return z.b(i11, this.f58783d, this.f58785f);
    }

    public int r(int i11) {
        return z.c(i11, this.f58783d, this.f58785f);
    }

    public LiveData<LedInfoBean> s() {
        return this.f58781b;
    }

    public LocalIoTBaseDevice t(String str) {
        ThingBaseRepository thingBaseRepositoryI = c30.b.i(str);
        if (thingBaseRepositoryI instanceof AbstractThingRepository) {
            return ((AbstractThingRepository) thingBaseRepositoryI).getDeviceInfoLiveData().getValue();
        }
        if (!(thingBaseRepositoryI instanceof AbstractSubThingRepository)) {
            return null;
        }
        ALIoTDevice ioTDevice = TPIoTClientManager.M1(str).getIoTDevice();
        return (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof LocalIoTBaseDevice)) ? ((AbstractSubThingRepository) thingBaseRepositoryI).getDeviceInfoLiveData().getValue() : (LocalIoTBaseDevice) ioTDevice.getLocalIoTDevice();
    }

    public LiveData<Integer> u() {
        return this.f58782c;
    }

    public boolean v() {
        LocalIoTBaseDevice localIoTBaseDeviceT = t(this.f58787i);
        return localIoTBaseDeviceT != null && localIoTBaseDeviceT.isHasSetLocationInfo();
    }

    public boolean w() {
        BaseALIoTDevice baseALIoTDevice = this.f58786g;
        return baseALIoTDevice != null && (baseALIoTDevice.isTapoProtocolSwitch() || this.f58786g.isTapoPowerStrip());
    }

    public boolean y() {
        return this.f58784e;
    }

    public boolean z() {
        BaseALIoTDevice baseALIoTDevice = this.f58786g;
        return baseALIoTDevice != null && baseALIoTDevice.isTapoProtocolSwitch();
    }
}
