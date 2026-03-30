package com.tplink.iot.viewmodel.quicksetup.bulb;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libcommonapi.repository.QuickSetupCloudRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripQuickSetupRepository;
import com.tplink.libtapoiotapi.repository.parent.QuickSetupRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripQuickSetupRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.LoginAccountParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupExtraInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.UserNameParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.QuickDiscoveryRepository;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.TSSRepository;
import com.tplink.libutility.enumerate.EnumDeviceType;
import io.reactivex.subjects.ReplaySubject;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class BulbQuickSetupViewModel extends AndroidViewModel {
    private boolean A;
    private boolean B;
    private String H;
    private String I;

    @Nullable
    private List<String> L;
    private int M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupRepository f61856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPIoTClientManager f61857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupCloudRepository f61858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FamilyManagerRepository f61859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickDiscoveryRepository f61860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PowerStripQuickSetupRepository f61861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SwitchStripQuickSetupRepository f61862g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<zy.n<QuickSetupComponentResult>> f61863i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediatorLiveData<zy.n<List<WirelessScanInfoBean>>> f61864k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediatorLiveData<zy.n<QuickSetupInfoResult>> f61865o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MediatorLiveData<zy.n<InheritInfoResult>> f61866p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediatorLiveData<zy.n<Boolean>> f61867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MediatorLiveData<zy.n<Boolean>> f61868r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MutableLiveData<Integer> f61869s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MutableLiveData<zy.n<Boolean>> f61870v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private io.reactivex.disposables.b f61871w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private io.reactivex.disposables.b f61872x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private io.reactivex.disposables.b f61873y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ReplaySubject<Integer> f61874z;

    class a implements df0.n<Throwable> {
        a() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (!BulbQuickSetupViewModel.this.H0(th2)) {
                return false;
            }
            BulbQuickSetupViewModel.this.f61857b.J0(BulbQuickSetupViewModel.this.f61856a.getIoTDeviceContext().getDeviceIdMD5());
            return true;
        }
    }

    class a0 implements df0.g<zy.n<Boolean>> {
        a0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(zy.n<Boolean> nVar) throws Exception {
            qb0.a.e("findDeviceByCloud doOnNext");
            BulbQuickSetupViewModel.this.d0();
        }
    }

    class b implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ QuickSetupInfoParams f61877a;

        b(QuickSetupInfoParams quickSetupInfoParams) {
            this.f61877a = quickSetupInfoParams;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BulbQuickSetupViewModel.this.n1(this.f61877a);
        }
    }

    class b0 implements df0.n<zy.n<Boolean>> {
        b0() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(zy.n<Boolean> nVar) throws Exception {
            return nVar.a().booleanValue();
        }
    }

    class c implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ QuickSetupInfoParams f61880a;

        c(QuickSetupInfoParams quickSetupInfoParams) {
            this.f61880a = quickSetupInfoParams;
        }

        @Override // df0.a
        public void run() throws Exception {
            BulbQuickSetupViewModel.this.n1(this.f61880a);
        }
    }

    class c0 implements ze0.s<zy.n<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61882a;

        c0(String str) {
            this.f61882a = str;
        }

        @Override // ze0.s
        public void subscribe(ze0.r<zy.n<Boolean>> rVar) throws Exception {
            BulbQuickSetupViewModel.this.g0(this.f61882a, rVar);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof TimeoutException) {
                qb0.a.b("matter--setQsInfo TimeoutException");
                BulbQuickSetupViewModel.this.f61865o.postValue(new zy.n(2, null));
            } else {
                qb0.a.b("matter--setQsInfo TMP_ERROR_COMMON_FAIL");
                BulbQuickSetupViewModel.this.f61865o.postValue(new zy.n(1, null));
            }
        }
    }

    class d0 implements df0.g<i80.a> {
        d0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (!aVar.d() || aVar.c() == null) {
                return;
            }
            BulbQuickSetupViewModel.this.f61856a = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(aVar.c(), QuickSetupRepository.class);
        }
    }

    class e implements df0.g<QuickSetupInfoResult> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(QuickSetupInfoResult quickSetupInfoResult) throws Exception {
            qb0.a.b("matter--setQsInfo TMP_ERROR_SUCCESS");
            BulbQuickSetupViewModel.this.f61865o.postValue(new zy.n(0, quickSetupInfoResult));
        }
    }

    class e0 implements df0.g<Throwable> {
        e0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.e("getQsComponent doOnError");
            BulbQuickSetupViewModel.this.f61863i.postValue(new zy.n(1, null));
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BulbQuickSetupViewModel.this.f61866p.postValue(new zy.n(1, null));
        }
    }

    class f0 implements df0.g<QuickSetupComponentResult> {
        f0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(QuickSetupComponentResult quickSetupComponentResult) throws Exception {
            qb0.a.e("getQsComponent doOnNext");
            BulbQuickSetupViewModel.this.f61863i.postValue(new zy.n(0, quickSetupComponentResult));
        }
    }

    class g implements df0.g<InheritInfoResult> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InheritInfoResult inheritInfoResult) throws Exception {
            BulbQuickSetupViewModel.this.f61866p.postValue(new zy.n(0, inheritInfoResult));
        }
    }

    class g0 implements df0.n<Throwable> {
        g0() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (!BulbQuickSetupViewModel.this.H0(th2)) {
                return false;
            }
            m0.b("getQsComponent  try again and enable before");
            BulbQuickSetupViewModel.this.f61857b.J0(BulbQuickSetupViewModel.this.f61856a.getIoTDeviceContext().getDeviceIdMD5());
            return true;
        }
    }

    class h implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InheritInfoParams f61892a;

        h(InheritInfoParams inheritInfoParams) {
            this.f61892a = inheritInfoParams;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BulbQuickSetupViewModel.this.f61867q.postValue(new zy.n(1, Boolean.valueOf(this.f61892a.isInherit())));
        }
    }

    class h0 implements df0.g<Throwable> {
        h0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BulbQuickSetupViewModel.this.f61864k.postValue(new zy.n(1, null));
        }
    }

    class i implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InheritInfoParams f61895a;

        i(InheritInfoParams inheritInfoParams) {
            this.f61895a = inheritInfoParams;
        }

        @Override // df0.a
        public void run() throws Exception {
            BulbQuickSetupViewModel.this.f61867q.postValue(new zy.n(0, Boolean.valueOf(this.f61895a.isInherit())));
        }
    }

    class i0 implements df0.g<List<WirelessScanInfoBean>> {
        i0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<WirelessScanInfoBean> list) throws Exception {
            BulbQuickSetupViewModel.this.f61864k.postValue(new zy.n(0, list));
        }
    }

    class j implements df0.g<Throwable> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.e("setQuickSetupDeviceInfo fail");
            BulbQuickSetupViewModel.this.f61868r.postValue(new zy.n(1, null));
        }
    }

    class k implements df0.g<i80.a> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.d() && (aVar.c() instanceof ThingContext)) {
                BulbQuickSetupViewModel.this.f61856a = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(aVar.c(), QuickSetupRepository.class);
            }
        }
    }

    class l implements df0.a {
        l() {
        }

        @Override // df0.a
        public void run() throws Exception {
            qb0.a.e("setQuickSetupDeviceInfo success");
            BulbQuickSetupViewModel.this.f61868r.postValue(new zy.n(0, Boolean.TRUE));
        }
    }

    class m implements df0.l<i80.a, ze0.t<List<ComponentBean>>> {
        m() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<List<ComponentBean>> apply(i80.a aVar) throws Exception {
            return (aVar.d() && (aVar.c() instanceof ThingContext)) ? BulbQuickSetupViewModel.this.m0(aVar.c()) : ze0.q.h0(new ArrayList());
        }
    }

    class n implements df0.l<i80.a, i80.a> {
        n() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i80.a apply(i80.a aVar) throws Exception {
            if (aVar.d() && (aVar.c() instanceof ThingContext)) {
                BulbQuickSetupViewModel.this.f61856a = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(aVar.c(), QuickSetupRepository.class);
            }
            return aVar;
        }
    }

    class o implements df0.g<Throwable> {
        o() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            m0.b("get component fail");
        }
    }

    class p implements df0.l<ze0.q<Throwable>, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f61904a;

        class a implements df0.l<Throwable, ze0.t<Boolean>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<Boolean> apply(Throwable th2) throws Exception {
                if (BulbQuickSetupViewModel.this.M >= 2) {
                    return ze0.q.L(th2);
                }
                if (!BulbQuickSetupViewModel.this.H0(th2)) {
                    return ze0.q.L(th2);
                }
                m0.b("try to enable transport");
                BulbQuickSetupViewModel.F(BulbQuickSetupViewModel.this);
                BulbQuickSetupViewModel.this.f61857b.I0(p.this.f61904a.getDeviceIdMD5());
                return ze0.q.h0(Boolean.TRUE).q(5L, TimeUnit.SECONDS);
            }
        }

        p(ThingContext thingContext) {
            this.f61904a = thingContext;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(ze0.q<Throwable> qVar) throws Exception {
            return qVar.P(new a());
        }
    }

    class q implements df0.g<IoTDataWrapper<LocalIoTBaseDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f61908b;

        q(String str, String str2) {
            this.f61907a = str;
            this.f61908b = str2;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(IoTDataWrapper<LocalIoTBaseDevice> ioTDataWrapper) throws Exception {
            if (ioTDataWrapper.getData() == null || TextUtils.isEmpty(ioTDataWrapper.getData().getDeviceId())) {
                return;
            }
            qb0.a.e("setDeviceFamilyAndRoom2Cloud getDeviceId");
            BulbQuickSetupViewModel.this.g1(this.f61907a, this.f61908b, ioTDataWrapper.getData().getDeviceId());
        }
    }

    class r implements df0.g<Integer> {
        r() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) throws Exception {
            qb0.a.e("findDeviceByTDPAndCloud doOnNext clearAllDisposable. findType: " + num);
            BulbQuickSetupViewModel.this.a0();
            BulbQuickSetupViewModel.this.f61869s.postValue(num);
        }
    }

    class s implements df0.g<zy.n<Boolean>> {
        s() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(zy.n<Boolean> nVar) throws Exception {
            if (nVar == null || nVar.b() != 0) {
                BulbQuickSetupViewModel.this.X0();
            } else {
                BulbQuickSetupViewModel.this.q1(nVar.a().booleanValue());
            }
        }
    }

    class t implements df0.g<Throwable> {
        t() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BulbQuickSetupViewModel.this.q1(false);
        }
    }

    class u implements df0.l<Boolean, ze0.t<zy.n<Boolean>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f61913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f61914b;

        u(boolean z11, boolean z12) {
            this.f61913a = z11;
            this.f61914b = z12;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<zy.n<Boolean>> apply(Boolean bool) throws Exception {
            return !bool.booleanValue() ? ze0.q.h0(new zy.n(1, Boolean.FALSE)) : this.f61913a ? ze0.q.h0(new zy.n(0, Boolean.FALSE)) : BulbQuickSetupViewModel.this.u0(this.f61914b);
        }
    }

    class v implements df0.g<i80.a> {
        v() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.d() && (aVar.c() instanceof ThingContext)) {
                BulbQuickSetupViewModel.this.f61856a = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(aVar.c(), QuickSetupRepository.class);
            }
        }
    }

    class w implements df0.l<List<ComponentBean>, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61917a;

        w(String str) {
            this.f61917a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(List<ComponentBean> list) throws Exception {
            if (list.isEmpty()) {
                qb0.a.e("BulbQuickSetupViewModel tdpFindDevice error, componentBeans.isEmpty");
                return ze0.q.h0(Boolean.FALSE);
            }
            boolean z11 = false;
            boolean z12 = false;
            for (ComponentBean componentBean : list) {
                if (!z11 && componentBean != null && EnumIoTComponent.CHILD_DEVICE == componentBean.getId() && componentBean.getVersion() > 0) {
                    z11 = true;
                }
                if (!z12 && componentBean != null && EnumIoTComponent.CONTROL_CHILD == componentBean.getId() && componentBean.getVersion() > 0) {
                    z12 = true;
                }
                if (z11 && z12) {
                    break;
                }
            }
            return (z11 && z12) ? BulbQuickSetupViewModel.this.f61857b.n1(this.f61917a).a0(BulbQuickSetupViewModel.this.f61857b.s1(this.f61917a)) : ze0.q.h0(Boolean.TRUE);
        }
    }

    class x implements df0.l<Boolean, ze0.t<List<ComponentBean>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61919a;

        x(String str) {
            this.f61919a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<List<ComponentBean>> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? BulbQuickSetupViewModel.this.c1(this.f61919a) : ze0.q.h0(new ArrayList());
        }
    }

    class y implements df0.l<InheritInfoResult, zy.n<Boolean>> {
        y() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public zy.n<Boolean> apply(InheritInfoResult inheritInfoResult) throws Exception {
            return new zy.n<>(0, Boolean.valueOf(inheritInfoResult != null && inheritInfoResult.isInheritStatus()));
        }
    }

    class z implements df0.g<Throwable> {
        z() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.e("findDeviceByCloud doOnError");
            BulbQuickSetupViewModel.this.V0(548);
        }
    }

    public BulbQuickSetupViewModel(@NonNull Application application) {
        super(application);
        this.f61863i = new MediatorLiveData<>();
        this.f61864k = new MediatorLiveData<>();
        this.f61865o = new MediatorLiveData<>();
        this.f61866p = new MediatorLiveData<>();
        this.f61867q = new MediatorLiveData<>();
        this.f61868r = new MediatorLiveData<>();
        this.f61869s = new MutableLiveData<>();
        this.f61870v = new MutableLiveData<>();
        this.H = EnumDeviceType.TAPO_BULB.getDeviceType();
        this.I = null;
        this.L = null;
        F0();
    }

    static /* synthetic */ int F(BulbQuickSetupViewModel bulbQuickSetupViewModel) {
        int i11 = bulbQuickSetupViewModel.M;
        bulbQuickSetupViewModel.M = i11 + 1;
        return i11;
    }

    private void F0() {
        this.f61857b = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.f61859d = (FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class);
        this.f61858c = (QuickSetupCloudRepository) s7.b.a(u10.a.g(), QuickSetupCloudRepository.class);
        this.f61860e = (QuickDiscoveryRepository) s7.b.a(u10.a.g(), QuickDiscoveryRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H0(Throwable th2) {
        return (th2 instanceof ConnectException) || (th2 instanceof IoTTransportException) || (th2 instanceof TimeoutException) || (th2 instanceof InterruptedIOException);
    }

    private boolean I0(QuickSetupInfoBundle quickSetupInfoBundle) {
        return quickSetupInfoBundle != null && com.tplink.iot.view.quicksetup.base.j.F(quickSetupInfoBundle.getComponentResult()) > 0;
    }

    private boolean J0() {
        return g80.y.d(getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t K0(String str, Long l11) throws Exception {
        return e0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean L0(zy.n nVar, ze0.r rVar) throws Exception {
        boolean zBooleanValue = ((Boolean) nVar.a()).booleanValue();
        if (zBooleanValue) {
            rVar.onComplete();
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M0(zy.n nVar, ze0.r rVar, Boolean bool) throws Exception {
        nVar.c(Boolean.valueOf(bool != null && bool.booleanValue()));
        rVar.onNext(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List N0(ThingContext thingContext, IoTDataWrapper ioTDataWrapper, List list) throws Exception {
        if (ioTDataWrapper.getData() != null) {
            this.I = ((LocalIoTBaseDevice) ioTDataWrapper.getData()).getDeviceId();
            if (thingContext.getIoTDevice() != null) {
                LocalIoTBaseDevice localIoTBaseDevice = (LocalIoTBaseDevice) ioTDataWrapper.getData();
                localIoTBaseDevice.setComponents(list);
                thingContext.getIoTDevice().setLocalIoTDevice(localIoTBaseDevice);
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(List list) throws Exception {
        if (this.L == null) {
            this.L = new ArrayList();
        }
        this.L.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.L.add(((IoTPowerStripDevice) it.next()).getDeviceId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0() throws Exception {
        this.f61870v.postValue(new zy.n<>(0, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0(Throwable th2) throws Exception {
        this.f61870v.postValue(new zy.n<>(1, Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(Throwable th2) throws Exception {
        this.f61870v.postValue(new zy.n<>(1, Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(List list) throws Exception {
        if (this.L == null) {
            this.L = new ArrayList();
        }
        this.L.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.L.add(((IoTWiFiSwitchDevice) it.next()).getDeviceId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0() throws Exception {
        this.f61870v.postValue(new zy.n<>(0, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean U0(Long l11) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(int i11) {
        this.B = true;
        W0(i11);
    }

    private void W0(int i11) {
        ReplaySubject<Integer> replaySubject;
        if (!this.A || !this.B || (replaySubject = this.f61874z) == null || replaySubject.t1()) {
            return;
        }
        this.f61874z.onNext(0);
        this.f61874z.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0() {
        this.A = true;
        W0(543);
    }

    private void b0() {
        io.reactivex.disposables.b bVar = this.f61872x;
        if (bVar != null && !bVar.isDisposed()) {
            this.f61872x.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f61873y;
        if (bVar2 == null || bVar2.isDisposed()) {
            return;
        }
        this.f61873y.dispose();
    }

    private void c0() {
        io.reactivex.disposables.b bVar = this.f61871w;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f61871w.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<List<ComponentBean>> c1(String str) {
        return this.f61857b.g3(AppContext.f64084c, 180, str).o0(bf0.a.a()).i0(new n()).P(new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        this.B = true;
        k0(3);
    }

    private ze0.q<Boolean> e0(String str) {
        return this.f61858c.i(str);
    }

    private ze0.q<Boolean> f0(final String str) {
        return ze0.q.f1(10L, TimeUnit.SECONDS).P(new df0.l() { // from class: az.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f905a.K0(str, (Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(String str, final ze0.r<zy.n<Boolean>> rVar) {
        final zy.n nVar = new zy.n(0, Boolean.FALSE);
        ze0.q<Boolean> qVarG = f0(str).w0(new df0.e() { // from class: az.i
            @Override // df0.e
            public final boolean a() {
                return BulbQuickSetupViewModel.L0(nVar, rVar);
            }
        }).G(new df0.g() { // from class: az.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                BulbQuickSetupViewModel.M0(nVar, rVar, (Boolean) obj);
            }
        });
        Objects.requireNonNull(rVar);
        this.f61873y = qVarG.E(new com.tplink.iot.Utils.iot.f(rVar)).R0(jf0.a.c()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void g1(String str, String str2, String str3) {
        String id2;
        boolean z11;
        Iterator<RoomInfo> it = n0().iterator();
        while (true) {
            if (!it.hasNext()) {
                id2 = null;
                z11 = true;
                break;
            } else {
                RoomInfo next = it.next();
                if (TextUtils.equals(next.getName(), str2)) {
                    id2 = next.getId();
                    z11 = false;
                    break;
                }
            }
        }
        this.f61859d.j1(str3, str, id2, str2, z11, true).C();
    }

    private ze0.q<zy.n<Boolean>> h0(String str) {
        return ze0.q.o(new c0(str));
    }

    private void i0(String str) {
        if (this.f61856a == null) {
            V0(546);
        } else {
            this.f61872x = h0(str).N(new b0()).c1(150L, TimeUnit.SECONDS).G(new a0()).E(new z()).L0();
        }
    }

    private void k0(int i11) {
        ReplaySubject<Integer> replaySubject = this.f61874z;
        if (replaySubject == null || replaySubject.t1()) {
            return;
        }
        this.f61874z.onNext(Integer.valueOf(i11));
        this.f61874z.onComplete();
        if (!this.A) {
            c0();
        }
        if (this.B) {
            return;
        }
        b0();
    }

    private String l0() {
        TCAccountBean tCAccountBeanE;
        return (u10.a.g() == null || u10.a.g().e() == null || (tCAccountBeanE = u10.a.g().e()) == null || tCAccountBeanE.getCloudUserName() == null) ? "" : tCAccountBeanE.getCloudUserName();
    }

    private void l1(InheritInfoParams inheritInfoParams, QuickSetupInfoParams quickSetupInfoParams) {
        QuickSetupRepository quickSetupRepository = this.f61856a;
        if (quickSetupRepository == null) {
            this.f61865o.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.U1(inheritInfoParams).H(10L, TimeUnit.SECONDS).u(bf0.a.a()).l(new c(quickSetupInfoParams)).m(new b(quickSetupInfoParams)).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<List<ComponentBean>> m0(final ThingContext thingContext) {
        this.M = 0;
        QuickSetupRepository quickSetupRepository = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, QuickSetupRepository.class);
        return ze0.q.m1(quickSetupRepository.M1(), quickSetupRepository.getComponentNegotiation(), new df0.c() { // from class: az.h
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f899a.N0(thingContext, (IoTDataWrapper) obj, (List) obj2);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).D0(new p(thingContext)).E(new o());
    }

    private DeviceTimeParams m1(DeviceTimeParams deviceTimeParams, QuickSetupInfoBundle quickSetupInfoBundle) {
        if (I0(quickSetupInfoBundle)) {
            Integer longitude = quickSetupInfoBundle.getLongitude();
            Integer latitude = quickSetupInfoBundle.getLatitude();
            qb0.a.b("matter--setLongitudeAndLatitude longitude:" + longitude + " latitude:" + latitude);
            if (com.tplink.iot.view.quicksetup.base.j.V(longitude, latitude)) {
                deviceTimeParams.setLongitude(longitude);
                deviceTimeParams.setLatitude(latitude);
            }
        }
        return deviceTimeParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void n1(QuickSetupInfoParams quickSetupInfoParams) {
        QuickSetupRepository quickSetupRepository = this.f61856a;
        if (quickSetupRepository == null) {
            this.f61865o.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.W1(quickSetupInfoParams).c1(15L, TimeUnit.SECONDS).G(new e()).E(new d()).L0();
        }
    }

    private void p1(String str, boolean z11, boolean z12) {
        this.f61871w = ze0.q.h0(Boolean.valueOf(J0())).P(new x(str)).P(new w(str)).P(new u(z11, z12)).o0(bf0.a.a()).N0(new s(), new t());
    }

    private String q0() {
        QuickSetupRepository quickSetupRepository = this.f61856a;
        if (quickSetupRepository != null && quickSetupRepository.getIoTDeviceContext() != null && this.f61856a.getIoTDeviceContext().getIoTDevice() != null) {
            String deviceId = this.f61856a.getIoTDeviceContext().getIoTDevice().getDeviceId();
            if (!TextUtils.isEmpty(deviceId)) {
                return deviceId;
            }
        }
        return this.I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1(boolean z11) {
        this.A = true;
        k0(z11 ? 1 : 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<zy.n<Boolean>> u0(boolean z11) {
        ze0.q<InheritInfoResult> qVarK1;
        if (z11) {
            qVarK1 = this.f61856a.L1(new UserNameParams(l0()));
        } else {
            qVarK1 = this.f61856a.K1();
        }
        return qVarK1.i0(new y());
    }

    public LiveData<zy.n<Boolean>> A0() {
        return this.f61868r;
    }

    public LiveData<zy.n<QuickSetupInfoResult>> B0() {
        return this.f61865o;
    }

    public void C0() {
        SwitchStripQuickSetupRepository switchStripQuickSetupRepository = this.f61862g;
        if (switchStripQuickSetupRepository != null) {
            switchStripQuickSetupRepository.C1().z0(1L).G(new df0.g() { // from class: az.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f893a.S0((List) obj);
                }
            }).B(new df0.a() { // from class: az.c
                @Override // df0.a
                public final void run() throws Exception {
                    this.f894a.T0();
                }
            }).E(new df0.g() { // from class: az.d
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f895a.R0((Throwable) obj);
                }
            }).L0();
        } else {
            this.f61870v.postValue(new zy.n<>(1, Boolean.FALSE));
            qb0.a.e("Null PowerStripRepository");
        }
    }

    public void D0() {
        QuickSetupRepository quickSetupRepository = this.f61856a;
        if (quickSetupRepository == null) {
            this.f61864k.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.D1().A0(1L, new a()).G(new i0()).E(new h0()).L0();
        }
    }

    public LiveData<zy.n<List<WirelessScanInfoBean>>> E0() {
        return this.f61864k;
    }

    public void G0(String str) {
        this.f61856a = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, QuickSetupRepository.class);
    }

    public void X() {
        qb0.a.q("HomeSort", "addChildDevicesToCurrentFamilyCommonSortList deviceIds: " + this.L);
        List<String> list = this.L;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f61859d.U0(this.L);
    }

    public void Y() {
        String strQ0 = q0();
        qb0.a.q("HomeSort", "addDeviceToCurrentFamilyCommonSortList deviceId: " + strQ0);
        if (TextUtils.isEmpty(strQ0)) {
            return;
        }
        this.f61859d.U0(Collections.singletonList(strQ0));
    }

    public ze0.q<i80.a> Y0(EnumDeviceType enumDeviceType) {
        return this.f61857b.e3(AppContext.f64084c, 70, enumDeviceType.getDeviceType()).o0(bf0.a.a());
    }

    public QuickSetupInfoParams Z(Context context, WirelessInfoParams wirelessInfoParams, QuickSetupInfoBundle quickSetupInfoBundle) {
        String str;
        QuickSetupInfoParams quickSetupInfoParams = new QuickSetupInfoParams();
        quickSetupInfoParams.setWireless(wirelessInfoParams);
        quickSetupInfoParams.setTime(com.tplink.libbaseui.base.core.m.i() ? p0(quickSetupInfoBundle) : o0(quickSetupInfoBundle));
        LoginAccountParams loginAccountParams = new LoginAccountParams();
        String password = "";
        if (u10.a.g() == null || u10.a.g().e() == null) {
            str = "";
        } else {
            TCAccountBean tCAccountBeanE = u10.a.g().e();
            String cloudUserName = (tCAccountBeanE == null || tCAccountBeanE.getCloudUserName() == null) ? "" : tCAccountBeanE.getCloudUserName();
            if (tCAccountBeanE != null && tCAccountBeanE.getPassword() != null) {
                password = tCAccountBeanE.getPassword();
            }
            str = password;
            password = cloudUserName;
        }
        loginAccountParams.setUsername(password);
        loginAccountParams.setPassword(str);
        quickSetupInfoParams.setAccount(loginAccountParams);
        QuickSetupExtraInfoParams quickSetupExtraInfoParams = new QuickSetupExtraInfoParams();
        quickSetupExtraInfoParams.setSpecs(ix.a.a(context));
        quickSetupInfoParams.setExtraInfo(quickSetupExtraInfoParams);
        return quickSetupInfoParams;
    }

    public void Z0(String str) {
        ((TSSRepository) s7.b.a(u10.a.g(), TSSRepository.class)).v(str);
    }

    public void a0() {
        c0();
        b0();
    }

    public void a1(String str) {
        qb0.a.q("QuickDiscovery", "removeDiscoveryDeviceIfNeeded deviceIdMD5: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f61860e.v(str);
    }

    public ze0.q<Boolean> b1() {
        g80.y.a(AppContext.f64084c);
        return ze0.q.f1(5L, TimeUnit.SECONDS).o0(bf0.a.a()).i0(new df0.l() { // from class: az.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return BulbQuickSetupViewModel.U0((Long) obj);
            }
        });
    }

    public ze0.q<i80.a> d1(EnumDeviceType enumDeviceType) {
        return this.f61857b.e3(AppContext.f64084c, 70, enumDeviceType.getDeviceType()).o0(bf0.a.a()).G(new v());
    }

    public ze0.q<i80.a> e1(String str, EnumDeviceType enumDeviceType) {
        return this.f61857b.f3(AppContext.f64084c, str, 70, enumDeviceType.getDeviceType()).o0(bf0.a.a()).G(new k());
    }

    public ze0.q<i80.a> f1(String str) {
        return this.f61857b.h3(AppContext.f64084c, 70, str).o0(bf0.a.a()).G(new d0());
    }

    @SuppressLint({"CheckResult"})
    public void h1(String str) {
        String id2 = this.f61857b.i1() != null ? this.f61857b.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str)) {
            qb0.a.e("setDeviceFamilyAndRoom2Cloud return");
            return;
        }
        String strQ0 = q0();
        if (TextUtils.isEmpty(strQ0)) {
            qb0.a.e("setDeviceFamilyAndRoom2Cloud TDP find");
            this.f61856a.M1().M0(new q(id2, str));
        } else {
            qb0.a.e("setDeviceFamilyAndRoom2Cloud cloud find");
            g1(id2, str, strQ0);
        }
    }

    public void i1(String str) {
        this.H = ix.b.l(str).getDeviceType();
    }

    public void j0(String str, boolean z11, boolean z12) {
        if (TextUtils.isEmpty(str)) {
            this.f61869s.postValue(0);
            return;
        }
        this.f61874z = ReplaySubject.x1();
        BaseALIoTDevice baseALIoTDeviceS1 = this.f61857b.s1(str);
        if (baseALIoTDeviceS1 instanceof ALIoTDevice) {
            ((ALIoTDevice) baseALIoTDeviceS1).setTDPDevice(null);
        }
        this.A = false;
        this.B = false;
        i0(str);
        p1(str, z11, z12);
        this.f61874z.c1(160L, TimeUnit.SECONDS).t0(0).G(new r()).L0();
    }

    public void j1(QuickSetupInfoBundle quickSetupInfoBundle, QuickSetupInfoParams quickSetupInfoParams) {
        if (this.f61856a == null) {
            this.f61865o.postValue(new zy.n<>(1, null));
        } else if (quickSetupInfoBundle.inNeedDisplayInherit()) {
            l1(new InheritInfoParams(quickSetupInfoBundle.isSelectFollowInherit()), quickSetupInfoParams);
        } else {
            n1(quickSetupInfoParams);
        }
    }

    public void k1(InheritInfoParams inheritInfoParams) {
        QuickSetupRepository quickSetupRepository = this.f61856a;
        if (quickSetupRepository == null) {
            this.f61867q.postValue(new zy.n<>(1, Boolean.valueOf(inheritInfoParams.isInherit())));
        } else {
            quickSetupRepository.U1(inheritInfoParams).u(bf0.a.a()).l(new i(inheritInfoParams)).m(new h(inheritInfoParams)).C();
        }
    }

    public List<RoomInfo> n0() {
        if (this.f61857b.i1() == null) {
            return null;
        }
        return this.f61857b.i1().getRooms();
    }

    public DeviceTimeParams o0(QuickSetupInfoBundle quickSetupInfoBundle) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        TimeZone timeZone = TimeZone.getDefault();
        return m1(new DeviceTimeParams(jCurrentTimeMillis, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID()), quickSetupInfoBundle);
    }

    public void o1(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, int i11) {
        if (this.f61856a == null) {
            qb0.a.e("setQuickSetupDeviceInfo");
            this.f61868r.postValue(new zy.n<>(1, null));
        } else {
            this.f61856a.V1(new QuickSetupDeviceInfoBean(quickSetupDeviceInfoBean.getNickname(), quickSetupDeviceInfoBean.getAvatar()), i11).l(new l()).m(new j()).C();
        }
    }

    public DeviceTimeParams p0(QuickSetupInfoBundle quickSetupInfoBundle) {
        String strJ = x7.i.u().i().a().j();
        qb0.a.b("matter--getDateTimeBeanKasaBuild timeZoneId:" + strJ);
        TimeZone timeZone = strJ == null ? TimeZone.getDefault() : TimeZone.getTimeZone(strJ);
        return m1(new DeviceTimeParams(System.currentTimeMillis() / 1000, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID()), quickSetupInfoBundle);
    }

    public MutableLiveData<Integer> r0() {
        return this.f61869s;
    }

    public void s0() {
        if (this.f61856a == null) {
            this.f61866p.postValue(new zy.n<>(1, null));
        } else {
            this.f61856a.L1(new UserNameParams(l0())).G(new g()).E(new f()).L0();
        }
    }

    public LiveData<zy.n<InheritInfoResult>> t0() {
        return this.f61866p;
    }

    public void v0() {
        PowerStripQuickSetupRepository powerStripQuickSetupRepository = this.f61861f;
        if (powerStripQuickSetupRepository != null) {
            powerStripQuickSetupRepository.C1().z0(1L).G(new df0.g() { // from class: az.e
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f896a.O0((List) obj);
                }
            }).B(new df0.a() { // from class: az.f
                @Override // df0.a
                public final void run() throws Exception {
                    this.f897a.P0();
                }
            }).E(new df0.g() { // from class: az.g
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f898a.Q0((Throwable) obj);
                }
            }).L0();
        } else {
            this.f61870v.postValue(new zy.n<>(1, Boolean.FALSE));
            qb0.a.e("Null PowerStripRepository");
        }
    }

    public MutableLiveData<zy.n<Boolean>> w0() {
        return this.f61870v;
    }

    public void x0() {
        QuickSetupRepository quickSetupRepository = this.f61856a;
        if (quickSetupRepository == null) {
            this.f61863i.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.O1().A0(2L, new g0()).G(new f0()).E(new e0()).L0();
        }
    }

    public LiveData<zy.n<QuickSetupComponentResult>> y0() {
        return this.f61863i;
    }

    public LiveData<zy.n<Boolean>> z0() {
        return this.f61867q;
    }

    public BulbQuickSetupViewModel(Application application, ThingContext thingContext) {
        super(application);
        this.f61863i = new MediatorLiveData<>();
        this.f61864k = new MediatorLiveData<>();
        this.f61865o = new MediatorLiveData<>();
        this.f61866p = new MediatorLiveData<>();
        this.f61867q = new MediatorLiveData<>();
        this.f61868r = new MediatorLiveData<>();
        this.f61869s = new MutableLiveData<>();
        this.f61870v = new MutableLiveData<>();
        this.H = EnumDeviceType.TAPO_BULB.getDeviceType();
        this.I = null;
        this.L = null;
        F0();
        this.f61856a = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, QuickSetupRepository.class);
        this.f61861f = (PowerStripQuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PowerStripQuickSetupRepository.class);
        this.f61862g = (SwitchStripQuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, SwitchStripQuickSetupRepository.class);
    }
}
