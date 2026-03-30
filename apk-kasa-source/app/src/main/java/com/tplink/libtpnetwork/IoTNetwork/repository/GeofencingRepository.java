package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.auth.result.ServerInfoResult;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.smart.common.GeofencingStatus;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.TerminalEvent;
import com.tplink.iot.cloud.bean.smart.common.TerminalEventParams;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import com.tplink.libtpnetwork.IoTNetwork.repository.GeofencingRepository;
import g80.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class GeofencingRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, Place> f70362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<String> f70363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<String> f70364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private yp.h f70365m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private yp.d f70366n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<Boolean> f70367o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MutableLiveData<List<Place>> f70368p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f70369q;

    class a implements df0.l<List<String>, ze0.e> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(List<String> list) throws Exception {
            return GeofencingRepository.this.f0(list);
        }
    }

    class b implements df0.c<List<SmartInfo>, List<Place>, List<String>> {
        b() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<String> apply(List<SmartInfo> list, List<Place> list2) throws Exception {
            ArrayList arrayList = new ArrayList();
            for (Place place : list2) {
                if (!GeofencingRepository.this.f70363k.contains(place.getPlaceId())) {
                    arrayList.add(place.getPlaceId());
                }
            }
            if (list != null && list.size() != 0) {
                for (SmartInfo smartInfo : list) {
                    if (smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().getTerminals() != null) {
                        for (SmartTerminalTrigger smartTerminalTrigger : smartInfo.getTriggerSetting().getTerminals()) {
                            if (smartTerminalTrigger.getPlaceCondition() != null) {
                                arrayList.remove(smartTerminalTrigger.getPlaceCondition().getPlaceId());
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            GeofencingRepository.this.Z();
        }
    }

    class d implements df0.l<String, ze0.e> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(String str) throws Exception {
            return GeofencingRepository.this.E(str);
        }
    }

    class e implements df0.l<String, t<PageListResult<Place>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingListPageParams f70374a;

        e(ThingListPageParams thingListPageParams) {
            this.f70374a = thingListPageParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(String str, ThingListPageParams thingListPageParams, ThingListPageParams thingListPageParams2) throws Exception {
            return GeofencingRepository.this.f70365m.B0(str, thingListPageParams.getPage(), thingListPageParams.getPageSize(), null);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t<PageListResult<Place>> apply(final String str) throws Exception {
            ze0.q qVarH0 = ze0.q.h0(this.f70374a);
            final ThingListPageParams thingListPageParams = this.f70374a;
            return qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.a
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70604a.c(str, thingListPageParams, (ThingListPageParams) obj);
                }
            }).R0(jf0.a.c());
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            GeofencingRepository.this.f70367o.postValue(Boolean.FALSE);
        }
    }

    class g implements df0.l<GeofencingStatus, ze0.e> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(GeofencingStatus geofencingStatus) throws Exception {
            boolean z11 = v.a(geofencingStatus.getStatus(), 0) == 1;
            GeofencingRepository.this.f70367o.postValue(Boolean.valueOf(z11));
            r10.d.H0().G1(GeofencingRepository.this.J(), z11);
            return ze0.a.e();
        }
    }

    class h implements df0.l<ServerInfoResult, t<? extends String>> {
        h() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<? extends String> apply(ServerInfoResult serverInfoResult) throws Exception {
            if (!TextUtils.isEmpty(serverInfoResult.getAppServerUrl())) {
                GeofencingRepository.this.f70369q = serverInfoResult.getSubSubscriptionServerUrl();
            }
            return ze0.q.h0(GeofencingRepository.this.f70369q);
        }
    }

    class i implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70379a;

        i(String str) {
            this.f70379a = str;
        }

        @Override // df0.a
        public void run() throws Exception {
            GeofencingRepository.this.f70362j.remove(this.f70379a);
        }
    }

    class j implements df0.a {
        j() {
        }

        @Override // df0.a
        public void run() throws Exception {
            r10.d.H0().G1(GeofencingRepository.this.J(), true);
            GeofencingRepository.this.f70367o.postValue(Boolean.TRUE);
        }
    }

    class k implements df0.a {
        k() {
        }

        @Override // df0.a
        public void run() throws Exception {
            r10.d.H0().G1(GeofencingRepository.this.J(), false);
            GeofencingRepository.this.f70367o.postValue(Boolean.FALSE);
        }
    }

    public GeofencingRepository(zp.a aVar) {
        super(aVar);
        this.f70362j = new LinkedHashMap();
        this.f70363k = new ArrayList();
        this.f70364l = new LinkedList();
        this.f70365m = (yp.h) aVar.p().w1(yp.h.class);
        this.f70366n = (yp.d) aVar.p().w1(yp.d.class);
        this.f70367o = new MutableLiveData<>();
        this.f70368p = new MutableLiveData<>();
        j0();
        h0();
    }

    private ze0.q<String> B() {
        return ze0.q.h0(1).P(new df0.l() { // from class: f80.m0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75824a.Q((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String J() {
        return (this.f88749b.e() == null || this.f88749b.e().getCloudUserName() == null) ? "" : this.f88749b.e().getCloudUserName();
    }

    private ze0.q<PageListResult<Place>> O(ThingListPageParams thingListPageParams) {
        return e().P(new e(thingListPageParams));
    }

    private ze0.q<String> P() {
        return e().P(new df0.l() { // from class: f80.n0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75828a.b0((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Q(Integer num) throws Exception {
        if (TextUtils.isEmpty(this.f70369q)) {
            return P();
        }
        xc0.c.a(this.f70369q);
        return ze0.q.h0(this.f70369q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e R(String str, String str2) throws Exception {
        return this.f70365m.n(str2, str).G(jf0.a.c()).l(new i(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e S(String str, String str2) throws Exception {
        return this.f70365m.O0(str2, str).G(jf0.a.c()).l(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e T(String str, String str2) throws Exception {
        return this.f70365m.k0(str2, str).G(jf0.a.c()).l(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e U(final String str, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            return e().T(new df0.l() { // from class: f80.o0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f75835a.T(str, (String) obj);
                }
            });
        }
        this.f70367o.postValue(Boolean.TRUE);
        return ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List V(List list, ThingListPageParams thingListPageParams, PageListResult pageListResult) throws Exception {
        list.addAll(pageListResult.getData());
        thingListPageParams.setPage(thingListPageParams.getPage() + 1);
        if (list.size() >= pageListResult.getTotal()) {
            return list;
        }
        throw new CloudException(-2, "DATA_RETRY");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean W(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(List list) throws Exception {
        this.f70362j.clear();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Place place = (Place) it.next();
                this.f70362j.put(place.getPlaceId(), place);
            }
        }
        this.f70368p.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e a0(String str, String str2) throws Exception {
        return this.f70365m.N(str2, str).R0(jf0.a.c()).T(new g()).m(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t b0(String str) throws Exception {
        return this.f70366n.X0(str).P(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e c0(String str, String str2, String str3, String str4) throws Exception {
        TerminalEventParams terminalEventParams = new TerminalEventParams(str, str2, str3);
        TerminalEvent terminalEvent = new TerminalEvent();
        terminalEvent.setName("IOT.TERMINAL.EVENT");
        terminalEvent.setEventId(UUID.randomUUID().toString());
        terminalEvent.setSource("kasaMixApp");
        terminalEvent.setTimestamp(System.currentTimeMillis());
        terminalEvent.setParams(terminalEventParams);
        return this.f70365m.F0(str4, terminalEvent);
    }

    private void h0() {
        Collection<? extends String> arrayList;
        if (this.f88749b.e() == null || TextUtils.isEmpty(this.f88749b.e().getCloudUserName())) {
            return;
        }
        try {
            arrayList = yb0.a.c(ac0.a.h(this.f88749b.e().getCloudUserName()), "monitoring_place_list_cache_key", "monitoring_place_list_cache_key", String.class);
        } catch (Exception unused) {
            arrayList = new ArrayList<>();
        }
        this.f70364l.clear();
        this.f70364l.addAll(arrayList);
    }

    private void i0() {
        if (this.f70362j != null) {
            this.f70368p.postValue(N());
        } else {
            this.f70368p.postValue(null);
        }
    }

    private void j0() {
        List<Place> arrayList;
        if (this.f88749b.e() == null || TextUtils.isEmpty(this.f88749b.e().getCloudUserName())) {
            return;
        }
        try {
            arrayList = yb0.a.c(ac0.a.h(this.f88749b.e().getCloudUserName()), "place_list_cache_key", "place_list_cache_key", Place.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        Map<String, Place> map = this.f70362j;
        if (map != null) {
            map.clear();
            for (Place place : arrayList) {
                this.f70362j.put(place.getPlaceId(), place);
            }
            i0();
        }
    }

    private void k0() {
        if (this.f88749b.e() == null || TextUtils.isEmpty(this.f88749b.e().getCloudUserName())) {
            return;
        }
        yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), M(), "monitoring_place_list_cache_key", "monitoring_place_list_cache_key");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void Z() {
        if (this.f88749b.e() == null || TextUtils.isEmpty(this.f88749b.e().getCloudUserName())) {
            return;
        }
        yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), N(), "place_list_cache_key", "place_list_cache_key");
    }

    public void A(List<String> list) {
        this.f70364l.addAll(list);
        k0();
    }

    public void C() {
        this.f70363k.clear();
    }

    public void D() {
        this.f70364l.clear();
        k0();
    }

    public ze0.a E(final String str) {
        return e().T(new df0.l() { // from class: f80.x0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75887a.R(str, (String) obj);
            }
        });
    }

    public ze0.a F(final String str) {
        return e().T(new df0.l() { // from class: f80.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75856a.S(str, (String) obj);
            }
        });
    }

    public ze0.a G(final String str) {
        return ze0.q.h0(Boolean.valueOf(v.b(this.f70367o.getValue(), false))).T(new df0.l() { // from class: f80.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75850a.U(str, (Boolean) obj);
            }
        });
    }

    public ze0.q<List<Place>> H() {
        return I(new ThingListPageParams(0, 20));
    }

    public ze0.q<List<Place>> I(final ThingListPageParams thingListPageParams) {
        final ArrayList arrayList = new ArrayList();
        return O(thingListPageParams).i0(new df0.l() { // from class: f80.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return GeofencingRepository.V(arrayList, thingListPageParams, (PageListResult) obj);
            }
        }).B0(new df0.n() { // from class: f80.t0
            @Override // df0.n
            public final boolean test(Object obj) {
                return GeofencingRepository.W((Throwable) obj);
            }
        }).G(new df0.g() { // from class: f80.u0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75877a.X((List) obj);
            }
        }).E(new df0.g() { // from class: f80.v0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75882a.Y((Throwable) obj);
            }
        }).A(new df0.a() { // from class: f80.w0
            @Override // df0.a
            public final void run() throws Exception {
                this.f75885a.Z();
            }
        });
    }

    public ze0.a K(final String str) {
        if (!r10.d.H0().G0(J())) {
            return e().T(new df0.l() { // from class: f80.l0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f75818a.a0(str, (String) obj);
                }
            });
        }
        this.f70367o.postValue(Boolean.valueOf(r10.d.H0().b0(J())));
        return ze0.a.e();
    }

    public LiveData<Boolean> L() {
        return this.f70367o;
    }

    public List<String> M() {
        return this.f70364l;
    }

    public List<Place> N() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f70362j.values());
        } catch (Exception unused) {
            arrayList = null;
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public void d0(final String str, final String str2, final String str3) {
        B().T(new df0.l() { // from class: f80.p0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75841a.c0(str, str2, str3, (String) obj);
            }
        }).G(jf0.a.c()).C();
    }

    public void e0(List<String> list) {
        this.f70364l.removeAll(list);
        k0();
    }

    public ze0.a f0(List<String> list) {
        return ze0.q.a0(list).T(new d()).k(new c());
    }

    public void g0(List<SmartInfo> list) {
        ze0.q.m1(ze0.q.h0(list), H(), new b()).T(new a()).C();
    }
}
