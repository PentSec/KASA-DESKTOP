package com.tplink.libtapoiotapi.repository.base;

import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;
import com.tplink.iot.cloud.bean.thing.params.ThingShadowUpdateParams;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotapi.repository.base.s1;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ShadowFailResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/* JADX INFO: compiled from: ThingShadowQueue.java */
/* JADX INFO: loaded from: classes6.dex */
public class s1 implements IMqttMessageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThingContext f66995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f66996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThingCloudRepository f66997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ThingBaseRepository f66998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BlockingQueue<ThingShadowUpdateParams> f66999e = new LinkedBlockingQueue(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConcurrentHashMap<ThingShadowUpdateParams, b> f67000f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f67001g = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ThingShadow f67002h;

    /* JADX INFO: compiled from: ThingShadowQueue.java */
    class a implements df0.l<b, ze0.t<b>> {

        /* JADX INFO: renamed from: com.tplink.libtapoiotapi.repository.base.s1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ThingShadowQueue.java */
        class C0409a implements df0.l<ThingShadowResult, b> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f67004a;

            C0409a(b bVar) {
                this.f67004a = bVar;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b apply(ThingShadowResult thingShadowResult) throws Exception {
                return this.f67004a;
            }
        }

        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<b> apply(b bVar) throws Exception {
            return s1.this.f66995a.getThingShadow() != null ? ze0.q.h0(bVar) : s1.this.f66998d.multiplexingThingShadow(s1.this.f66995a.getThingUrl(), s1.this.f66995a.getThingName()).i0(new C0409a(bVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ThingShadowQueue.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ThingShadowUpdateParams f67006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ze0.g<b> f67007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<ThingShadowUpdateParams> f67008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private io.reactivex.disposables.b f67009d;

        b(ThingShadowUpdateParams thingShadowUpdateParams) {
            this.f67006a = thingShadowUpdateParams;
        }

        public ze0.g<b> a() {
            return this.f67007b;
        }

        public List<ThingShadowUpdateParams> b() {
            return this.f67008c;
        }

        public ThingShadowUpdateParams c() {
            return this.f67006a;
        }

        public io.reactivex.disposables.b d() {
            return this.f67009d;
        }

        public void e(ze0.g<b> gVar) {
            this.f67007b = gVar;
        }

        public void f(List<ThingShadowUpdateParams> list) {
            this.f67008c = list;
        }

        public void g(io.reactivex.disposables.b bVar) {
            this.f67009d = bVar;
        }
    }

    /* JADX INFO: compiled from: ThingShadowQueue.java */
    interface c {
        void onThingShadowUpdated();
    }

    public s1(ThingContext thingContext, ThingCloudRepository thingCloudRepository, ThingBaseRepository thingBaseRepository, c cVar) {
        this.f66995a = thingContext;
        this.f66996b = cVar;
        this.f66997c = thingCloudRepository;
        this.f66998d = thingBaseRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Long> C(final b bVar) {
        return this.f66997c.w1(this.f66995a.getThingUrl(), this.f66995a.getThingName(), this.f66995a.getThingGatewayUrlV2(), bVar.c(), this).A0(1L, new df0.n() { // from class: com.tplink.libtapoiotapi.repository.base.o1
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f66970a.u(bVar, (Throwable) obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.p1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66977a.v(bVar, (Throwable) obj);
            }
        }).I(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.base.q1
            @Override // df0.a
            public final void run() throws Exception {
                this.f66981a.w(bVar);
            }
        }).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.r1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66989a.x(bVar, (io.reactivex.disposables.b) obj);
            }
        });
    }

    private void D(ThingShadow thingShadow) {
        if (thingShadow != null) {
            this.f66995a.updateThingShadow(thingShadow.getVersion(), thingShadow.getState().getDesired(), thingShadow.getState().getReported());
            if (thingShadow.getState().getReported() != null) {
                this.f66996b.onThingShadowUpdated();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void s(ThingShadowUpdateParams thingShadowUpdateParams, Throwable th2) {
        b bVarRemove = this.f67000f.remove(thingShadowUpdateParams);
        if (bVarRemove != null) {
            List<ThingShadowUpdateParams> listB = bVarRemove.b();
            if (listB != null) {
                for (ThingShadowUpdateParams thingShadowUpdateParams2 : listB) {
                    if (thingShadowUpdateParams2 != thingShadowUpdateParams) {
                        s(thingShadowUpdateParams2, th2);
                    }
                }
            }
            if (bVarRemove.a() != null) {
                bVarRemove.a().onError(th2);
            }
        }
    }

    private void m(ThingShadowUpdateParams thingShadowUpdateParams) {
        b bVarRemove = this.f67000f.remove(thingShadowUpdateParams);
        if (bVarRemove != null) {
            List<ThingShadowUpdateParams> listB = bVarRemove.b();
            if (listB != null) {
                for (ThingShadowUpdateParams thingShadowUpdateParams2 : listB) {
                    if (thingShadowUpdateParams2 != thingShadowUpdateParams) {
                        m(thingShadowUpdateParams2);
                    }
                }
            }
            if (bVarRemove.a() != null) {
                bVarRemove.a().onComplete();
            }
        }
    }

    private List<ThingShadowUpdateParams> n() {
        ArrayList arrayList = new ArrayList();
        this.f66999e.drainTo(arrayList);
        return arrayList;
    }

    private boolean p(Throwable th2) {
        return (th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 11000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(ThingShadowUpdateParams thingShadowUpdateParams, Long l11) throws Exception {
        this.f66995a.updateThingShadow(l11.longValue(), null);
        m(thingShadowUpdateParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(ThingShadowUpdateParams thingShadowUpdateParams, io.reactivex.disposables.b bVar) throws Exception {
        this.f66999e.put(thingShadowUpdateParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean u(b bVar, Throwable th2) throws Exception {
        if (this.f67001g.g() > 1 || !p(th2)) {
            return false;
        }
        bVar.c().setVersion(((ShadowFailResult) xc0.b.a(((IoTCloudException) th2).getData(), ShadowFailResult.class)).getCurVersion() + 1);
        y(bVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t v(b bVar, Throwable th2) throws Exception {
        long version = bVar.c().getVersion();
        D(this.f67002h);
        ThingShadow thingShadow = this.f66995a.getThingShadow();
        if (thingShadow != null) {
            version = thingShadow.getVersion();
        }
        if (p(th2)) {
            ShadowFailResult shadowFailResult = (ShadowFailResult) xc0.b.a(((IoTCloudException) th2).getData(), ShadowFailResult.class);
            this.f66995a.updateThingShadow(shadowFailResult.getCurVersion(), null);
            if (version > shadowFailResult.getCurVersion()) {
                return ze0.q.L(new IoTTransportException(1001));
            }
        }
        return version > bVar.c().getVersion() ? ze0.q.L(new IoTTransportException(1001)) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(b bVar) throws Exception {
        if (bVar.d() != null) {
            this.f67001g.b(bVar.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(b bVar, io.reactivex.disposables.b bVar2) throws Exception {
        bVar.g(bVar2);
        this.f67001g.c(bVar2);
        this.f66995a.updateThingShadow(bVar.c().getVersion(), bVar.c().getState().getDesired());
    }

    private void y(b bVar) {
        List<ThingShadowUpdateParams> listN = n();
        if (listN.isEmpty()) {
            return;
        }
        HashMap map = new HashMap(bVar.c().getState().getDesired());
        ThingShadowUpdateParams thingShadowUpdateParams = new ThingShadowUpdateParams(bVar.c().getVersion(), new ThingShadowState(map));
        synchronized (this.f67000f) {
            for (ThingShadowUpdateParams thingShadowUpdateParams2 : listN) {
                if (thingShadowUpdateParams2.getVersion() > thingShadowUpdateParams.getVersion()) {
                    thingShadowUpdateParams.setVersion(thingShadowUpdateParams2.getVersion());
                }
                map.putAll(thingShadowUpdateParams2.getState().getDesired());
                this.f67000f.put(thingShadowUpdateParams2, new b(thingShadowUpdateParams));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void q(ThingShadowUpdateParams thingShadowUpdateParams, ze0.r<b> rVar) {
        b bVar;
        List<ThingShadowUpdateParams> listN = n();
        synchronized (this.f67000f) {
            bVar = null;
            if (listN.isEmpty()) {
                b bVar2 = this.f67000f.get(thingShadowUpdateParams);
                if (bVar2 != null) {
                    bVar2.e(rVar);
                }
            } else {
                HashMap map = new HashMap();
                ThingShadowUpdateParams thingShadowUpdateParams2 = new ThingShadowUpdateParams(0L, new ThingShadowState(map));
                for (ThingShadowUpdateParams thingShadowUpdateParams3 : listN) {
                    thingShadowUpdateParams2.setVersion(thingShadowUpdateParams3.getVersion());
                    map.putAll(thingShadowUpdateParams3.getState().getDesired());
                    b bVar3 = new b(thingShadowUpdateParams2);
                    if (thingShadowUpdateParams3 == thingShadowUpdateParams) {
                        bVar3.e(rVar);
                        bVar3.f(listN);
                        bVar = bVar3;
                    }
                    this.f67000f.put(thingShadowUpdateParams3, bVar3);
                }
            }
        }
        if (bVar != null) {
            rVar.onNext(bVar);
        }
    }

    public void A(ThingShadow thingShadow) {
        if (this.f67002h == null) {
            this.f67002h = new ThingShadow(0L, new ThingShadowState(new HashMap(), new HashMap()));
        }
        if (thingShadow.getVersion() >= this.f67002h.getVersion()) {
            this.f67002h.setVersion(thingShadow.getVersion());
            if (thingShadow.getState() != null) {
                Map<String, Object> desired = thingShadow.getState().getDesired();
                if (desired != null) {
                    this.f67002h.getState().getDesired().putAll(desired);
                }
                Map<String, Object> reported = thingShadow.getState().getReported();
                if (reported != null) {
                    this.f67002h.getState().getReported().putAll(reported);
                }
            }
        }
    }

    public ze0.a B(final ThingShadowUpdateParams thingShadowUpdateParams) {
        return ze0.q.o(new ze0.s() { // from class: com.tplink.libtapoiotapi.repository.base.j1
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f66945a.q(thingShadowUpdateParams, rVar);
            }
        }).P(new a()).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.base.k1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66950a.C((s1.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.l1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66953a.r(thingShadowUpdateParams, (Long) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.m1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66958a.s(thingShadowUpdateParams, (Throwable) obj);
            }
        }).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.base.n1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66963a.t(thingShadowUpdateParams, (io.reactivex.disposables.b) obj);
            }
        }).b0();
    }

    @Override // org.eclipse.paho.client.mqttv3.IMqttMessageListener
    public void messageArrived(String str, MqttMessage mqttMessage) throws Exception {
        qb0.a.p(str + "  " + mqttMessage);
        ThingShadow thingShadow = (ThingShadow) xc0.b.b(mqttMessage.toString(), ThingShadow.class);
        qb0.a.p(str + "  ThingShadow: " + xc0.b.k(thingShadow));
        A(thingShadow);
        if (o()) {
            thingShadow = this.f67002h;
        }
        D(thingShadow);
    }

    public boolean o() {
        return this.f67001g.g() <= 0;
    }
}
