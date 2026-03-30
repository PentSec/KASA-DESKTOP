package com.tplink.iot.cloud.mqtt;

import bq.s;
import bq.u;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlResult;
import com.tplink.iot.cloud.bean.auth.params.AuthParams;
import com.tplink.iot.cloud.bean.auth.result.AuthResult;
import com.tplink.iot.cloud.bean.auth.result.ServerInfoResult;
import com.tplink.iot.cloud.mqtt.MqttRepository;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libcloud.datapartition.PartitionIsolationGetManager;
import df0.g;
import df0.l;
import df0.n;
import io.reactivex.BackpressureStrategy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttException;
import ze0.h;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes4.dex */
public class MqttRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.d f24873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f24874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f24875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AuthResult f24876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ConcurrentHashMap<String, s> f24877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, Semaphore> f24878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Semaphore f24879p;

    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d("MqttDebug", "sdk subscribeThingShadowTopic error=" + th2.getMessage());
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            qb0.a.d("MqttDebug", "sdk subscribeThingShadowTopic ok");
        }
    }

    class c implements g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d("MqttDebug", "sdk subscribeThingMapTopic error=" + th2.getMessage());
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            qb0.a.d("MqttDebug", "sdk subscribeThingMapTopic success");
        }
    }

    class e implements g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d("MqttDebug", "sdk subscribeThingEventTopic error=" + th2.getMessage());
        }
    }

    class f implements df0.a {
        f() {
        }

        @Override // df0.a
        public void run() throws Exception {
            qb0.a.d("MqttDebug", "sdk subscribeThingEventTopic ok");
        }
    }

    public MqttRepository(zp.a aVar) {
        super(aVar);
        this.f24877n = new ConcurrentHashMap<>();
        this.f24878o = new HashMap();
        this.f24879p = new Semaphore(1);
        this.f24873j = (yp.d) aVar.p().w1(yp.d.class);
    }

    private ze0.a A0(final s sVar, String str, final String str2, final IMqttMessageListener iMqttMessageListener) {
        return N(sVar, str).T(new l() { // from class: bq.v0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1462a.m0(sVar, str2, iMqttMessageListener, (Boolean) obj);
            }
        });
    }

    private ze0.a B0(s sVar, String str, IMqttMessageListener iMqttMessageListener) {
        return sVar.r0(str, iMqttMessageListener).A(new l() { // from class: bq.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1466a.o0((ze0.h) obj);
            }
        }).l(new f()).m(new e());
    }

    private ze0.a D0(final s sVar, String str, final String str2, final IMqttMessageListener iMqttMessageListener) {
        return N(sVar, str).T(new l() { // from class: bq.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1453a.p0(sVar, str2, iMqttMessageListener, (Boolean) obj);
            }
        });
    }

    private ze0.a E0(s sVar, String str, IMqttMessageListener iMqttMessageListener) {
        return sVar.s0(str, iMqttMessageListener).A(new l() { // from class: bq.t0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1459a.r0((ze0.h) obj);
            }
        }).l(new d()).m(new c());
    }

    private ze0.a H0(final s sVar, String str, final String str2, final IMqttMessageListener iMqttMessageListener) {
        return N(sVar, str).T(new l() { // from class: bq.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1385a.s0(sVar, str2, iMqttMessageListener, (Boolean) obj);
            }
        });
    }

    private ze0.a I0(s sVar, String str, IMqttMessageListener iMqttMessageListener) {
        return sVar.u0(str, iMqttMessageListener).A(new l() { // from class: bq.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1364a.u0((ze0.h) obj);
            }
        }).l(new b()).m(new a());
    }

    private q<String> M() {
        return this.f24873j.b1(this.f24875l, new AuthParams(this.f24888e.n(), this.f24888e.r(), this.f24888e.o())).i0(new l() { // from class: bq.m0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1402a.Y((AuthResult) obj);
            }
        });
    }

    private q<Boolean> N(final s sVar, final String str) {
        return w0().P(new l() { // from class: bq.w0
            @Override // df0.l
            public final Object apply(Object obj) {
                return sVar.y(str, (String) obj);
            }
        }).A0(1L, new n() { // from class: bq.x0
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f1470a.a0((Throwable) obj);
            }
        }).H(new g() { // from class: bq.y0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1472a.b0(str, (io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: bq.z0
            @Override // df0.a
            public final void run() throws Exception {
                this.f1475a.c0(str);
            }
        });
    }

    private s O(String str) {
        s sVar;
        synchronized (this.f24877n) {
            qb0.a.d("MqttDebug", "getConnection cloudGatewayUrl: " + str);
            sVar = this.f24877n.get(str);
            if (sVar == null) {
                qb0.a.d("MqttDebug", "sdk new MqttConnection getConnection hashCode=" + hashCode());
                sVar = new s(str, this.f24888e.p().x1(), null);
                this.f24877n.put(str, sVar);
                this.f24878o.put(str, new Semaphore(1));
            }
            qb0.a.d("MqttDebug", "sdk getConnection cloudGatewayUrl hashCode=" + sVar.hashCode());
        }
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P() {
        AuthResult authResult;
        return this.f24888e.s() || (authResult = this.f24876m) == null || authResult.isExpired();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t T(u uVar, String str) throws Exception {
        return K(this.f24874k, uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ s U(String str, u uVar) throws Exception {
        s sVarO = O(str);
        sVarO.v(uVar);
        return sVarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t W(String str, final s sVar) throws Exception {
        return sVar.G() ? q.h0(sVar) : N(sVar, str).i0(new l() { // from class: bq.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return MqttRepository.V(sVar, (Boolean) obj);
            }
        }).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(String str, IMqttMessageListener iMqttMessageListener, s sVar) throws Exception {
        I0(sVar, str, iMqttMessageListener).G(jf0.a.c()).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String Y(AuthResult authResult) throws Exception {
        authResult.setExpireTimeMillis(System.currentTimeMillis() + (authResult.getExpires() * 1000));
        this.f24876m = authResult;
        this.f24888e.x(false);
        qb0.a.d("MqttDebug", "refreshMqttAuthToken appAuth jwt=" + authResult.getJsonWebToken());
        return this.f24876m.getJsonWebToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a0(Throwable th2) throws Exception {
        if (!(th2 instanceof MqttException) || ((MqttException) th2).getReasonCode() != 4) {
            return false;
        }
        this.f24876m = null;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(String str, io.reactivex.disposables.b bVar) throws Exception {
        Semaphore semaphore = this.f24878o.get(str);
        if (semaphore != null) {
            semaphore.acquire();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(String str) throws Exception {
        Semaphore semaphore = this.f24878o.get(str);
        if (semaphore != null) {
            semaphore.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ServerInfoResult d0(CloudResult cloudResult) throws Exception {
        ServerInfoResult serverInfoResult = new ServerInfoResult();
        if (cloudResult != null && cloudResult.getResult() != null && ((AppServiceUrlResult) cloudResult.getResult()).getServiceUrls() != null) {
            Map<String, String> serviceUrls = ((AppServiceUrlResult) cloudResult.getResult()).getServiceUrls();
            serverInfoResult.setAppServerUrl(serviceUrls.get(this.f24889f.getIotAppServerId()));
            serverInfoResult.setCloudGatewayUrl(serviceUrls.get(this.f24889f.getIotGatewayId()));
            serverInfoResult.setSecurityServerUrl(serviceUrls.get(this.f24889f.getIotSecurityId()));
            ((PartitionIsolationGetManager) s7.b.a(this.f88749b, PartitionIsolationGetManager.class)).l(serviceUrls);
        }
        return serverInfoResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t f0(Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            return q.h0(this.f24876m.getJsonWebToken());
        }
        qb0.a.d("MqttDebug", "refreshMqttAuthToken sdk isMqttAuthTokenExpired");
        return M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t g0(s sVar, String str) throws Exception {
        return sVar.y(null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t h0(final s sVar, Boolean bool) throws Exception {
        return bool.booleanValue() ? q.h0(Boolean.TRUE) : sVar.A().B(M()).P(new l() { // from class: bq.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return MqttRepository.g0(sVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t i0(Boolean bool) throws Exception {
        return bool.booleanValue() ? v0().i0(new l() { // from class: bq.k0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1398a.l0((ServerInfoResult) obj);
            }
        }) : q.h0(this.f24875l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(io.reactivex.disposables.b bVar) throws Exception {
        this.f24879p.acquire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean k0() throws Exception {
        return Boolean.valueOf(this.f24875l == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String l0(ServerInfoResult serverInfoResult) throws Exception {
        this.f24888e.t(serverInfoResult.getAppServerUrl());
        this.f24874k = serverInfoResult.getCloudGatewayUrl();
        String securityServerUrl = serverInfoResult.getSecurityServerUrl();
        this.f24875l = securityServerUrl;
        return securityServerUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e m0(s sVar, String str, IMqttMessageListener iMqttMessageListener, Boolean bool) throws Exception {
        return B0(sVar, str, iMqttMessageListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ uk0.a n0(Throwable th2) throws Exception {
        if ((th2 instanceof MqttException) && ((MqttException) th2).getReasonCode() == 128) {
            return x0().X0(1).h1(BackpressureStrategy.LATEST);
        }
        qb0.a.d("MqttDebug", "sdk subscribeThingEventTopic error=" + th2.getMessage());
        return h.m(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ uk0.a o0(h hVar) throws Exception {
        return hVar.p(new l() { // from class: bq.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1396a.n0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e p0(s sVar, String str, IMqttMessageListener iMqttMessageListener, Boolean bool) throws Exception {
        return E0(sVar, str, iMqttMessageListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ uk0.a q0(Throwable th2) throws Exception {
        if ((th2 instanceof MqttException) && ((MqttException) th2).getReasonCode() == 128) {
            return x0().X0(1).h1(BackpressureStrategy.LATEST);
        }
        qb0.a.d("MqttDebug", "sdk subscribeThingMapTopic error=" + th2.getMessage());
        return h.m(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ uk0.a r0(h hVar) throws Exception {
        return hVar.p(new l() { // from class: bq.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1420a.q0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e s0(s sVar, String str, IMqttMessageListener iMqttMessageListener, Boolean bool) throws Exception {
        return I0(sVar, str, iMqttMessageListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ uk0.a t0(Throwable th2) throws Exception {
        if ((th2 instanceof MqttException) && ((MqttException) th2).getReasonCode() == 128) {
            return x0().X0(1).h1(BackpressureStrategy.LATEST);
        }
        qb0.a.d("MqttDebug", "sdk subscribeThingShadowTopic error=" + th2.getMessage());
        return h.m(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ uk0.a u0(h hVar) throws Exception {
        return hVar.p(new l() { // from class: bq.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1381a.t0((Throwable) obj);
            }
        });
    }

    private q<ServerInfoResult> v0() {
        return this.f24890g.h(this.f88749b.h(), new AppServiceUrlParams(Arrays.asList(this.f24889f.getIotAppServerId(), this.f24889f.getIotGatewayId(), this.f24889f.getIotSecurityId()))).i0(new l() { // from class: bq.p0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1415a.d0((CloudResult) obj);
            }
        });
    }

    private q<String> w0() {
        return q.m1(q.Z(new Callable() { // from class: bq.e0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.f1383a.P());
            }
        }), z0(), new df0.c() { // from class: bq.f0
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return MqttRepository.e0((Boolean) obj, (String) obj2);
            }
        }).P(new l() { // from class: bq.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1390a.f0((Boolean) obj);
            }
        });
    }

    private q<Boolean> x0() {
        qb0.a.d("MqttDebug", "sdk refreshMqttPermission");
        return q.a0(this.f24877n.values()).P(new l() { // from class: bq.l0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1400a.y0((s) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<Boolean> y0(final s sVar) {
        return sVar.k0().P(new l() { // from class: bq.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1412a.h0(sVar, (Boolean) obj);
            }
        });
    }

    private q<String> z0() {
        q qVarH = q.Z(new Callable() { // from class: bq.x
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f1469a.k0();
            }
        }).P(new l() { // from class: bq.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1471a.i0((Boolean) obj);
            }
        }).H(new g() { // from class: bq.z
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1474a.j0((io.reactivex.disposables.b) obj);
            }
        });
        final Semaphore semaphore = this.f24879p;
        Objects.requireNonNull(semaphore);
        return qVarH.A(new df0.a() { // from class: bq.a0
            @Override // df0.a
            public final void run() {
                semaphore.release();
            }
        }).R0(jf0.a.c());
    }

    public ze0.a C0(String str, String str2, IMqttMessageListener iMqttMessageListener) {
        return A0(O(str), str, str2, iMqttMessageListener);
    }

    public ze0.a F0(String str, String str2, IMqttMessageListener iMqttMessageListener) {
        return D0(O(str), str, str2, iMqttMessageListener);
    }

    public ze0.a G0(String str, String str2) {
        return O(str).t0(str2).z(1L, new bq.g());
    }

    public ze0.a J(final u uVar) {
        return z0().P(new l() { // from class: bq.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1460a.T(uVar, (String) obj);
            }
        }).b0();
    }

    public ze0.a J0(String str, String str2, IMqttMessageListener iMqttMessageListener) {
        return H0(O(str), str, str2, iMqttMessageListener);
    }

    public q<s> K(final String str, final u uVar) {
        return q.Z(new Callable() { // from class: bq.b0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f1369a.U(str, uVar);
            }
        }).P(new l() { // from class: bq.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1378a.W(str, (s) obj);
            }
        });
    }

    public ze0.a K0(String str, String str2) {
        return O(str).x0(str2).z(1L, new bq.g());
    }

    public ze0.a L(String str, u uVar, final String str2, final IMqttMessageListener iMqttMessageListener) {
        return K(str, uVar).G(new g() { // from class: bq.n0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1406a.X(str2, iMqttMessageListener, (s) obj);
            }
        }).b0();
    }

    public ze0.a L0(String str, String str2) {
        return O(str).y0(str2).z(1L, new bq.g());
    }

    public ze0.a M0(String str, String str2) {
        return O(str).z0(str2).z(1L, new bq.g());
    }

    public boolean Q(String str, String str2) {
        s sVar = this.f24877n.get(str);
        return sVar != null && sVar.J(str2);
    }

    public boolean R(String str, String str2) {
        s sVar = this.f24877n.get(str);
        return sVar != null && sVar.K(str2);
    }

    public boolean S(String str, String str2) {
        s sVar = this.f24877n.get(str);
        return sVar != null && sVar.M(str2);
    }

    @Override // p7.a
    protected void d() {
        super.d();
        q.a0(this.f24877n.values()).T(new l() { // from class: bq.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((s) obj).A();
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ s V(s sVar, Boolean bool) throws Exception {
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean e0(Boolean bool, String str) throws Exception {
        return bool;
    }
}
