package com.tplink.libtpanalytics.net;

import android.content.Context;
import com.google.gson.Gson;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.AppServiceUrlBean;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.params.DataCollectRequestParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.cloud.define.CloudException;
import df0.l;
import df0.n;
import i40.j;
import io.reactivex.subjects.PublishSubject;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import m7.k;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class TPCloudManager extends s7.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Gson f68009j = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicBoolean f68010k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final io.reactivex.subjects.c<Boolean> f68011l = PublishSubject.x1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f68012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w30.c f68013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f68014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f68015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f68016i;

    class a implements l<Throwable, t<? extends CloudResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f68017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DataCollectRequestParams f68018b;

        a(String str, DataCollectRequestParams dataCollectRequestParams) {
            this.f68017a = str;
            this.f68018b = dataCollectRequestParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<CloudResult> apply(Throwable th2) throws Exception {
            if (!(th2 instanceof CloudException) || ((CloudException) th2).getErrCode() != -20212) {
                return q.L(th2);
            }
            j.j(TPCloudManager.this.f68014g).p(this.f68017a, "");
            return TPCloudManager.this.q(this.f68017a, this.f68018b);
        }
    }

    class b implements l<Boolean, t<? extends String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f68020a;

        b(String str) {
            this.f68020a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<? extends String> apply(Boolean bool) throws Exception {
            String strH;
            return (!bool.booleanValue() || (strH = j.j(TPCloudManager.this.f68014g).h(this.f68020a)) == null || strH.isEmpty()) ? q.L(new Exception("get IAC service url failed")) : q.h0(strH);
        }
    }

    class c implements n<Boolean> {
        c() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TPCloudManager.f68011l.onNext(Boolean.TRUE);
            TPCloudManager.f68010k.set(false);
        }
    }

    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            TPCloudManager.f68011l.onNext(Boolean.FALSE);
        }
    }

    class f implements l<String, String> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) throws Exception {
            TPCloudManager.f68011l.onNext(Boolean.TRUE);
            return str;
        }
    }

    class g implements l<CloudResult<AppServiceUrlListResult>, t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f68026a;

        g(String str) {
            this.f68026a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(CloudResult<AppServiceUrlListResult> cloudResult) throws Exception {
            AppServiceUrlBean appServiceUrlBean;
            if (cloudResult == null || cloudResult.getResult() == null || cloudResult.getResult().getServiceList() == null || cloudResult.getResult().getServiceList().isEmpty() || (appServiceUrlBean = cloudResult.getResult().getServiceList().get(0)) == null || appServiceUrlBean.getServiceUrl() == null) {
                return q.h0("");
            }
            String serviceUrl = appServiceUrlBean.getServiceUrl();
            j.j(TPCloudManager.this.f68014g).p(this.f68026a, serviceUrl);
            return q.h0(serviceUrl);
        }
    }

    public TPCloudManager(n7.b bVar) {
        super(bVar);
        this.f68015h = new AtomicInteger(0);
        this.f68016i = false;
        this.f68012e = (k) bVar.i().w1(k.class);
    }

    private q<String> k(String str) {
        AppServiceUrlParams appServiceUrlParams = new AppServiceUrlParams();
        appServiceUrlParams.setServiceIds(Collections.singletonList("basic.big-data.tracking"));
        appServiceUrlParams.setAccountId(str);
        return this.f68012e.c(this.f88749b.h(), appServiceUrlParams).P(new g(str));
    }

    private String l(DataCollectRequestParams dataCollectRequestParams) {
        String strE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis() / 1000);
        String strA = "";
        sb2.append("");
        String string = sb2.toString();
        String str = this.f68015h.getAndAdd(1) + "";
        try {
            strE = j40.b.e(f68009j.u(dataCollectRequestParams));
        } catch (Exception e11) {
            e11.printStackTrace();
            strE = "";
        }
        try {
            strA = j40.a.a(strE + "\n" + string + "\n" + str + "\n/api/v2/data/app/uploadBasicData", this.f68013f.l());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return "Id=" + str + ",TimeStamp=" + string + ",AccessKey=" + this.f68013f.a() + ",Signature=" + strA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t n(String str, DataCollectRequestParams dataCollectRequestParams, String str2) throws Exception {
        if (str == null) {
            str = "";
        }
        dataCollectRequestParams.setAccountId(str);
        return this.f68012e.g(str2, l(dataCollectRequestParams), dataCollectRequestParams);
    }

    private q<String> o(String str) {
        AtomicBoolean atomicBoolean = f68010k;
        if (atomicBoolean.get()) {
            return f68011l.W0(1L).N(new c()).W0(1L).P(new b(str));
        }
        atomicBoolean.set(true);
        return k(str).i0(new f()).E(new e()).A(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<CloudResult> q(final String str, final DataCollectRequestParams dataCollectRequestParams) {
        return j(str).P(new l() { // from class: h40.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f77037a.n(str, dataCollectRequestParams, (String) obj);
            }
        });
    }

    public q<String> j(String str) {
        if (str == null || str.isEmpty()) {
            return q.h0(this.f68013f.e());
        }
        String strH = j.j(this.f68014g).h(str);
        return (strH == null || strH.isEmpty()) ? o(str) : q.h0(strH);
    }

    public void m(w30.c cVar, Context context) {
        if (this.f68016i) {
            return;
        }
        this.f68013f = cVar;
        this.f68016i = true;
        this.f68014g = context;
    }

    public q<CloudResult> p(DataCollectRequestParams dataCollectRequestParams, String str) {
        return q(str, dataCollectRequestParams).q0(new a(str, dataCollectRequestParams));
    }
}
