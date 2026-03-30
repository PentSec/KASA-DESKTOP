package com.tplink.libtpnetwork.IoTNetwork;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.iot.viewmodel.ipcamera.play.n6;
import com.tplink.libcloud.exception.CloudAccountV2Exception;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPHomeLoadingManager;
import com.tplink.libtpnetwork.enumerate.EnumHomeState;
import com.tplink.libtpnetwork.enumerate.EnumLoginResult;
import df0.g;
import df0.l;
import java.util.Objects;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class TPHomeLoadingManager extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TCAccountRepository f70113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TPIoTClientManager f70114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f70115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f70116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f70117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MediatorLiveData<Boolean> f70118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableLiveData<Boolean> f70119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MutableLiveData<Boolean> f70120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final MutableLiveData<Boolean> f70121r;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            xc0.c.b("getAllDeviceInfo1", "getHomeFirstDataSuccessEvent");
            MutableLiveData mutableLiveData = TPHomeLoadingManager.this.f70120q;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.postValue(bool);
            TPHomeLoadingManager.this.f70118o.postValue(bool);
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            xc0.c.b("getAllDeviceInfo", "getDeviceListErrorLiveData---" + th2.getMessage());
            if (TPHomeLoadingManager.this.f70114k.U1(th2)) {
                xc0.c.c("got Cloud Exception: " + r10.a.d(((CloudAccountV2Exception) th2).getLoginV2Result().getErrorCode()) + ", Log out!");
                TPHomeLoadingManager.this.f70114k.k3(EnumLoginResult.FAIL);
                TPHomeLoadingManager.this.f70121r.postValue(Boolean.TRUE);
            }
            TPHomeLoadingManager.this.f70119p.postValue(Boolean.TRUE);
        }
    }

    class c implements l<Boolean, t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70124a;

        c(m10.a aVar) {
            this.f70124a = aVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<?> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                xc0.c.b("getAllDeviceInfo1", "online1");
                return TPHomeLoadingManager.this.f70114k.x1(this.f70124a);
            }
            xc0.c.b("getAllDeviceInfo1", "2222222222");
            return TPHomeLoadingManager.this.f70114k.w1();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f70126a;

        static {
            int[] iArr = new int[EnumLoginResult.values().length];
            f70126a = iArr;
            try {
                iArr[EnumLoginResult.CLOUD_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70126a[EnumLoginResult.LOCAL_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70126a[EnumLoginResult.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TPHomeLoadingManager(zp.a aVar) {
        super(aVar);
        this.f70115l = Boolean.TRUE;
        this.f70116m = false;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.f70118o = mediatorLiveData;
        this.f70119p = new MutableLiveData<>();
        this.f70120q = new MutableLiveData<>();
        this.f70121r = new MutableLiveData<>();
        this.f70113j = (TCAccountRepository) s7.b.c(aVar).a(TCAccountRepository.class);
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.c(aVar).a(TPIoTClientManager.class);
        this.f70114k = tPIoTClientManager;
        MutableLiveData<Boolean> mutableLiveDataY1 = tPIoTClientManager.y1();
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(mutableLiveDataY1, new n6(mediatorLiveData));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(Throwable th2) throws Exception {
        qb0.a.b(th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        this.f70115l = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Boolean bool) throws Exception {
        this.f70116m = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(m10.a aVar) throws Exception {
        xc0.c.b("loginTime", "" + (System.currentTimeMillis() - this.f70117n));
        if (this.f70116m) {
            EnumHomeState enumHomeStateY = y();
            xc0.c.b("tryToCloudLoginAndTdpLogin", "homeState=" + enumHomeStateY);
            t(aVar, enumHomeStateY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f70115l = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Boolean bool) throws Exception {
        xc0.c.b("loginSuccess", "" + bool);
        this.f70116m = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(m10.a aVar) throws Exception {
        xc0.c.b("loginTime", "" + (System.currentTimeMillis() - this.f70117n));
        if (this.f70116m) {
            EnumHomeState enumHomeStateY = y();
            xc0.c.b("tryToCloudLoginAndTdpLogin", "homeState=" + enumHomeStateY);
            xc0.c.b("tryToCloudLoginAndTdpLogin", "getAllDeviceInfo=");
            t(aVar, enumHomeStateY);
        }
    }

    private void H() {
        this.f70121r.postValue(null);
        this.f70118o.postValue(null);
        this.f70119p.postValue(null);
        this.f70120q.postValue(null);
    }

    private void t(m10.a aVar, EnumHomeState enumHomeState) {
        q.h0(Boolean.valueOf(enumHomeState == EnumHomeState.ONLINE)).P(new c(aVar)).E(new b()).A(new a()).L0();
    }

    private EnumHomeState y() {
        EnumLoginResult enumLoginResultP1 = this.f70114k.p1();
        qb0.a.d("initCurrentHomeState", "TPHomeLoadingManager=" + enumLoginResultP1);
        if (enumLoginResultP1 == null) {
            return EnumHomeState.NO_INTERNET;
        }
        int i11 = d.f70126a[enumLoginResultP1.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? EnumHomeState.NO_INTERNET : EnumHomeState.NO_INTERNET : EnumHomeState.LOCAL_OFFLINE : EnumHomeState.ONLINE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(TCAccountBean tCAccountBean, boolean z11, m10.a aVar, Integer num) throws Exception {
        this.f70114k.T2(tCAccountBean);
        if (z11) {
            this.f70114k.J1();
        }
        xc0.c.c("start up get iot list");
        t(aVar, EnumHomeState.ONLINE);
    }

    public q<Boolean> I(TCAccountBean tCAccountBean, final m10.a aVar, boolean z11, String str, int i11, String str2) {
        this.f70117n = System.currentTimeMillis();
        this.f70115l = Boolean.FALSE;
        return this.f70114k.P3(tCAccountBean, aVar, z11, str, i11, str2).E(new g() { // from class: d80.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74503a.B((Throwable) obj);
            }
        }).G(new g() { // from class: d80.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74504a.C((Boolean) obj);
            }
        }).B(new df0.a() { // from class: d80.h
            @Override // df0.a
            public final void run() throws Exception {
                this.f74505a.D(aVar);
            }
        });
    }

    public q<Boolean> J(TCAccountBean tCAccountBean, final m10.a aVar, boolean z11, boolean z12) {
        H();
        this.f70117n = System.currentTimeMillis();
        if (!z12) {
            this.f70115l = Boolean.FALSE;
        }
        xc0.c.o();
        return this.f70114k.Q3(tCAccountBean, aVar, z11, this.f70115l).R0(jf0.a.c()).E(new g() { // from class: d80.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74495a.E((Throwable) obj);
            }
        }).G(new g() { // from class: d80.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74496a.F((Boolean) obj);
            }
        }).B(new df0.a() { // from class: d80.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f74497a.G(aVar);
            }
        });
    }

    public q<Boolean> K(TCAccountBean tCAccountBean, m10.a aVar, boolean z11) {
        return J(tCAccountBean, aVar, z11, true);
    }

    public void s(final TCAccountBean tCAccountBean, final m10.a aVar, final boolean z11) {
        xc0.c.O();
        H();
        this.f70114k.k3(EnumLoginResult.CLOUD_SUCCESS);
        q.h0(1).R0(jf0.a.c()).G(new g() { // from class: d80.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74499a.z(tCAccountBean, z11, aVar, (Integer) obj);
            }
        }).E(new g() { // from class: d80.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                TPHomeLoadingManager.A((Throwable) obj);
            }
        }).L0();
        xc0.c.d();
    }

    public MutableLiveData<Boolean> u() {
        return this.f70119p;
    }

    public MutableLiveData<Boolean> v() {
        return this.f70120q;
    }

    public MutableLiveData<Boolean> w() {
        return this.f70118o;
    }

    public MutableLiveData<Boolean> x() {
        return this.f70121r;
    }
}
