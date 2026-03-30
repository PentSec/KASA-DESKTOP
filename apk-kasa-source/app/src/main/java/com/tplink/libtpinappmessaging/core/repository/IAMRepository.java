package com.tplink.libtpinappmessaging.core.repository;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.AppServiceUrlBean;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.nbu.AbstractNbuCloudRepository;
import df0.l;
import df0.n;
import io.netty.util.internal.StringUtil;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import m7.k;
import retrofit2.v;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class IAMRepository extends AbstractNbuCloudRepository {
    private static final String G = "IAMRepository";
    public static final Integer H = -1;
    private static final AtomicBoolean I = new AtomicBoolean(false);
    private static final AtomicBoolean J = new AtomicBoolean(false);
    private static final io.reactivex.subjects.c<String> K = PublishSubject.x1();
    private static final io.reactivex.subjects.c<TokenInfo> L = PublishSubject.x1();
    private List<String> A;
    private String B;
    private TokenInfo C;
    private String D;
    private String E;
    private k F;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j70.f f69641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j70.e f69642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<HitTask> f69643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<HitTask> f69644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, String> f69645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<String, String> f69646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Map<String, Integer> f69647n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Map<String, Integer> f69648o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.reactivex.disposables.a f69649p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f69650q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f69651r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f69652s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f69653t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f69654u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f69655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f69656w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f69657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f69658y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List<j70.d> f69659z;

    class a implements l<CloudResult<AppServiceUrlListResult>, t<String>> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(CloudResult<AppServiceUrlListResult> cloudResult) throws Exception {
            if (cloudResult == null || cloudResult.getResult() == null || cloudResult.getResult().getServiceList() == null || cloudResult.getResult().getServiceList().isEmpty()) {
                return q.h0("");
            }
            AppServiceUrlBean appServiceUrlBean = cloudResult.getResult().getServiceList().get(0);
            if (appServiceUrlBean == null || appServiceUrlBean.getServiceUrl() == null || appServiceUrlBean.getServiceUrl().isEmpty()) {
                return q.h0("");
            }
            String serviceUrl = appServiceUrlBean.getServiceUrl();
            IAMRepository.this.B = serviceUrl;
            IAMRepository.this.f69641h.g(serviceUrl);
            IAMRepository.this.f69642i.o(IAMRepository.this.E, IAMRepository.this.f69650q, serviceUrl);
            return q.h0(serviceUrl);
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            l70.g.b(IAMRepository.G + " loadOtherMessageList error: " + th2.getMessage());
            th2.printStackTrace();
        }
    }

    class g implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f69672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f69673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f69674c;

        g(String str, String str2, int i11) {
            this.f69672a = str;
            this.f69673b = str2;
            this.f69674c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                IAMRepository.this.E0(this.f69672a, this.f69673b, this.f69674c);
            } else {
                l70.g.a("IAC tokenInfo is not prepared!!");
            }
        }
    }

    public IAMRepository(n7.b bVar) {
        super(bVar);
        this.f69648o = new HashMap();
        this.f69650q = "";
        this.f69651r = "";
        this.f69652s = "";
        this.f69653t = false;
        this.f69654u = false;
        this.f69655v = false;
        this.f69656w = 0L;
        this.f69657x = 0;
        this.f69658y = 0;
        this.f69659z = new ArrayList();
        this.B = "";
        this.f69643j = Collections.synchronizedList(new ArrayList());
        this.f69644k = Collections.synchronizedList(new ArrayList());
        this.f69649p = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t A1(Boolean bool) throws Exception {
        return bool.booleanValue() ? U1() : q.L(new Exception("IAC tokenInfo is not prepared!!"));
    }

    @SuppressLint({"CheckResult"})
    private void B0() {
        q.h0(1).R0(jf0.a.e()).N(new n() { // from class: g70.y
            @Override // df0.n
            public final boolean test(Object obj) {
                return IAMRepository.c1((Integer) obj);
            }
        }).P(new l() { // from class: g70.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76461a.d1((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: g70.a0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                IAMRepository.e1((String) obj);
            }
        }, new df0.g() { // from class: g70.b0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                IAMRepository.f1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List B1(v vVar) throws Exception {
        if (vVar != null) {
            b2(vVar.e().values("x-authorization-jwt"), vVar.e().values("x-authorization-jwt-ttl"));
            MaterialsResult materialsResult = (MaterialsResult) vVar.a();
            if (materialsResult != null && materialsResult.getHitTaskList() != null) {
                return materialsResult.getHitTaskList();
            }
        }
        return new ArrayList();
    }

    @SuppressLint({"CheckResult"})
    private void C0() {
        q.h0(1).R0(jf0.a.e()).N(new n() { // from class: g70.g0
            @Override // df0.n
            public final boolean test(Object obj) {
                return IAMRepository.g1((Integer) obj);
            }
        }).P(new l() { // from class: g70.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76425a.h1((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: g70.j0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                IAMRepository.i1((TokenInfo) obj);
            }
        }, new df0.g() { // from class: g70.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                IAMRepository.j1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C1(List list) throws Exception {
        l70.g.b(G + " loadNotificationMessageList" + l70.e.f81742a.u(list));
        ArrayList arrayList = new ArrayList();
        for (HitTask hitTask : this.f69644k) {
            if (!TextUtils.equals(hitTask.getPushType(), "notification+webpage") && !TextUtils.equals(hitTask.getPushType(), HitTask.PushType.NOTIFICATION_MODAL)) {
                arrayList.add(hitTask);
            }
        }
        arrayList.addAll(list);
        this.f69644k = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D1(Throwable th2) throws Exception {
        l70.g.b(G + " loadNotificationMessageList error: " + th2.getMessage());
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t E1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? b1() ? v0() : w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t F1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? W1() : q.L(new Exception("IAC tokenInfo is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G1(v vVar) throws Exception {
        if (vVar != null) {
            b2(vVar.e().values("x-authorization-jwt"), vVar.e().values("x-authorization-jwt-ttl"));
            MaterialsResult materialsResult = (MaterialsResult) vVar.a();
            if (materialsResult == null || materialsResult.getHitTaskList() == null) {
                return;
            }
            l70.g.b(G + " loadOtherMessageList" + l70.e.f81742a.u(materialsResult));
            this.f69644k.clear();
            this.f69644k.addAll(materialsResult.getHitTaskList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean H1(v vVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t I1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? b1() ? v0() : w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J1(v vVar) throws Exception {
        if (vVar != null) {
            b2(vVar.e().values("x-authorization-jwt"), vVar.e().values("x-authorization-jwt-ttl"));
            MaterialsResult materialsResult = (MaterialsResult) vVar.a();
            l70.g.b("loadSplashMessageList" + l70.e.f81742a.u(materialsResult));
            if (materialsResult == null || materialsResult.getHitTaskList() == null) {
                return;
            }
            this.f69643j.clear();
            this.f69643j.addAll(materialsResult.getHitTaskList());
            this.f69642i.d(this.f69650q, materialsResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean K1(v vVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t L1(Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return q.L(new Exception("IAC server url is not prepared!!"));
        }
        q<v<MaterialsResult>> qVarK = this.f69641h.k("splash", b1() ? null : this.D);
        io.reactivex.disposables.a aVar = this.f69649p;
        Objects.requireNonNull(aVar);
        return qVarK.H(new g70.b(aVar)).G(new df0.g() { // from class: g70.c0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76414a.J1((retrofit2.v) obj);
            }
        }).i0(new l() { // from class: g70.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return IAMRepository.K1((retrofit2.v) obj);
            }
        }).R0(jf0.a.b(i70.a.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M1(io.reactivex.disposables.b bVar) throws Exception {
        B0();
    }

    private String N0() {
        return this.f69642i.getAccountId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t N1(String str) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            return q.h0(Boolean.TRUE);
        }
        l70.g.a("获取IAC service Url 失败，appEnvironment是" + this.E);
        return q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t O1(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HitTask hitTask = (HitTask) it.next();
            if (HitTask.PushType.NOTIFICATION_MODAL.equals(hitTask.getPushType())) {
                arrayList.add(hitTask);
            }
        }
        return q.a0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P1(HitTask hitTask) throws Exception {
        List<Task> taskList = hitTask.getTaskList();
        if (taskList != null) {
            for (Task task : taskList) {
                if (!TextUtils.isEmpty(task.getMaterialId()) && !this.f69646m.containsKey(task.getMaterialId()) && task.getMaterial() != null && task.isShow()) {
                    H0(task.getMaterialId(), task.getMaterial().getImageUrl(), false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Q1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? b1() ? v0() : w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R1(String str, v vVar) throws Exception {
        if (vVar != null) {
            b2(vVar.e().values("x-authorization-jwt"), vVar.e().values("x-authorization-jwt-ttl"));
            ShowedTaskResult showedTaskResult = (ShowedTaskResult) vVar.a();
            if (showedTaskResult != null) {
                h2(str, showedTaskResult.isShow());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t S1(final String str, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return q.L(new Exception("IAC tokenInfo is not prepared!!"));
        }
        q<v<ShowedTaskResult>> qVarE = this.f69641h.e(str, b1() ? null : this.D);
        io.reactivex.disposables.a aVar = this.f69649p;
        Objects.requireNonNull(aVar);
        return qVarE.H(new g70.b(aVar)).G(new df0.g() { // from class: g70.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76412a.R1(str, (retrofit2.v) obj);
            }
        }).i0(new l() { // from class: g70.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return (ShowedTaskResult) ((retrofit2.v) obj).a();
            }
        }).E(new bb.d()).R0(jf0.a.b(i70.a.a()));
    }

    private q<Boolean> Y1() {
        return K.W0(1L).H(new df0.g() { // from class: g70.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76426a.M1((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new l() { // from class: g70.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76427a.N1((String) obj);
            }
        });
    }

    private q<Boolean> Z0() {
        return L.W0(1L).H(new df0.g() { // from class: g70.u
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76457a.w1((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new l() { // from class: g70.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76458a.x1((TokenInfo) obj);
            }
        });
    }

    private boolean b1() {
        TokenInfo tokenInfo = this.C;
        return (tokenInfo == null || tokenInfo.getTtl() == null || System.currentTimeMillis() >= this.C.getTtl().longValue()) ? false : true;
    }

    private void b2(List<String> list, List<String> list2) {
        Long lValueOf = null;
        String str = list.isEmpty() ? null : list.get(0);
        try {
            if (!list2.isEmpty()) {
                lValueOf = Long.valueOf(Long.parseLong(list2.get(0)));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        TokenInfo tokenInfo = this.C;
        if (tokenInfo != null && lValueOf != null && str != null) {
            tokenInfo.setToken(str);
            this.C.setTtl(lValueOf);
        }
        this.f69642i.e(this.E, this.f69650q, this.C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c1(Integer num) throws Exception {
        return !I.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t d1(Integer num) throws Exception {
        I.set(true);
        return V0(this.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e1(String str) throws Exception {
        I.set(false);
        K.onNext(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f1(Throwable th2) throws Exception {
        I.set(false);
        K.onNext("");
    }

    private void f2(String str) {
        this.B = this.f69642i.a(str, this.f69650q);
        this.C = this.f69642i.j(str, this.f69650q);
        this.f69641h.a(this.f69650q);
        l70.f.f().l(this.f69650q);
        l70.f.f().n(this.f69641h);
        this.f69641h.j(this.C.getToken());
        this.f69641h.b(this.f88749b.e().getCountryCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean g1(Integer num) throws Exception {
        return !J.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t h1(Integer num) throws Exception {
        J.set(true);
        return a1();
    }

    private void h2(String str, boolean z11) {
        List<HitTask> list = this.f69643j;
        if (list != null) {
            Iterator<HitTask> it = list.iterator();
            while (it.hasNext()) {
                for (Task task : it.next().getTaskList()) {
                    if (task.getTaskId().equals(str)) {
                        task.setShow(z11);
                    }
                }
            }
        }
        if (this.f69644k == null || TextUtils.isEmpty(str)) {
            return;
        }
        for (HitTask hitTask : this.f69644k) {
            if (!CollectionUtils.isEmpty(hitTask.getTaskList())) {
                for (Task task2 : hitTask.getTaskList()) {
                    if (!TextUtils.isEmpty(task2.getTaskId()) && task2.getTaskId().equals(str)) {
                        task2.setShow(z11);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i1(TokenInfo tokenInfo) throws Exception {
        J.set(false);
        L.onNext(tokenInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i2(String str, String str2) {
        this.f69646m.put(str, str2);
        this.f69642i.b(this.f69646m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j1(Throwable th2) throws Exception {
        J.set(false);
        L.onNext(new TokenInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t k1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k2(String str, String str2) {
        this.f69645l.put(str, str2);
        this.f69642i.c(this.f69645l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t l1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t m1(String str, String str2, int i11, Boolean bool) throws Exception {
        return bool.booleanValue() ? G0(str, str2, i11) : q.L(new Exception("IAC tokenInfo is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(String str, String str2, int i11, r rVar) throws Exception {
        this.f69641h.d(str, str2, new e(i11, rVar), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t o1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(String str, String str2, boolean z11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            I0(str, str2, z11);
        } else {
            l70.g.a("IAC tokenInfo is not prepared!!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t q1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t r1(String str, String str2, boolean z11, Boolean bool) throws Exception {
        return bool.booleanValue() ? K0(str, str2, z11) : q.L(new Exception("IAC tokenInfo is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(String str, String str2, boolean z11, r rVar) throws Exception {
        this.f69641h.d(str, str2, new c(z11, rVar), z11);
    }

    private void t0() {
        try {
            l70.g.b("IAC -> checkOtherCacheFile: start check");
            Map<String, String> map = this.f69646m;
            if (map == null || map.isEmpty()) {
                return;
            }
            Iterator<String> it = this.f69646m.keySet().iterator();
            if (it.hasNext()) {
                String str = this.f69646m.get(it.next());
                if (str == null || l70.d.b(str)) {
                    return;
                }
                l70.g.c("IAC -> checkOtherCacheFile: clean");
                this.f69646m.clear();
                this.f69642i.b(this.f69646m);
            }
        } catch (Exception e11) {
            l70.g.a("IAC -> checkOtherCacheFile: error=" + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t t1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? b1() ? v0() : w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1(v vVar) throws Exception {
        if (vVar != null) {
            b2(vVar.e().values("x-authorization-jwt"), vVar.e().values("x-authorization-jwt-ttl"));
        }
    }

    private q<Boolean> v0() {
        if (!this.C.equals(this.f69642i.j(this.E, this.f69650q))) {
            return Z0();
        }
        if (!l70.c.b(l70.c.a(), this.C.getTtl().toString(), 7)) {
            Z0().L0();
        }
        this.f69641h.j(this.C.getToken());
        return q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t v1(String str, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return q.L(new Exception("IAC tokenInfo is not prepared!!"));
        }
        q<v<CanaryUserStatus>> qVarC = this.f69641h.c(str, b1() ? null : this.D);
        io.reactivex.disposables.a aVar = this.f69649p;
        Objects.requireNonNull(aVar);
        return qVarC.H(new g70.b(aVar)).E(new bb.d()).G(new df0.g() { // from class: g70.o
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76443a.u1((retrofit2.v) obj);
            }
        }).i0(new l() { // from class: g70.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return (CanaryUserStatus) ((retrofit2.v) obj).a();
            }
        }).R0(jf0.a.b(i70.a.a()));
    }

    private q<Boolean> w0() {
        if (this.E == null || TextUtils.isEmpty(this.f69650q) || TextUtils.isEmpty(this.D)) {
            return q.h0(Boolean.FALSE);
        }
        TokenInfo tokenInfo = this.C;
        return (tokenInfo == null || tokenInfo.getTtl() == null || this.C.getToken() == null) ? Z0() : q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(io.reactivex.disposables.b bVar) throws Exception {
        C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t x1(TokenInfo tokenInfo) throws Exception {
        if (tokenInfo != null) {
            return q.h0(Boolean.TRUE);
        }
        l70.g.a("获取IAC tokenInfo 失败，appEnvironment是" + this.E);
        return q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(TokenInfo tokenInfo) throws Exception {
        this.C = tokenInfo;
        if (tokenInfo != null) {
            this.f69641h.j(tokenInfo.getToken());
        }
        this.f69642i.e(this.E, this.f69650q, tokenInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t z1(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? w0() : q.L(new Exception("IAC server url is not prepared!!"));
    }

    public void A0(List<String> list) {
        for (String str : list) {
            this.f69642i.l(str);
            this.f69645l.remove(str);
        }
        this.f69642i.c(this.f69645l);
    }

    public void D0(String str, String str2, int i11) {
        u0().P(new l() { // from class: g70.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76460a.k1((Boolean) obj);
            }
        }).G(new g(str, str2, i11)).L0();
    }

    public void E0(String str, String str2, int i11) {
        this.f69641h.d(str2, str, new f(i11), false);
    }

    public q<k70.b> F0(final String str, final String str2, final int i11) {
        return u0().P(new l() { // from class: g70.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76416a.l1((Boolean) obj);
            }
        }).P(new l() { // from class: g70.f0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76418a.m1(str, str2, i11, (Boolean) obj);
            }
        });
    }

    public q<k70.b> G0(final String str, final String str2, final int i11) {
        return q.o(new s() { // from class: g70.m0
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f76434a.n1(str2, str, i11, rVar);
            }
        });
    }

    public void H0(final String str, final String str2, final boolean z11) {
        u0().P(new l() { // from class: g70.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76433a.o1((Boolean) obj);
            }
        }).G(new df0.g() { // from class: g70.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76438a.p1(str, str2, z11, (Boolean) obj);
            }
        }).L0();
    }

    public void I0(String str, String str2, boolean z11) {
        this.f69641h.d(str2, str, new d(z11), z11);
    }

    public q<k70.b> J0(final String str, final String str2, final boolean z11) {
        return u0().P(new l() { // from class: g70.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76449a.q1((Boolean) obj);
            }
        }).P(new l() { // from class: g70.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76451a.r1(str, str2, z11, (Boolean) obj);
            }
        });
    }

    public q<k70.b> K0(final String str, final String str2, final boolean z11) {
        return q.o(new s() { // from class: g70.l0
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f76429a.s1(str2, str, z11, rVar);
            }
        });
    }

    public String L0() {
        return this.f69650q;
    }

    public Map<String, Integer> M0() {
        return this.f69647n;
    }

    public Map<String, String> O0() {
        return this.f69646m;
    }

    public Map<String, String> P0() {
        return this.f69645l;
    }

    public q<CanaryUserStatus> Q0(final String str) {
        return u0().P(new l() { // from class: g70.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76446a.t1((Boolean) obj);
            }
        }).P(new l() { // from class: g70.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76447a.v1(str, (Boolean) obj);
            }
        });
    }

    public String R0() {
        return this.D;
    }

    public List<j70.d> S0() {
        return this.f69659z;
    }

    public String T0(String str) {
        return "nbu.iac." + str;
    }

    public q<List<HitTask>> T1() {
        return u0().P(new l() { // from class: g70.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76410a.z1((Boolean) obj);
            }
        }).P(new l() { // from class: g70.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76428a.A1((Boolean) obj);
            }
        });
    }

    public String U0() {
        return this.B;
    }

    public q<List<HitTask>> U1() {
        q<v<MaterialsResult>> qVarK = this.f69641h.k("notification+webpage,notification+modal", b1() ? null : this.D);
        io.reactivex.disposables.a aVar = this.f69649p;
        Objects.requireNonNull(aVar);
        return qVarK.H(new g70.b(aVar)).i0(new l() { // from class: g70.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76422a.B1((retrofit2.v) obj);
            }
        }).G(new df0.g() { // from class: g70.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76423a.C1((List) obj);
            }
        }).E(new df0.g() { // from class: g70.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                IAMRepository.D1((Throwable) obj);
            }
        }).R0(jf0.a.b(i70.a.a()));
    }

    public q<String> V0(String str) {
        AppServiceUrlParams appServiceUrlParams = new AppServiceUrlParams();
        appServiceUrlParams.setServiceIds(Collections.singletonList(T0(str)));
        appServiceUrlParams.setAccountId(this.f69650q);
        return this.F.c(this.f88749b.h(), appServiceUrlParams).P(new a()).R0(jf0.a.d());
    }

    public q<Boolean> V1() {
        return u0().P(new l() { // from class: g70.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76459a.E1((Boolean) obj);
            }
        }).P(new l() { // from class: g70.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76424a.F1((Boolean) obj);
            }
        });
    }

    public q<List<HitTask>> W0() {
        return q.h0(this.f69644k);
    }

    public q<Boolean> W1() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.A.size(); i11++) {
            String str = this.A.get(i11);
            if (!"splash".equals(str)) {
                sb2.append(str);
                sb2.append(StringUtil.COMMA);
            }
        }
        String strSubstring = sb2.length() != 0 ? sb2.substring(0, sb2.length() - 1) : "";
        if (strSubstring.length() == 0) {
            return q.h0(Boolean.TRUE);
        }
        q<v<MaterialsResult>> qVarK = this.f69641h.k(strSubstring, b1() ? null : this.D);
        io.reactivex.disposables.a aVar = this.f69649p;
        Objects.requireNonNull(aVar);
        return qVarK.H(new g70.b(aVar)).G(new df0.g() { // from class: g70.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76445a.G1((retrofit2.v) obj);
            }
        }).i0(new l() { // from class: g70.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return IAMRepository.H1((retrofit2.v) obj);
            }
        }).E(new b()).R0(jf0.a.b(i70.a.a()));
    }

    public List<String> X0() {
        return this.A;
    }

    public q<Boolean> X1() {
        return u0().P(new l() { // from class: g70.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76415a.I1((Boolean) obj);
            }
        }).P(new l() { // from class: g70.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76417a.L1((Boolean) obj);
            }
        });
    }

    public List<HitTask> Y0() {
        return this.f69643j;
    }

    public void Z1() {
        W0().P(new l() { // from class: g70.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return IAMRepository.O1((List) obj);
            }
        }).G(new df0.g() { // from class: g70.p0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76444a.P1((HitTask) obj);
            }
        }).E(new bb.d()).R0(jf0.a.b(i70.a.a())).L0();
    }

    public q<TokenInfo> a1() {
        return this.f69641h.h(this.D).R0(jf0.a.d()).G(new df0.g() { // from class: g70.n0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76442a.y1((TokenInfo) obj);
            }
        });
    }

    public void a2() {
        this.f69659z.clear();
    }

    public void c2(String str) {
        this.f69642i.i(str);
        this.f69641h.a(str);
        this.f69650q = str;
        f2(this.E);
    }

    public void d2(String str) {
        this.D = str;
    }

    public void e2(Application application, String str, List<String> list, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(application.getCacheDir().getAbsolutePath());
        String str4 = File.separator;
        sb2.append(str4);
        sb2.append("iamCache");
        String string = sb2.toString();
        String str5 = application.getCacheDir().getAbsolutePath() + str4 + "iamOtherCache";
        this.f69642i = new b70.c(application, string, str5);
        this.f69650q = N0();
        this.E = str;
        this.D = str2;
        this.f69651r = str3;
        this.F = (k) this.f88749b.i().w1(k.class);
        this.f69641h = new c70.a((d70.a) this.f71575e.w1(d70.a.class), string, str5);
        f2(str);
        this.f69646m = new ConcurrentHashMap();
        this.f69645l = new ConcurrentHashMap();
        this.f69647n = new ConcurrentHashMap();
        this.f69646m.putAll(this.f69642i.h());
        this.f69645l.putAll(this.f69642i.g());
        this.f69647n.putAll(this.f69642i.k());
        this.A = list;
        t0();
    }

    public void g2(String str, int i11) {
        this.f69647n.put(str, Integer.valueOf(i11));
        this.f69642i.f(this.f69647n);
    }

    public void j2(String str, int i11) {
        if (!this.f69648o.containsKey(str)) {
            this.f69648o.put(str, Integer.valueOf(i11 > 1 ? 1 : Integer.MAX_VALUE));
        } else if (this.f69648o.get(str).intValue() >= i11 - 1) {
            this.f69648o.put(str, Integer.MAX_VALUE);
        } else {
            Map<String, Integer> map = this.f69648o;
            map.put(str, Integer.valueOf(map.get(str).intValue() + 1));
        }
    }

    public void l2(final String str) {
        u0().P(new l() { // from class: g70.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76450a.Q1((Boolean) obj);
            }
        }).P(new l() { // from class: g70.t0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76455a.S1(str, (Boolean) obj);
            }
        }).L0();
    }

    public void r0(j70.d dVar) {
        if (this.f69659z.contains(dVar)) {
            return;
        }
        this.f69659z.add(dVar);
    }

    public boolean s0() {
        List<HitTask> hitTaskList;
        List<Task> taskList;
        MaterialsResult materialsResultN = this.f69642i.n(this.f69650q);
        if (materialsResultN != null && (hitTaskList = materialsResultN.getHitTaskList()) != null && hitTaskList.size() > 0 && (taskList = hitTaskList.get(0).getTaskList()) != null) {
            for (Task task : taskList) {
                if (task.getStartTime() == 0 && task.getEndTime() == 0) {
                    return true;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (task.getStartTime() <= jCurrentTimeMillis && task.getEndTime() >= jCurrentTimeMillis) {
                    return true;
                }
            }
        }
        return false;
    }

    public q<Boolean> u0() {
        String str;
        if (this.E == null || (str = this.f69650q) == null || str.isEmpty()) {
            l70.g.a("获取IAC service Url 失败，appEnvironment为空或者 mAccountId 为空");
            return q.h0(Boolean.FALSE);
        }
        String str2 = this.B;
        if (str2 == null || str2.isEmpty()) {
            return Y1();
        }
        if (!this.B.equals(this.f69642i.a(this.E, this.f69650q))) {
            return Y1();
        }
        this.f69641h.g(this.B);
        return q.h0(Boolean.TRUE);
    }

    public void x0() {
        this.f69642i.clear(this.f69650q);
        this.f69641h.clear();
        this.f69650q = "";
        this.f69643j.clear();
        this.f69644k.clear();
    }

    public boolean y0(String str) {
        List<HitTask> list = this.f69644k;
        if (list != null && !list.isEmpty()) {
            for (HitTask hitTask : this.f69644k) {
                if (TextUtils.equals(hitTask.getPushType(), HitTask.PushType.NOTIFICATION_MODAL) || TextUtils.equals(hitTask.getPushType(), "notification+webpage")) {
                    if (CollectionUtils.isEmpty(hitTask.getTaskList())) {
                        continue;
                    } else {
                        Iterator<Task> it = hitTask.getTaskList().iterator();
                        while (it.hasNext()) {
                            if (TextUtils.equals(it.next().getTaskId(), str)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void z0() {
        this.f69642i.m();
        this.f69645l.clear();
        this.f69642i.c(this.f69645l);
    }

    class c implements j70.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f69662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f69663b;

        c(boolean z11, r rVar) {
            this.f69662a = z11;
            this.f69663b = rVar;
        }

        @Override // j70.c
        public void b(String str) {
            k70.b bVar = new k70.b();
            bVar.f(false);
            this.f69663b.onNext(bVar);
        }

        @Override // j70.c
        public void c(String str, String str2) {
            l70.g.b(IAMRepository.G + " downloadSuccess \n[materialId]:" + str + " \n[fileName]:" + str2);
            if (this.f69662a) {
                IAMRepository.this.k2(str, str2);
            } else {
                IAMRepository.this.i2(str, str2);
            }
            k70.b bVar = new k70.b();
            bVar.f(true);
            bVar.d(str2);
            bVar.e(str);
            this.f69663b.onNext(bVar);
        }

        @Override // j70.c
        public void a(String str) {
        }
    }

    class d implements j70.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f69665a;

        d(boolean z11) {
            this.f69665a = z11;
        }

        @Override // j70.c
        public void c(String str, String str2) {
            l70.g.a(IAMRepository.G + " downloadSuccess \n[materialId]:" + str + " \n[fileName]:" + str2);
            if (this.f69665a) {
                IAMRepository.this.k2(str, str2);
            } else {
                IAMRepository.this.i2(str, str2);
            }
        }

        @Override // j70.c
        public void a(String str) {
        }

        @Override // j70.c
        public void b(String str) {
        }
    }

    class e implements j70.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f69667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f69668b;

        e(int i11, r rVar) {
            this.f69667a = i11;
            this.f69668b = rVar;
        }

        @Override // j70.c
        public void b(String str) {
            k70.b bVar = new k70.b();
            bVar.f(false);
            this.f69668b.onNext(bVar);
        }

        @Override // j70.c
        public void c(String str, String str2) {
            l70.g.b(IAMRepository.G + " downloadBannerResources \n[materialId]:" + str + " \n[fileName]:" + str2);
            IAMRepository.this.i2(str, str2);
            IAMRepository.this.g2(str, this.f69667a);
            k70.b bVar = new k70.b();
            bVar.f(true);
            bVar.d(str2);
            bVar.e(str);
            this.f69668b.onNext(bVar);
        }

        @Override // j70.c
        public void a(String str) {
        }
    }

    class f implements j70.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f69670a;

        f(int i11) {
            this.f69670a = i11;
        }

        @Override // j70.c
        public void c(String str, String str2) {
            l70.g.a(IAMRepository.G + " downloadBannerResource \n[materialId]:" + str + " \n[fileName]:" + str2);
            IAMRepository.this.i2(str, str2);
            IAMRepository.this.g2(str, this.f69670a);
        }

        @Override // j70.c
        public void a(String str) {
        }

        @Override // j70.c
        public void b(String str) {
        }
    }
}
