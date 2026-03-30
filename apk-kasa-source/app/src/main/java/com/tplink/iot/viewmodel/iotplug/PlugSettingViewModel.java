package com.tplink.iot.viewmodel.iotplug;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PlugSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlugRepository f58840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IoTCommonFeatureRepository f58841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPIoTClientManager f58842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HomeRepository f58843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GroupRepository f58844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediatorLiveData<BaseALIoTDevice> f58845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<zy.n<CloudResult<Void>>> f58846g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<zy.n<Void>> f58847i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediatorLiveData<LedInfoBean> f58848k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediatorLiveData<List<GroupInfo>> f58849o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f58850p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f58851q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f58852r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f58853s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f58854v;

    class a implements Observer<List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f58855a;

        a(ThingContext thingContext) {
            this.f58855a = thingContext;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            PlugSettingViewModel.this.f58845f.postValue(PlugSettingViewModel.this.v(this.f58855a.getDeviceIdMD5(), list));
        }
    }

    class b implements Observer<LedInfoBean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            PlugSettingViewModel.this.f58848k.postValue(ledInfoBean);
        }
    }

    class c implements Observer<List<GroupInfo>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<GroupInfo> list) {
            PlugSettingViewModel.this.f58849o.postValue(list);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                PlugSettingViewModel.this.f58847i.postValue(new zy.n(((CloudException) th2).getErrCode(), null));
            } else {
                PlugSettingViewModel.this.f58847i.postValue(new zy.n(1, null));
            }
        }
    }

    class e implements df0.g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            PlugSettingViewModel.this.f58847i.postValue(new zy.n(0, null));
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                PlugSettingViewModel.this.f58846g.postValue(new zy.n(((CloudException) th2).getErrCode(), null));
            } else {
                PlugSettingViewModel.this.f58846g.postValue(new zy.n(1, null));
            }
        }
    }

    class g implements df0.a {
        g() {
        }

        @Override // df0.a
        public void run() throws Exception {
            PlugSettingViewModel.this.f58846g.postValue(new zy.n(0, null));
        }
    }

    public PlugSettingViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58845f = new MediatorLiveData<>();
        this.f58846g = new MutableLiveData<>();
        this.f58847i = new MutableLiveData<>();
        this.f58848k = new MediatorLiveData<>();
        this.f58849o = new MediatorLiveData<>();
        this.f58851q = false;
        this.f58854v = false;
        this.f58840a = (PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PlugRepository.class);
        this.f58841b = (IoTCommonFeatureRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
        this.f58842c = (TPIoTClientManager) s7.b.a(thingContext.getAccountContext(), TPIoTClientManager.class);
        this.f58843d = (HomeRepository) s7.b.a(thingContext.getAccountContext(), HomeRepository.class);
        this.f58844e = (GroupRepository) s7.b.a(thingContext.getAccountContext(), GroupRepository.class);
        this.f58850p = tq.b.d(thingContext.getIoTDevice());
        this.f58845f.addSource(this.f58842c.Q0(), new a(thingContext));
        this.f58848k.addSource(this.f58841b.O0(), new b());
        this.f58849o.addSource(this.f58844e.J(), new c());
        if (thingContext.getIoTDevice() == null || thingContext.getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        this.f58851q = thingContext.getIoTDevice().isSupportDeviceLocalTime();
        LocalIoTBaseDevice localIoTDevice = thingContext.getIoTDevice().getLocalIoTDevice();
        this.f58852r = localIoTDevice.getRegion();
        this.f58853s = localIoTDevice.getComponentVersion(EnumIoTComponent.DEVICE);
        this.f58854v = localIoTDevice.isSupportComponent(EnumIoTComponent.AUTO_OFF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseALIoTDevice v(String str, List<BaseALIoTDevice> list) {
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.getDeviceIdMD5().equals(str)) {
                    return baseALIoTDevice;
                }
            }
        }
        return null;
    }

    public String A() {
        return (this.f58840a.getIoTDeviceContext() == null || this.f58840a.getIoTDeviceContext().getIoTDevice() == null) ? "" : this.f58840a.getIoTDeviceContext().getIoTDevice().getDeviceName();
    }

    public void B() {
        this.f58840a.getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    public int C(int i11) {
        return z.c(i11, this.f58851q, this.f58852r);
    }

    public void D() {
        this.f58840a.getFirmwareLatestInfo().L0();
    }

    public LiveData<ThingFirmware> E() {
        return this.f58840a.getFirmwareLatestInfoData();
    }

    public MediatorLiveData<List<GroupInfo>> F() {
        return this.f58849o;
    }

    public void G() {
        this.f58841b.M0().L0();
    }

    public LiveData<LedInfoBean> H() {
        return this.f58848k;
    }

    public void I() {
        this.f58840a.G2().L0();
    }

    public LiveData<IoTPlugDevice> J() {
        return this.f58840a.x2();
    }

    public void K() {
        this.f58840a.I2().L0();
    }

    public LiveData<PowerProtectionConfig> L() {
        return this.f58840a.J2();
    }

    public LiveData<zy.n<Void>> M() {
        return this.f58847i;
    }

    public void N(String str) {
        uo.n.C(this.f58845f.getValue());
        this.f58843d.q(str).R0(jf0.a.c()).G(new e()).E(new d()).L0();
    }

    public void o(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f58843d.f(arrayList).l(new g()).m(new f()).C();
    }

    public LiveData<zy.n<CloudResult<Void>>> w() {
        return this.f58846g;
    }

    public LiveData<BaseALIoTDevice> y() {
        return this.f58845f;
    }

    public int z(List<GroupInfo> list, String str) {
        int i11 = 0;
        if (!list.isEmpty() && !TextUtils.isEmpty(str)) {
            BaseALIoTDevice baseALIoTDeviceS1 = this.f58842c.s1(str);
            if (baseALIoTDeviceS1 == null) {
                return 0;
            }
            String deviceId = baseALIoTDeviceS1.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                return 0;
            }
            Iterator<GroupInfo> it = list.iterator();
            while (it.hasNext()) {
                List<String> thingNames = it.next().getThingNames();
                if (thingNames != null && !thingNames.isEmpty() && thingNames.contains(deviceId)) {
                    i11++;
                }
            }
        }
        return i11;
    }
}
