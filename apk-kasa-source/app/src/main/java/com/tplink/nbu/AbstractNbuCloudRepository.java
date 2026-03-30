package com.tplink.nbu;

import android.util.Pair;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.AppServiceUrlBean;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.nbu.AbstractNbuCloudRepository;
import df0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import m7.k;
import n7.b;
import pd0.q;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractNbuCloudRepository extends s7.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<n7.b, q> f71573f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayList<AbstractNbuCloudRepository> f71574g = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected q f71575e;

    class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n7.b f71576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f71577b;

        a(n7.b bVar, q qVar) {
            this.f71576a = bVar;
            this.f71577b = qVar;
        }

        @Override // n7.b.a
        public void a() {
            AbstractNbuCloudRepository.i(this.f71576a);
            this.f71577b.v1();
            this.f71576a.k(this);
        }
    }

    class b implements q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n7.b f71578a;

        b(n7.b bVar) {
            this.f71578a = bVar;
        }

        @Override // pd0.q.a
        public Map<String, Pair<String, Long>> a() {
            return this.f71578a.f().isEmpty() ? this.f71578a.j().h() : this.f71578a.f();
        }

        @Override // pd0.q.a
        public ze0.q<Boolean> b(boolean z11, String str) {
            ArrayList arrayList = new ArrayList();
            Map<String, Pair<String, Long>> mapF = this.f71578a.f();
            if (!z11) {
                for (Map.Entry<String, Pair<String, Long>> entry : mapF.entrySet()) {
                    if (Objects.equals(entry.getValue().first, str)) {
                        arrayList.add(entry.getKey());
                    }
                }
            } else if (mapF.containsKey(str)) {
                arrayList.add(str);
            }
            return arrayList.isEmpty() ? ze0.q.h0(Boolean.FALSE) : AbstractNbuCloudRepository.k(this.f71578a, arrayList);
        }
    }

    public AbstractNbuCloudRepository(n7.b bVar) {
        super(bVar);
        this.f71575e = p(bVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(n7.b bVar) {
        f71573f.remove(bVar);
    }

    private static q.a j(n7.b bVar) {
        return new b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ze0.q<Boolean> k(final n7.b bVar, List<String> list) {
        k kVar = (k) bVar.i().w1(k.class);
        AppServiceUrlParams appServiceUrlParams = new AppServiceUrlParams(list);
        appServiceUrlParams.setAccountId(bVar.e().getAccountId());
        return kVar.c(bVar.h(), appServiceUrlParams).i0(new l() { // from class: nd0.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractNbuCloudRepository.n((CloudResult) obj);
            }
        }).i0(new l() { // from class: nd0.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractNbuCloudRepository.o(bVar, (AppServiceUrlListResult) obj);
            }
        });
    }

    private static boolean l(n7.b bVar, AppServiceUrlListResult appServiceUrlListResult) {
        List<AppServiceUrlBean> serviceList = appServiceUrlListResult.getServiceList();
        if (serviceList == null || serviceList.isEmpty()) {
            return false;
        }
        for (AppServiceUrlBean appServiceUrlBean : serviceList) {
            if (String.valueOf(0).equals(appServiceUrlBean.getErrorCode())) {
                bVar.e().updateAppServerMap(appServiceUrlBean.getServiceId(), new Pair<>(appServiceUrlBean.getServiceUrl(), Long.valueOf(System.currentTimeMillis() + 86400000)));
            }
        }
        for (AbstractNbuCloudRepository abstractNbuCloudRepository : f71574g) {
            if (abstractNbuCloudRepository != null && abstractNbuCloudRepository.m()) {
                abstractNbuCloudRepository.q();
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AppServiceUrlListResult n(CloudResult cloudResult) throws Exception {
        if (cloudResult.getErrorCode() == 0) {
            return (AppServiceUrlListResult) cloudResult.getResult();
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean o(n7.b bVar, AppServiceUrlListResult appServiceUrlListResult) throws Exception {
        return Boolean.valueOf(l(bVar, appServiceUrlListResult));
    }

    private static q p(n7.b bVar, AbstractNbuCloudRepository abstractNbuCloudRepository) {
        Map<n7.b, q> map = f71573f;
        q qVar = map.get(bVar);
        f71574g.add(abstractNbuCloudRepository);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(bVar, j(bVar));
        map.put(bVar, qVar2);
        r(bVar, qVar2);
        return qVar2;
    }

    private static void r(n7.b bVar, q qVar) {
        bVar.c(new a(bVar, qVar));
    }

    @Override // p7.a
    protected void d() {
        super.d();
        f71574g.remove(this);
        od0.a.a().c(this);
    }

    public boolean m() {
        return false;
    }

    public void q() {
    }
}
