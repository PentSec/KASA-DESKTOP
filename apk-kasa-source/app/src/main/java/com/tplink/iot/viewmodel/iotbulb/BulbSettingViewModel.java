package com.tplink.iot.viewmodel.iotbulb;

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
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.OnOffGraduallyBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BulbSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BulbRepository f58568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HomeRepository f58569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPIoTClientManager f58570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GroupRepository f58571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FamilyManagerRepository f58572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediatorLiveData<BaseALIoTDevice> f58573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediatorLiveData<IoTBulbDevice> f58574g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<n<CloudResult<Void>>> f58575i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<n<Void>> f58576k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MediatorLiveData<n<RoomBean>> f58578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediatorLiveData<List<GroupInfo>> f58579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f58580r;

    class a implements Observer<List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f58581a;

        a(ThingContext thingContext) {
            this.f58581a = thingContext;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            BulbSettingViewModel.this.f58573f.postValue(BulbSettingViewModel.this.v(this.f58581a.getDeviceIdMD5(), list));
        }
    }

    class b implements Observer<IoTBulbDevice> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            BulbSettingViewModel.this.f58574g.postValue(ioTBulbDevice);
        }
    }

    class c implements Observer<List<GroupInfo>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<GroupInfo> list) {
            BulbSettingViewModel.this.f58579q.postValue(list);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                BulbSettingViewModel.this.f58576k.postValue(new n(((CloudException) th2).getErrCode(), null));
            } else {
                BulbSettingViewModel.this.f58576k.postValue(new n(1, null));
            }
        }
    }

    class e implements df0.g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            BulbSettingViewModel.this.f58576k.postValue(new n(0, null));
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                BulbSettingViewModel.this.f58575i.postValue(new n(((CloudException) th2).getErrCode(), null));
            } else {
                BulbSettingViewModel.this.f58575i.postValue(new n(1, null));
            }
        }
    }

    class g implements df0.a {
        g() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BulbSettingViewModel.this.f58575i.postValue(new n(0, null));
        }
    }

    public BulbSettingViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58573f = new MediatorLiveData<>();
        this.f58574g = new MediatorLiveData<>();
        this.f58575i = new MutableLiveData<>();
        this.f58576k = new MutableLiveData<>();
        this.f58577o = new SingleLiveEvent<>();
        this.f58578p = new MediatorLiveData<>();
        this.f58579q = new MediatorLiveData<>();
        this.f58568a = (BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, BulbRepository.class);
        this.f58570c = (TPIoTClientManager) s7.b.a(thingContext.getAccountContext(), TPIoTClientManager.class);
        this.f58572e = (FamilyManagerRepository) s7.b.a(thingContext.getAccountContext(), FamilyManagerRepository.class);
        this.f58571d = (GroupRepository) s7.b.a(thingContext.getAccountContext(), GroupRepository.class);
        this.f58569b = (HomeRepository) s7.b.a(thingContext.getAccountContext(), HomeRepository.class);
        this.f58580r = tq.b.d(thingContext.getIoTDevice());
        this.f58573f.addSource(this.f58570c.Q0(), new a(thingContext));
        this.f58574g.addSource(this.f58568a.a2(), new b());
        this.f58579q.addSource(this.f58571d.J(), new c());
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

    public LiveData<IoTBulbDevice> A() {
        return this.f58574g;
    }

    public int B(List<GroupInfo> list, String str) {
        int i11 = 0;
        if (!list.isEmpty() && !TextUtils.isEmpty(str)) {
            BaseALIoTDevice baseALIoTDeviceS1 = this.f58570c.s1(str);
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

    public String C() {
        return (this.f58568a.getIoTDeviceContext() == null || this.f58568a.getIoTDeviceContext().getIoTDevice() == null) ? "" : this.f58568a.getIoTDeviceContext().getIoTDevice().getDeviceName();
    }

    public void D() {
        this.f58568a.getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    public void E() {
        this.f58568a.getFirmwareLatestInfo().L0();
    }

    public LiveData<ThingFirmware> F() {
        return this.f58568a.getFirmwareLatestInfoData();
    }

    public MediatorLiveData<List<GroupInfo>> G() {
        return this.f58579q;
    }

    public void H() {
        this.f58568a.g2().L0();
    }

    public LiveData<OnOffGraduallyBean> I() {
        return this.f58568a.h2();
    }

    public void J() {
        this.f58568a.Y1().L0();
    }

    public LiveData<n<Void>> K() {
        return this.f58576k;
    }

    public void L(List<Integer> list) {
        this.f58568a.y2(list).C();
    }

    public void M(DefaultStatesBean defaultStatesBean) {
        this.f58568a.z2(defaultStatesBean).C();
    }

    public void N(boolean z11) {
        this.f58568a.D2(new OnOffGraduallyBean(z11)).L0();
    }

    public void O(String str) {
        uo.n.C(this.f58573f.getValue());
        this.f58569b.q(str).R0(jf0.a.c()).G(new e()).E(new d()).L0();
    }

    public void o(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f58569b.f(arrayList).l(new g()).m(new f()).C();
    }

    public LiveData<n<CloudResult<Void>>> w() {
        return this.f58575i;
    }

    public LiveData<BaseALIoTDevice> y() {
        return this.f58573f;
    }

    public LiveData<List<Integer>> z() {
        return this.f58568a.X1();
    }
}
