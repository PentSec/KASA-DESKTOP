package com.tplink.libtpnetwork.IoTNetwork.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthResult;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import com.tplink.iot.cloud.bean.aclauth.result.OtherAppThingsResult;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.AclAuthRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class AclAuthRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final yp.b f70268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<AclAuthStatusResult> f70269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MutableLiveData<List<ThingInfo>> f70270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final MutableLiveData<List<String>> f70271m;

    public AclAuthRepository(zp.a aVar) {
        super(aVar);
        this.f70269k = new MutableLiveData<>();
        this.f70270l = new MutableLiveData<>();
        this.f70271m = new MutableLiveData<>();
        this.f70268j = (yp.b) aVar.p().w1(yp.b.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t A(String str) throws Exception {
        return this.f70268j.G0(str).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f70269k.postValue(new AclAuthStatusResult(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t C(String str) throws Exception {
        return this.f70268j.n0(str).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(Throwable th2) throws Exception {
        qb0.a.g("AclAuthRepository", th2, "getOtherAppThingsList error msg: " + (th2 == null ? "" : th2.getMessage()), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t E(String str) throws Exception {
        return this.f70268j.D0(str).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(OtherAppThingsResult otherAppThingsResult) throws Exception {
        List<String> thingNames = otherAppThingsResult.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            qb0.a.f("AclAuthRepository", "getOtherAppThingsList is empty ");
            this.f70271m.postValue(new ArrayList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            arrayList.add(ac0.a.h(it.next()));
        }
        this.f70271m.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t G(String str) throws Exception {
        return this.f70268j.u(str, 0, 500).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(PageListResult pageListResult) throws Exception {
        this.f70270l.postValue(pageListResult.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I(Throwable th2) throws Exception {
        qb0.a.g("AclAuthRepository", th2, "getOtherBrandThings error msg: " + (th2 == null ? "" : th2.getMessage()), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t y(String str) throws Exception {
        return this.f70268j.K0(str).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(AclAuthResult aclAuthResult) throws Exception {
        this.f70269k.postValue(new AclAuthStatusResult(1, aclAuthResult.getTimestamp()));
    }

    public ze0.q<AclAuthResult> q() {
        return e().P(new df0.l() { // from class: f80.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75813a.y((String) obj);
            }
        }).G(new df0.g() { // from class: f80.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75817a.z((AclAuthResult) obj);
            }
        });
    }

    public ze0.q<AclAuthResult> r() {
        return e().P(new df0.l() { // from class: f80.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75754a.A((String) obj);
            }
        }).B(new df0.a() { // from class: f80.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f75761a.B();
            }
        });
    }

    public ze0.q<AclAuthStatusResult> s() {
        ze0.q<R> qVarP = e().P(new df0.l() { // from class: f80.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75800a.C((String) obj);
            }
        });
        final MutableLiveData<AclAuthStatusResult> mutableLiveData = this.f70269k;
        Objects.requireNonNull(mutableLiveData);
        return qVarP.G(new df0.g() { // from class: f80.j
            @Override // df0.g
            public final void accept(Object obj) {
                mutableLiveData.postValue((AclAuthStatusResult) obj);
            }
        });
    }

    public LiveData<AclAuthStatusResult> t() {
        return this.f70269k;
    }

    public ze0.q<OtherAppThingsResult> u() {
        return e().P(new df0.l() { // from class: f80.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75745a.E((String) obj);
            }
        }).G(new df0.g() { // from class: f80.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75766a.F((OtherAppThingsResult) obj);
            }
        }).E(new df0.g() { // from class: f80.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AclAuthRepository.D((Throwable) obj);
            }
        });
    }

    public LiveData<List<String>> v() {
        return this.f70271m;
    }

    public LiveData<List<ThingInfo>> w() {
        return this.f70270l;
    }

    public ze0.q<PageListResult<ThingInfo>> x() {
        return e().P(new df0.l() { // from class: f80.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75775a.G((String) obj);
            }
        }).G(new df0.g() { // from class: f80.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75781a.H((PageListResult) obj);
            }
        }).E(new df0.g() { // from class: f80.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AclAuthRepository.I((Throwable) obj);
            }
        });
    }
}
