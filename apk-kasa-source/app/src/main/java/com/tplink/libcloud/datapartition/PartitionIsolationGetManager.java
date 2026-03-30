package com.tplink.libcloud.datapartition;

import android.text.TextUtils;
import android.util.Pair;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.libcloud.datapartition.PartitionIsolationGetManager;
import com.tplink.libcloud.repository.TCAccountRepository;
import df0.g;
import df0.l;
import df0.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import m7.k;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class PartitionIsolationGetManager extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, io.reactivex.subjects.c<f>> f65366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, AtomicBoolean> f65367f;

    class a implements l<f, Boolean> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(f fVar) throws Exception {
            return Boolean.valueOf(fVar.f65379a == 1);
        }
    }

    class b implements n<f> {
        b() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(f fVar) throws Exception {
            return (fVar == null || fVar.f65379a == 0) ? false : true;
        }
    }

    class c implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.reactivex.subjects.c f65370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f65371b;

        c(io.reactivex.subjects.c cVar, AtomicBoolean atomicBoolean) {
            this.f65370a = cVar;
            this.f65371b = atomicBoolean;
        }

        @Override // df0.a
        public void run() throws Exception {
            this.f65370a.onNext(new f(0));
            this.f65371b.set(false);
        }
    }

    class d implements g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.reactivex.subjects.c f65373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65374b;

        d(io.reactivex.subjects.c cVar, String str) {
            this.f65373a = cVar;
            this.f65374b = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            this.f65373a.onNext(new f(-1));
            if (th2 != null) {
                p10.a.a("PartitionIsolationGetManager", "refreshIsolationDomainUrl serviceId=" + this.f65374b + " error=" + th2.getMessage());
            }
        }
    }

    class e implements l<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.reactivex.subjects.c f65376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65377b;

        e(io.reactivex.subjects.c cVar, String str) {
            this.f65376a = cVar;
            this.f65377b = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            this.f65376a.onNext(new f(1));
            p10.a.a("PartitionIsolationGetManager", "refreshIsolationDomainUrl serviceId=" + this.f65377b + " success");
            return Boolean.TRUE;
        }
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65379a;

        public f(int i11) {
            this.f65379a = i11;
        }
    }

    public PartitionIsolationGetManager(n7.b bVar) {
        super(bVar);
        this.f65366e = new HashMap();
        this.f65367f = new HashMap();
        g();
    }

    private void g() {
        for (Map.Entry<String, Pair<String, Long>> entry : this.f88749b.f().entrySet()) {
            this.f65366e.put(entry.getKey(), io.reactivex.subjects.a.x1().v1());
            this.f65367f.put(entry.getKey(), new AtomicBoolean(false));
        }
    }

    private String h(String str) {
        Map<String, Pair<String, Long>> mapF = this.f88749b.f();
        if (mapF.containsKey(str)) {
            return str;
        }
        for (Map.Entry<String, Pair<String, Long>> entry : mapF.entrySet()) {
            Pair<String, Long> value = entry.getValue();
            if (value != null && TextUtils.equals((CharSequence) value.first, str)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AppServiceUrlResult i(CloudResult cloudResult) throws Exception {
        if (cloudResult.getErrorCode() == 0) {
            return (AppServiceUrlResult) cloudResult.getResult();
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean j(AppServiceUrlResult appServiceUrlResult) throws Exception {
        Map<String, String> serviceUrls = appServiceUrlResult.getServiceUrls();
        if (serviceUrls == null || serviceUrls.isEmpty()) {
            return Boolean.FALSE;
        }
        p10.a.a("PartitionIsolationGetManager", "refreshIsolationDomainUrl appServiceUrlListResult " + xc0.b.i(serviceUrls));
        l(serviceUrls);
        return Boolean.TRUE;
    }

    private q<Boolean> k(String str) {
        k kVar = (k) this.f88749b.i().w1(k.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return kVar.h(this.f88749b.h(), new AppServiceUrlParams(arrayList)).i0(new l() { // from class: o10.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return PartitionIsolationGetManager.i((CloudResult) obj);
            }
        }).i0(new l() { // from class: o10.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f83822a.j((AppServiceUrlResult) obj);
            }
        });
    }

    public q<Boolean> b(String str) {
        String strH = h(str);
        if (TextUtils.isEmpty(strH)) {
            return q.h0(Boolean.FALSE);
        }
        AtomicBoolean atomicBoolean = this.f65367f.get(strH);
        if (atomicBoolean == null) {
            return q.h0(Boolean.FALSE);
        }
        io.reactivex.subjects.c<f> cVar = this.f65366e.get(strH);
        if (cVar == null) {
            return q.h0(Boolean.FALSE);
        }
        if (atomicBoolean.get()) {
            return cVar.N(new b()).W0(1L).i0(new a());
        }
        atomicBoolean.set(true);
        p10.a.a("PartitionIsolationGetManager", "refreshIsolationDomainUrl serviceId=" + str);
        return k(strH).i0(new e(cVar, str)).E(new d(cVar, str)).A(new c(cVar, atomicBoolean));
    }

    public void l(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        TCAccountBean tCAccountBeanE = this.f88749b.e();
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            map2.put(str, new Pair<>(map.get(str), Long.valueOf(System.currentTimeMillis() + 86400000)));
        }
        tCAccountBeanE.setAppServerMap(map2);
        ((TCAccountRepository) s7.b.a(this.f88749b, TCAccountRepository.class)).c1();
        p10.a.a("PartitionIsolationGetManager", "saveCurrentAccountServerUrlMap= " + xc0.b.i(tCAccountBeanE.getAppServerMap()));
    }
}
