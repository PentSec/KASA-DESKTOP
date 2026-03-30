package com.tplink.iot.viewmodel.quicksetup;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libcommonapi.repository.QuickSetupCloudRepository;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotapi.repository.ble.TapoIoTBleRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripQuickSetupRepository;
import com.tplink.libtapoiotapi.repository.parent.QuickSetupRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripQuickSetupRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.IoTDeviceFeatureCache;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import io.reactivex.subjects.PublishSubject;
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
import ze0.r;

/* JADX INFO: loaded from: classes5.dex */
public class QuickSetupViewModel extends AndroidViewModel {
    private le0.b A;
    private int B;
    private String H;

    @Nullable
    private List<String> I;
    private MutableLiveData<zy.n<QuickSetupComponentResult>> L;
    private MutableLiveData<zy.n<List<WirelessScanInfoBean>>> M;
    private MutableLiveData<zy.n<QuickSetupInfoResult>> P;
    private MutableLiveData<zy.n<Boolean>> Q;
    private MediatorLiveData<zy.n<InheritInfoResult>> W;
    private MediatorLiveData<zy.n<Boolean>> X;
    private MutableLiveData<Boolean> Y;
    private final MutableLiveData<zy.n<Boolean>> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f61775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r10.d f61776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupRepository f61777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPIoTClientManager f61778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupCloudRepository f61779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TapoIoTBleRepository f61780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FamilyManagerRepository f61781g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PowerStripQuickSetupRepository f61782i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SwitchStripQuickSetupRepository f61783k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.disposables.b f61784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.reactivex.disposables.b f61785p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f61786p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private io.reactivex.disposables.b f61787q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private io.reactivex.disposables.b f61788r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.reactivex.disposables.b f61789s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private io.reactivex.disposables.b f61790v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private PublishSubject<Boolean> f61791w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f61792x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f61793y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f61794z;

    class a implements df0.l<i80.a, i80.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f61795a;

        a(boolean z11) {
            this.f61795a = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i80.a apply(i80.a aVar) throws Exception {
            if (aVar.d() && aVar.c() != null && !this.f61795a) {
                QuickSetupViewModel.this.f61777c = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(aVar.c(), QuickSetupRepository.class);
            }
            return aVar;
        }
    }

    class a0 implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61797a;

        a0(String str) {
            this.f61797a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return QuickSetupViewModel.this.f61779e.j(this.f61797a);
        }
    }

    class b implements df0.g<List<ComponentBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f61799a;

        b(ThingContext thingContext) {
            this.f61799a = thingContext;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<ComponentBean> list) throws Exception {
            QuickSetupViewModel.this.f61776b.P1(this.f61799a.getDeviceIdMD5(), xc0.b.i(new IoTDeviceFeatureCache(null, list)));
            if (this.f61799a.getIoTDevice() != null) {
                IoTPlugDevice ioTPlugDevice = new IoTPlugDevice();
                ioTPlugDevice.setComponents(list);
                this.f61799a.getIoTDevice().setLocalIoTDevice((LocalIoTBaseDevice) ioTPlugDevice);
            }
        }
    }

    class b0 implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61801a;

        b0(String str) {
            this.f61801a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            com.tplink.iot.view.quicksetup.base.j.j(new QuickSetupInfoBean(this.f61801a, 0L));
        }
    }

    class c implements df0.l<ze0.q<Throwable>, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f61803a;

        class a implements df0.l<Throwable, ze0.t<Boolean>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<Boolean> apply(Throwable th2) throws Exception {
                if (QuickSetupViewModel.this.f61786p0 >= 2) {
                    return ze0.q.L(th2);
                }
                if (!QuickSetupViewModel.this.R0(th2)) {
                    return ze0.q.L(th2);
                }
                qb0.a.f("QuickSetupViewModel", "enableAfterQuickSetupTransport");
                QuickSetupViewModel.Z(QuickSetupViewModel.this);
                QuickSetupViewModel.this.f61778d.I0(c.this.f61803a.getDeviceIdMD5());
                return ze0.q.h0(Boolean.TRUE).q(5L, TimeUnit.SECONDS);
            }
        }

        c(ThingContext thingContext) {
            this.f61803a = thingContext;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(ze0.q<Throwable> qVar) throws Exception {
            return qVar.P(new a());
        }
    }

    class c0 implements df0.g<IoTDataWrapper<LocalIoTBaseDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f61807b;

        c0(String str, String str2) {
            this.f61806a = str;
            this.f61807b = str2;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(IoTDataWrapper<LocalIoTBaseDevice> ioTDataWrapper) throws Exception {
            if (ioTDataWrapper.getData() == null || TextUtils.isEmpty(ioTDataWrapper.getData().getDeviceId())) {
                return;
            }
            QuickSetupViewModel.this.q1(this.f61806a, this.f61807b, ioTDataWrapper.getData().getDeviceId());
        }
    }

    class d implements df0.g<i80.a> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (!aVar.d() || aVar.c() == null) {
                return;
            }
            QuickSetupViewModel.this.f61777c = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(aVar.c(), QuickSetupRepository.class);
        }
    }

    class d0 implements df0.g<Throwable> {
        d0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.M.postValue(new zy.n(1, null));
        }
    }

    class e implements df0.g<i80.a> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (!aVar.d() || aVar.c() == null) {
                return;
            }
            QuickSetupViewModel.this.f61777c = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(aVar.c(), QuickSetupRepository.class);
        }
    }

    class e0 implements df0.g<List<WirelessScanInfoBean>> {
        e0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<WirelessScanInfoBean> list) throws Exception {
            QuickSetupViewModel.this.M.postValue(new zy.n(0, list));
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.W.postValue(new zy.n(1, null));
        }
    }

    class f0 implements df0.g<Throwable> {
        f0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof IoTException) {
                QuickSetupViewModel.this.P.postValue(new zy.n(((IoTException) th2).getErrCode(), null));
            } else {
                QuickSetupViewModel.this.P.postValue(new zy.n(1, null));
            }
        }
    }

    class g implements df0.g<InheritInfoResult> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InheritInfoResult inheritInfoResult) throws Exception {
            QuickSetupViewModel.this.W.postValue(new zy.n(0, inheritInfoResult));
        }
    }

    class g0 implements df0.g<QuickSetupInfoResult> {
        g0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(QuickSetupInfoResult quickSetupInfoResult) throws Exception {
            QuickSetupViewModel.this.H = quickSetupInfoResult.getDeviceId();
            QuickSetupViewModel.this.P.postValue(new zy.n(0, quickSetupInfoResult));
        }
    }

    class h implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InheritInfoParams f61817a;

        h(InheritInfoParams inheritInfoParams) {
            this.f61817a = inheritInfoParams;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.X.postValue(new zy.n(1, Boolean.valueOf(this.f61817a.isInherit())));
        }
    }

    class h0 implements df0.g<Throwable> {
        h0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.Q.postValue(new zy.n(1, null));
        }
    }

    class i implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InheritInfoParams f61820a;

        i(InheritInfoParams inheritInfoParams) {
            this.f61820a = inheritInfoParams;
        }

        @Override // df0.a
        public void run() throws Exception {
            QuickSetupViewModel.this.X.postValue(new zy.n(0, Boolean.valueOf(this.f61820a.isInherit())));
        }
    }

    class i0 implements df0.a {
        i0() {
        }

        @Override // df0.a
        public void run() throws Exception {
            QuickSetupViewModel.this.Q.postValue(new zy.n(0, Boolean.TRUE));
        }
    }

    class j implements df0.g<Boolean> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            QuickSetupViewModel.this.e0();
            QuickSetupViewModel.this.Y.postValue(Boolean.valueOf(bool != null && bool.booleanValue()));
        }
    }

    class j0 implements df0.l<i80.a, ze0.t<List<ComponentBean>>> {
        j0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<List<ComponentBean>> apply(i80.a aVar) throws Exception {
            return (!aVar.d() || aVar.c() == null) ? ze0.q.h0(new ArrayList()) : QuickSetupViewModel.this.x0(aVar.c());
        }
    }

    class k implements df0.g<Throwable> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.L.postValue(new zy.n(1, null));
        }
    }

    class l implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f61826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f61827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f61828c;

        l(boolean z11, String str, boolean z12) {
            this.f61826a = z11;
            this.f61827b = str;
            this.f61828c = z12;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                QuickSetupViewModel.this.x1();
            } else if (this.f61826a) {
                QuickSetupViewModel.this.k1();
            } else {
                QuickSetupViewModel.this.j1(this.f61827b, this.f61828c);
            }
        }
    }

    class m implements df0.g<Throwable> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.x1();
        }
    }

    class n implements df0.l<List<ComponentBean>, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61831a;

        n(String str) {
            this.f61831a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(List<ComponentBean> list) throws Exception {
            if (list.isEmpty()) {
                qb0.a.e("QuickSetupViewModel tdpFindDevice error, componentBeans.isEmpty");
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
            return (z11 && z12) ? QuickSetupViewModel.this.f61778d.n1(this.f61831a).a0(QuickSetupViewModel.this.f61778d.s1(this.f61831a)) : ze0.q.h0(Boolean.TRUE);
        }
    }

    class o implements df0.l<Boolean, ze0.t<List<ComponentBean>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f61834b;

        o(String str, boolean z11) {
            this.f61833a = str;
            this.f61834b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<List<ComponentBean>> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? QuickSetupViewModel.this.p1(this.f61833a, this.f61834b) : ze0.q.h0(new ArrayList());
        }
    }

    class p implements df0.g<Throwable> {
        p() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.g1(548);
            qb0.a.e("findDeviceByCloud doOnError 1111");
        }
    }

    class q implements df0.g<zy.n<Boolean>> {
        q() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(zy.n<Boolean> nVar) throws Exception {
            qb0.a.e("findDeviceByCloud doOnNext 2222");
            QuickSetupViewModel.this.h0();
        }
    }

    class r implements df0.n<zy.n<Boolean>> {
        r() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(zy.n<Boolean> nVar) throws Exception {
            return nVar.a().booleanValue();
        }
    }

    class s implements ze0.s<zy.n<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61839a;

        s(String str) {
            this.f61839a = str;
        }

        @Override // ze0.s
        public void subscribe(ze0.r<zy.n<Boolean>> rVar) throws Exception {
            QuickSetupViewModel.this.l0(this.f61839a, rVar);
        }
    }

    class t implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f61842b;

        t(String str, boolean z11) {
            this.f61841a = str;
            this.f61842b = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.f1(545, this.f61841a, this.f61842b);
        }
    }

    class u implements df0.g<CloudConnectStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f61845b;

        u(String str, boolean z11) {
            this.f61844a = str;
            this.f61845b = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudConnectStatus cloudConnectStatus) throws Exception {
            qb0.a.e("连云成功 status=" + cloudConnectStatus.getErrorCode());
            QuickSetupViewModel.this.d0(this.f61844a, this.f61845b);
        }
    }

    class v implements df0.g<QuickSetupComponentResult> {
        v() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(QuickSetupComponentResult quickSetupComponentResult) throws Exception {
            QuickSetupViewModel.this.L.postValue(new zy.n(0, quickSetupComponentResult));
        }
    }

    class w implements df0.n<CloudConnectStatus> {
        w() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(CloudConnectStatus cloudConnectStatus) throws Exception {
            return cloudConnectStatus != null && cloudConnectStatus.getErrorCode() == 0;
        }
    }

    class x implements df0.g<CloudConnectStatus> {
        x() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudConnectStatus cloudConnectStatus) throws Exception {
            qb0.a.e("status=" + cloudConnectStatus.getErrorCode());
        }
    }

    class y implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f61850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f61851b;

        y(boolean z11, String str) {
            this.f61850a = z11;
            this.f61851b = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!bool.booleanValue()) {
                QuickSetupViewModel.this.f1(547, this.f61851b, this.f61850a);
                return;
            }
            if (!this.f61850a) {
                QuickSetupViewModel.this.f61777c = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(this.f61851b, QuickSetupRepository.class);
            }
            QuickSetupViewModel.this.h0();
        }
    }

    class z implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f61854b;

        z(String str, boolean z11) {
            this.f61853a = str;
            this.f61854b = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QuickSetupViewModel.this.f1(548, this.f61853a, this.f61854b);
        }
    }

    public QuickSetupViewModel(@NonNull Application application) {
        super(application);
        this.f61775a = QuickSetupViewModel.class.getSimpleName();
        this.f61776b = r10.d.H0();
        this.B = 0;
        this.H = null;
        this.I = null;
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.W = new MediatorLiveData<>();
        this.X = new MediatorLiveData<>();
        this.Y = new MutableLiveData<>();
        this.Z = new MutableLiveData<>();
        P0();
    }

    @Nullable
    private String B0() {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        String deviceId = (quickSetupRepository == null || quickSetupRepository.getIoTDeviceContext() == null || this.f61777c.getIoTDeviceContext().getIoTDevice() == null) ? null : this.f61777c.getIoTDeviceContext().getIoTDevice().getDeviceId();
        return TextUtils.isEmpty(deviceId) ? this.H : deviceId;
    }

    private void P0() {
        this.f61778d = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.f61780f = (TapoIoTBleRepository) s7.b.a(u10.a.g(), TapoIoTBleRepository.class);
        this.f61781g = (FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class);
        this.f61779e = (QuickSetupCloudRepository) s7.b.a(u10.a.g(), QuickSetupCloudRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean R0(Throwable th2) {
        return (th2 instanceof ConnectException) || (th2 instanceof IoTTransportException) || (th2 instanceof TimeoutException) || (th2 instanceof InterruptedIOException);
    }

    private boolean S0() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t T0(String str, Long l11) throws Exception {
        return j0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean U0(zy.n nVar, ze0.r rVar) throws Exception {
        boolean zBooleanValue = ((Boolean) nVar.a()).booleanValue();
        if (zBooleanValue) {
            rVar.onComplete();
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V0(zy.n nVar, ze0.r rVar, Boolean bool) throws Exception {
        nVar.c(Boolean.valueOf(bool != null && bool.booleanValue()));
        rVar.onNext(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean W0(CloudConnectStatus cloudConnectStatus, ze0.r rVar) throws Exception {
        boolean z11 = cloudConnectStatus.getErrorCode() == 0;
        if (z11) {
            rVar.onComplete();
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X0(CloudConnectStatus cloudConnectStatus, ze0.r rVar, CloudConnectStateResult cloudConnectStateResult) throws Exception {
        if (cloudConnectStateResult == null) {
            cloudConnectStatus.setErrorCode(1);
            rVar.onNext(cloudConnectStatus);
            return;
        }
        int status = cloudConnectStateResult.getStatus();
        if (status == 0) {
            cloudConnectStatus.setErrorCode(0);
            rVar.onNext(cloudConnectStatus);
        } else if (status != 2) {
            cloudConnectStatus.setErrorCode(cloudConnectStateResult.getStatus());
            rVar.onNext(cloudConnectStatus);
        } else {
            cloudConnectStatus.setErrorCode(2);
            rVar.onNext(cloudConnectStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Y0(Long l11) throws Exception {
        return this.f61777c.F1();
    }

    static /* synthetic */ int Z(QuickSetupViewModel quickSetupViewModel) {
        int i11 = quickSetupViewModel.f61786p0;
        quickSetupViewModel.f61786p0 = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(List list) throws Exception {
        if (this.I == null) {
            this.I = new ArrayList();
        }
        this.I.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.I.add(((IoTPowerStripDevice) it.next()).getDeviceId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1() throws Exception {
        this.Z.postValue(new zy.n<>(0, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(Throwable th2) throws Exception {
        this.Z.postValue(new zy.n<>(1, Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1() throws Exception {
        this.Z.postValue(new zy.n<>(0, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(String str, boolean z11) {
        this.f61794z++;
        this.f61788r = ze0.q.h0(Boolean.TRUE).q(10L, TimeUnit.SECONDS).P(new a0(str)).N0(new y(z11, str), new z(str, z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d1(Throwable th2) throws Exception {
        this.Z.postValue(new zy.n<>(1, Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(List list) throws Exception {
        if (this.I == null) {
            this.I = new ArrayList();
        }
        this.I.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.I.add(((IoTWiFiSwitchDevice) it.next()).getDeviceId());
        }
    }

    private void f0() {
        io.reactivex.disposables.b bVar = this.f61788r;
        if (bVar != null && !bVar.isDisposed()) {
            this.f61788r.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f61787q;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f61787q.dispose();
        }
        io.reactivex.disposables.b bVar3 = this.f61785p;
        if (bVar3 != null && !bVar3.isDisposed()) {
            this.f61785p.dispose();
        }
        io.reactivex.disposables.b bVar4 = this.f61789s;
        if (bVar4 != null && !bVar4.isDisposed()) {
            this.f61789s.dispose();
        }
        io.reactivex.disposables.b bVar5 = this.f61790v;
        if (bVar5 == null || bVar5.isDisposed()) {
            return;
        }
        this.f61790v.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(int i11, String str, boolean z11) {
        this.f61793y = true;
        h1(i11, str, z11);
    }

    private void g0() {
        io.reactivex.disposables.b bVar = this.f61784o;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f61784o.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1(int i11) {
        this.f61793y = true;
        i1(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        this.f61793y = true;
        p0();
    }

    private void h1(int i11, String str, boolean z11) {
        PublishSubject<Boolean> publishSubject;
        this.B = i11;
        if (!this.f61792x || !this.f61793y || (publishSubject = this.f61791w) == null || publishSubject.t1()) {
            return;
        }
        if (this.f61794z <= 0) {
            d0(str, z11);
            return;
        }
        this.f61794z = 0;
        this.f61791w.onNext(Boolean.FALSE);
        this.f61791w.onComplete();
    }

    private void i0(String str) {
        ze0.q.h0(Boolean.TRUE).q(3L, TimeUnit.SECONDS).G(new b0(str)).L0();
    }

    private void i1(int i11) {
        PublishSubject<Boolean> publishSubject;
        if (!this.f61792x || !this.f61793y || (publishSubject = this.f61791w) == null || publishSubject.t1()) {
            return;
        }
        this.f61791w.onNext(Boolean.FALSE);
        this.f61791w.onComplete();
    }

    private ze0.q<Boolean> j0(String str) {
        return this.f61779e.i(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1(String str, boolean z11) {
        this.f61792x = true;
        h1(543, str, z11);
    }

    private ze0.q<Boolean> k0(final String str) {
        return ze0.q.f1(10L, TimeUnit.SECONDS).P(new df0.l() { // from class: zy.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f94029a.T0(str, (Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k1() {
        this.f61792x = true;
        i1(543);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(String str, final ze0.r<zy.n<Boolean>> rVar) {
        final zy.n nVar = new zy.n(0, Boolean.FALSE);
        ze0.q<Boolean> qVarG = k0(str).w0(new df0.e() { // from class: zy.k
            @Override // df0.e
            public final boolean a() {
                return QuickSetupViewModel.U0(nVar, rVar);
            }
        }).G(new df0.g() { // from class: zy.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                QuickSetupViewModel.V0(nVar, rVar, (Boolean) obj);
            }
        });
        Objects.requireNonNull(rVar);
        this.f61790v = qVarG.E(new com.tplink.iot.Utils.iot.f(rVar)).R0(jf0.a.c()).L0();
    }

    private ze0.q<zy.n<Boolean>> m0(String str) {
        return ze0.q.o(new s(str));
    }

    private void n0(String str) {
        if (this.f61777c == null) {
            g1(546);
        } else {
            this.f61789s = m0(str).N(new r()).c1(110L, TimeUnit.SECONDS).G(new q()).E(new p()).L0();
        }
    }

    private void n1() {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository == null) {
            return;
        }
        quickSetupRepository.closeDeviceBLE().C();
    }

    private void p0() {
        PublishSubject<Boolean> publishSubject = this.f61791w;
        if (publishSubject == null || publishSubject.t1()) {
            return;
        }
        this.f61791w.onNext(Boolean.TRUE);
        this.f61791w.onComplete();
        if (!this.f61792x) {
            g0();
        }
        if (this.f61793y) {
            return;
        }
        f0();
    }

    private String q0() {
        le0.b bVar = this.A;
        if (bVar != null) {
            return bVar.l();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void q1(String str, String str2, String str3) {
        String id2;
        boolean z11;
        Iterator<RoomInfo> it = y0().iterator();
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
        this.f61781g.j1(str3, str, id2, str2, z11, true).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(final ze0.r<CloudConnectStatus> rVar) {
        final CloudConnectStatus cloudConnectStatus = new CloudConnectStatus(2, null);
        ze0.q<CloudConnectStateResult> qVarG = t0().w0(new df0.e() { // from class: zy.b
            @Override // df0.e
            public final boolean a() {
                return QuickSetupViewModel.W0(cloudConnectStatus, rVar);
            }
        }).G(new df0.g() { // from class: zy.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                QuickSetupViewModel.X0(cloudConnectStatus, rVar, (CloudConnectStateResult) obj);
            }
        });
        Objects.requireNonNull(rVar);
        this.f61787q = qVarG.E(new com.tplink.iot.Utils.iot.f(rVar)).R0(jf0.a.c()).L0();
    }

    private ze0.q<CloudConnectStatus> s0() {
        return ze0.q.o(new ze0.s() { // from class: zy.g
            @Override // ze0.s
            public final void subscribe(r rVar) {
                this.f94021a.r0(rVar);
            }
        });
    }

    private ze0.q<CloudConnectStateResult> t0() {
        return ze0.q.f1(2L, TimeUnit.SECONDS).P(new df0.l() { // from class: zy.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f94018a.Y0((Long) obj);
            }
        });
    }

    private void u0(String str, boolean z11) {
        if (this.f61777c == null) {
            f1(546, str, z11);
        } else {
            this.f61785p = s0().G(new x()).N(new w()).c1(60L, TimeUnit.SECONDS).G(new u(str, z11)).E(new t(str, z11)).L0();
        }
    }

    private void v1() {
        this.f61780f.m();
    }

    private void w1(String str, boolean z11, boolean z12) {
        this.f61784o = ze0.q.h0(Boolean.valueOf(S0())).P(new o(str, z11)).P(new n(str)).o0(bf0.a.a()).N0(new l(z12, str, z11), new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<List<ComponentBean>> x0(ThingContext thingContext) {
        this.f61786p0 = 0;
        return ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PlugRepository.class)).getComponentNegotiation().R0(jf0.a.c()).o0(bf0.a.a()).D0(new c(thingContext)).G(new b(thingContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x1() {
        this.f61792x = true;
        p0();
    }

    public DeviceTimeParams A0() {
        String strJ = x7.i.u().i().a().j();
        TimeZone timeZone = strJ == null ? TimeZone.getDefault() : TimeZone.getTimeZone(strJ);
        return new DeviceTimeParams(System.currentTimeMillis() / 1000, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
    }

    public MutableLiveData<Boolean> C0() {
        return this.Y;
    }

    public void D0() {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository == null) {
            this.W.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.K1().G(new g()).E(new f()).L0();
        }
    }

    public MediatorLiveData<zy.n<InheritInfoResult>> E0() {
        return this.W;
    }

    public void F0() {
        PowerStripQuickSetupRepository powerStripQuickSetupRepository = this.f61782i;
        if (powerStripQuickSetupRepository != null) {
            powerStripQuickSetupRepository.C1().z0(1L).G(new df0.g() { // from class: zy.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f94013a.Z0((List) obj);
                }
            }).B(new df0.a() { // from class: zy.e
                @Override // df0.a
                public final void run() throws Exception {
                    this.f94019a.a1();
                }
            }).E(new df0.g() { // from class: zy.f
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f94020a.b1((Throwable) obj);
                }
            }).L0();
        } else {
            this.Z.postValue(new zy.n<>(1, Boolean.FALSE));
            qb0.a.e("Null PowerStripRepository");
        }
    }

    public QuickSetupInfoBean G0(QuickSetupInfoBean quickSetupInfoBean) {
        if (quickSetupInfoBean != null) {
            return quickSetupInfoBean;
        }
        String strQ0 = q0();
        return !TextUtils.isEmpty(strQ0) ? new QuickSetupInfoBean(strQ0, 0L) : quickSetupInfoBean;
    }

    public LiveData<zy.n<Boolean>> H0() {
        return this.Q;
    }

    public MediatorLiveData<zy.n<Boolean>> I0() {
        return this.X;
    }

    public LiveData<zy.n<QuickSetupInfoResult>> J0() {
        return this.P;
    }

    public LiveData<zy.n<List<WirelessScanInfoBean>>> K0() {
        return this.M;
    }

    public MutableLiveData<zy.n<Boolean>> L0() {
        return this.Z;
    }

    public void M0() {
        SwitchStripQuickSetupRepository switchStripQuickSetupRepository = this.f61783k;
        if (switchStripQuickSetupRepository != null) {
            switchStripQuickSetupRepository.C1().z0(1L).G(new df0.g() { // from class: zy.h
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f94022a.e1((List) obj);
                }
            }).B(new df0.a() { // from class: zy.i
                @Override // df0.a
                public final void run() throws Exception {
                    this.f94023a.c1();
                }
            }).E(new df0.g() { // from class: zy.j
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f94024a.d1((Throwable) obj);
                }
            }).L0();
        } else {
            this.Z.postValue(new zy.n<>(1, Boolean.FALSE));
            qb0.a.e("Null PowerStripRepository");
        }
    }

    public void N0() {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository == null) {
            this.M.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.D1().G(new e0()).E(new d0()).L0();
        }
    }

    public void O0(String str) {
        this.f61780f.l(str, false);
    }

    public boolean Q0() {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        return quickSetupRepository != null && quickSetupRepository.isBLETMPAvailable();
    }

    public void b0() {
        qb0.a.q("HomeSort", "addChildDevicesToCurrentFamilyCommonSortList deviceIds: " + this.I);
        List<String> list = this.I;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f61781g.U0(this.I);
    }

    public void c0() {
        String strB0 = B0();
        if (TextUtils.isEmpty(strB0)) {
            return;
        }
        qb0.a.q("HomeSort", "QuickSetupViewModel addDeviceToCurrentFamilyCommonSortList deviceId: " + strB0);
        this.f61781g.U0(Collections.singletonList(strB0));
    }

    public void close() {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository != null) {
            quickSetupRepository.C1();
        }
    }

    public void e0() {
        g0();
        f0();
    }

    public ze0.q<i80.a> l1() {
        qb0.a.d(this.f61775a, "scanBLEDeviceAndOpenBLEClient...");
        oe0.t tVar = new oe0.t("00008641-0000-1000-8000-00805f9b34fb");
        le0.b bVar = new le0.b(null, "00008641-0000-1000-8000-00805f9b34fb", "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", 200);
        this.A = bVar;
        return this.f61780f.i(AppContext.f64084c, tVar, bVar).o0(bf0.a.a()).G(new d());
    }

    public ze0.q<i80.a> m1() {
        qb0.a.d(this.f61775a, "scanTapoRemodelBLEDeviceAndOpenBLEClient...");
        oe0.t tVar = new oe0.t("00008926-0000-1000-8000-00805f9b34fb");
        le0.b bVar = new le0.b(null, "00008926-0000-1000-8000-00805f9b34fb", "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", 200);
        this.A = bVar;
        return this.f61780f.i(AppContext.f64084c, tVar, bVar).o0(bf0.a.a()).G(new e());
    }

    public void o0(String str, boolean z11, boolean z12) {
        if (TextUtils.isEmpty(str)) {
            this.Y.postValue(Boolean.FALSE);
            return;
        }
        this.f61791w = PublishSubject.x1();
        BaseALIoTDevice baseALIoTDeviceS1 = this.f61778d.s1(str);
        if (baseALIoTDeviceS1 instanceof ALIoTDevice) {
            ((ALIoTDevice) baseALIoTDeviceS1).setTDPDevice(null);
        }
        this.f61792x = false;
        this.f61793y = false;
        if (z12) {
            n0(str);
        } else {
            u0(str, z11);
        }
        w1(str, z11, z12);
        this.f61791w.c1(z12 ? 120 : 90, TimeUnit.SECONDS).t0(Boolean.FALSE).G(new j()).L0();
    }

    public void o1(String str) {
        v1();
        n1();
        i0(str);
    }

    public ze0.q<List<ComponentBean>> p1(String str, boolean z11) {
        return this.f61778d.g3(AppContext.f64084c, 60, str).o0(bf0.a.a()).i0(new a(z11)).P(new j0());
    }

    @SuppressLint({"CheckResult"})
    public void r1(String str, String str2) {
        String id2 = this.f61778d.i1() != null ? this.f61778d.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.f61777c.M1().M0(new c0(id2, str2));
        } else {
            q1(id2, str2, str);
        }
    }

    public void s1(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, int i11) {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository == null) {
            this.Q.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.V1(quickSetupDeviceInfoBean, i11).l(new i0()).m(new h0()).C();
        }
    }

    public void t1(InheritInfoParams inheritInfoParams) {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository == null) {
            this.X.postValue(new zy.n<>(1, Boolean.valueOf(inheritInfoParams.isInherit())));
        } else {
            quickSetupRepository.U1(inheritInfoParams).u(bf0.a.a()).l(new i(inheritInfoParams)).m(new h(inheritInfoParams)).C();
        }
    }

    public void u1(QuickSetupInfoParams quickSetupInfoParams) {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository == null) {
            this.P.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.W1(quickSetupInfoParams).G(new g0()).E(new f0()).L0();
        }
    }

    public LiveData<zy.n<QuickSetupComponentResult>> v0() {
        return this.L;
    }

    public void w0() {
        QuickSetupRepository quickSetupRepository = this.f61777c;
        if (quickSetupRepository == null) {
            this.L.postValue(new zy.n<>(1, null));
        } else {
            quickSetupRepository.O1().G(new v()).E(new k()).L0();
        }
    }

    public List<RoomInfo> y0() {
        if (this.f61778d.i1() == null) {
            return null;
        }
        return this.f61778d.i1().getRooms();
    }

    public DeviceTimeParams z0() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        TimeZone timeZone = TimeZone.getDefault();
        return new DeviceTimeParams(jCurrentTimeMillis, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
    }

    public QuickSetupViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f61775a = QuickSetupViewModel.class.getSimpleName();
        this.f61776b = r10.d.H0();
        this.B = 0;
        this.H = null;
        this.I = null;
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.W = new MediatorLiveData<>();
        this.X = new MediatorLiveData<>();
        this.Y = new MutableLiveData<>();
        this.Z = new MutableLiveData<>();
        P0();
        this.f61777c = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, QuickSetupRepository.class);
        this.f61782i = (PowerStripQuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PowerStripQuickSetupRepository.class);
        this.f61783k = (SwitchStripQuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, SwitchStripQuickSetupRepository.class);
    }
}
