package com.tplink.iot.viewmodel.authflip;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.hellotp.util.b;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.libcloud.exception.CloudAccountV2Exception;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpgoogleassistant.bean.params.AuthCodeParams;
import com.tplink.libtpgoogleassistant.bean.result.AuthCodeResult;
import com.tplink.libtpgoogleassistant.bean.result.AuthResult;
import com.tplink.libtpgoogleassistant.repository.OAuthCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationResponse;
import com.tplinkra.iot.authentication.model.Authorization;
import com.tplinkra.iotclient.ClientFactory;
import g80.t;
import java.util.Locale;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class AppFlipAuthViewModel extends AndroidViewModel {
    private ThirdPartLinkNetworkType A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f57929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OAuthCloudRepository f57930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPIoTClientManager f57931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<String> f57932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<p20.a<n<LoginV2Result>>> f57933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<p20.a<Integer>> f57934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<p20.a<Integer>> f57935g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<p20.a<Integer>> f57936i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<n<LoginV2Result>> f57937k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MutableLiveData<CodeMethod> f57938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableLiveData<n<CloudResult<Void>>> f57939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MutableLiveData<p20.a<Boolean>> f57940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f57941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f57942s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f57943v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f57944w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f57945x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f57946y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ThirdPartLinkAppType f57947z;

    class a implements df0.l<CodeMethod, ze0.e> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull CodeMethod codeMethod) throws Exception {
            return CodeMethod.PUSH == codeMethod ? AppFlipAuthViewModel.this.f57929a.B0(AppFlipAuthViewModel.this.f57942s, AppFlipAuthViewModel.this.f57943v, com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString()) : AppFlipAuthViewModel.this.f57929a.A0(AppFlipAuthViewModel.this.f57942s, AppFlipAuthViewModel.this.f57943v, com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString());
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            AppFlipAuthViewModel.this.f57940q.postValue(new p20.a(Boolean.TRUE));
        }
    }

    class c implements df0.g<io.reactivex.disposables.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            AppFlipAuthViewModel.this.f57940q.postValue(null);
        }
    }

    class d extends com.tplink.hellotp.util.c {
        d(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, CreateAuthorizationResponse.class)) {
                AppFlipAuthViewModel.this.f57932d.postValue(((CreateAuthorizationResponse) iOTResponse.getData()).getAuthorization().getAuthorizationCode());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            AppFlipAuthViewModel.this.f57932d.postValue(null);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            AppFlipAuthViewModel.this.f57932d.postValue(null);
        }
    }

    class e implements df0.g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            n nVar;
            if (bool.booleanValue()) {
                LoginV2Result loginV2Result = new LoginV2Result();
                loginV2Result.setErrorCode(String.valueOf(0));
                nVar = new n(0, loginV2Result);
            } else {
                AppFlipAuthViewModel.this.I();
                nVar = new n(1, null);
            }
            AppFlipAuthViewModel.this.f57933e.postValue(new p20.a(nVar));
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            AppFlipAuthViewModel.this.I();
            AppFlipAuthViewModel.this.f57933e.postValue(new p20.a(th2 instanceof CloudAccountV2Exception ? new n(0, ((CloudAccountV2Exception) th2).getLoginV2Result()) : new n(1, null)));
        }
    }

    class g implements df0.g<Throwable> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20662) {
                AppFlipAuthViewModel.this.f57936i.postValue(new p20.a(5));
            } else {
                AppFlipAuthViewModel.this.f57936i.postValue(new p20.a(2));
            }
        }
    }

    class h implements df0.a {
        h() {
        }

        @Override // df0.a
        public void run() throws Exception {
            AppFlipAuthViewModel.this.f57936i.postValue(new p20.a(1));
        }
    }

    class i implements df0.g<Throwable> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20662) {
                AppFlipAuthViewModel.this.f57936i.postValue(new p20.a(6));
            } else {
                AppFlipAuthViewModel.this.f57936i.postValue(new p20.a(4));
            }
        }
    }

    class j implements df0.a {
        j() {
        }

        @Override // df0.a
        public void run() throws Exception {
            AppFlipAuthViewModel.this.f57936i.postValue(new p20.a(3));
        }
    }

    class k implements df0.g<Throwable> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudAccountV2Exception) {
                AppFlipAuthViewModel.this.f57937k.postValue(new n(0, ((CloudAccountV2Exception) th2).getLoginV2Result()));
            } else {
                AppFlipAuthViewModel.this.f57937k.postValue(new n(1, null));
            }
        }
    }

    class l implements df0.g<Boolean> {
        l() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!bool.booleanValue()) {
                AppFlipAuthViewModel.this.f57937k.postValue(new n(1, null));
                return;
            }
            LoginV2Result loginV2Result = new LoginV2Result();
            loginV2Result.setErrorCode(String.valueOf(0));
            AppFlipAuthViewModel.this.f57937k.postValue(new n(0, loginV2Result));
        }
    }

    public AppFlipAuthViewModel(@NonNull Application application) {
        super(application);
        this.f57932d = new MutableLiveData<>();
        this.f57933e = new SingleLiveEvent<>();
        this.f57934f = new MutableLiveData<>();
        this.f57935g = new MutableLiveData<>();
        this.f57936i = new MutableLiveData<>();
        this.f57937k = new MutableLiveData<>();
        this.f57938o = new MutableLiveData<>();
        this.f57939p = new MutableLiveData<>();
        this.f57940q = new MutableLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f57929a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f57930b = (OAuthCloudRepository) s7.b.c(aVarG).a(OAuthCloudRepository.class);
        this.f57931c = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        w0(O());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.f57929a.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(Integer num) throws Exception {
        int i11;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            i11 = 16;
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    i11 = 17;
                } else if (iIntValue == 3) {
                    i11 = 19;
                }
            }
        } else {
            i11 = 18;
        }
        this.f57934f.postValue(new p20.a<>(Integer.valueOf(i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f57934f.postValue(new p20.a<>(Integer.valueOf(((CloudException) th2).getErrCode())));
        } else {
            this.f57934f.postValue(new p20.a<>(-1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(AuthResult authResult) throws Exception {
        qb0.a.f("getAuthCode", "result=" + xc0.b.g(authResult));
        if (authResult == null) {
            this.f57932d.postValue(null);
            return;
        }
        if (authResult.getErrorCode() != 0) {
            this.f57932d.postValue(null);
            return;
        }
        AuthCodeResult authCodeResult = (AuthCodeResult) authResult.getResult();
        if (authCodeResult != null) {
            this.f57932d.postValue(authCodeResult.getAuthCode());
        } else {
            this.f57932d.postValue(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(Throwable th2) throws Exception {
        th2.printStackTrace();
        qb0.a.f("getAuthCode", "result=error");
        this.f57932d.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f57939p.postValue(new n<>(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(Throwable th2) throws Exception {
        if (!(th2 instanceof CloudException)) {
            this.f57939p.postValue(new n<>(1, null));
        } else {
            CloudResult cloudResult = new CloudResult();
            cloudResult.setErrorCode(((CloudException) th2).getErrCode());
            this.f57939p.postValue(new n<>(1, cloudResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0() throws Exception {
        this.f57935g.postValue(new p20.a<>(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f57935g.postValue(new p20.a<>(Integer.valueOf(((CloudException) th2).getErrCode())));
        } else {
            this.f57935g.postValue(new p20.a<>(-1));
        }
    }

    @SuppressLint({"CheckResult"})
    public void G(String str) {
        if (this.f57929a.C0()) {
            this.f57929a.b0(str, com.tplink.libbaseui.base.core.h.f64139a).R0(jf0.a.c()).N0(new df0.g() { // from class: iy.e
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f79636a.f0((Integer) obj);
                }
            }, new df0.g() { // from class: iy.f
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f79637a.g0((Throwable) obj);
                }
            });
        } else {
            this.f57934f.setValue(new p20.a<>(-99));
        }
    }

    public void H(String str) {
        this.f57929a.N(this.f57942s, this.f57943v, com.tplink.libbaseui.base.core.h.f64139a, this.f57944w, this.f57938o.getValue().getType(), str, true).R0(jf0.a.c()).G(new l()).E(new k()).L0();
    }

    public String J() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = u10.a.g();
        if (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) {
            return null;
        }
        return tCAccountBeanE.getToken();
    }

    public ThirdPartLinkAppType K() {
        return this.f57947z;
    }

    public MutableLiveData<String> L() {
        return this.f57932d;
    }

    public LiveData<p20.a<Integer>> M() {
        return this.f57934f;
    }

    public LiveData<n<LoginV2Result>> N() {
        return this.f57937k;
    }

    public String O() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = u10.a.g();
        if (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) {
            return null;
        }
        return tCAccountBeanE.getCloudUserName();
    }

    public MutableLiveData<CodeMethod> P() {
        return this.f57938o;
    }

    public boolean Q() {
        return this.f57946y;
    }

    public void R(Authorization authorization) {
        zd0.a aVarR = zd0.a.r();
        CreateAuthorizationRequest createAuthorizationRequest = new CreateAuthorizationRequest();
        authorization.setEmail(u10.a.i());
        authorization.setPassword(u10.a.j());
        if (TextUtils.isEmpty(authorization.getScope())) {
            authorization.setScope("device_control");
        }
        createAuthorizationRequest.setAuthorization(authorization);
        createAuthorizationRequest.setImplicitAuth(true);
        UserContext userContextO = td0.c.o(aVarR);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(createAuthorizationRequest).userContext(userContextO).build(), new d(new b.C0358b().j(userContextO).f()));
    }

    public LiveData<p20.a<Boolean>> S() {
        return this.f57940q;
    }

    public LiveData<p20.a<n<LoginV2Result>>> T() {
        return this.f57933e;
    }

    public String U() {
        return this.f57945x;
    }

    public ThirdPartLinkNetworkType V() {
        return this.A;
    }

    public LiveData<p20.a<Integer>> W() {
        return this.f57935g;
    }

    @SuppressLint({"CheckResult"})
    public void X(AuthCodeParams authCodeParams) {
        this.f57930b.g(authCodeParams).N0(new df0.g() { // from class: iy.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79634a.h0((AuthResult) obj);
            }
        }, new df0.g() { // from class: iy.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79635a.i0((Throwable) obj);
            }
        });
    }

    public String Y() {
        return !TextUtils.isEmpty(this.f57942s) ? this.f57942s : "";
    }

    public void Z() {
        q.h0(this.f57938o.getValue()).T(new a()).l(new df0.a() { // from class: iy.a
            @Override // df0.a
            public final void run() throws Exception {
                this.f79632a.j0();
            }
        }).m(new df0.g() { // from class: iy.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79633a.k0((Throwable) obj);
            }
        }).G(jf0.a.c()).C();
    }

    public LiveData<p20.a<Integer>> a0() {
        return this.f57936i;
    }

    public LiveData<n<CloudResult<Void>>> b0() {
        return this.f57939p;
    }

    public void c0(String str, String str2) {
        this.f57929a.B0(str, str2, com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString()).l(new h()).m(new g()).G(jf0.a.c()).C();
    }

    public void d0() {
        this.f57929a.z0(this.f57942s, this.f57943v, com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString()).B(new j()).E(new i()).R0(jf0.a.c()).L0();
    }

    public String e0() {
        return this.f57941r;
    }

    @SuppressLint({"CheckResult"})
    public void n0(String str, String str2) {
        TCAccountBean tCAccountBean = new TCAccountBean(str, str2);
        m10.a aVarB = com.tplink.libbaseui.base.core.h.b();
        this.f57929a.L0(tCAccountBean, aVarB.b(), aVarB.i(), aVarB.h(), aVarB.g(), aVarB.f(), aVarB.c(), false).R0(jf0.a.c()).N0(new e(), new f());
    }

    public void o0() {
        this.f57931c.r2().o(new c()).k(new b()).C();
    }

    @SuppressLint({"CheckResult"})
    public void p0(String str) {
        this.f57929a.r0(str, t.e(Locale.getDefault())).G(jf0.a.c()).E(new df0.a() { // from class: iy.g
            @Override // df0.a
            public final void run() throws Exception {
                this.f79638a.l0();
            }
        }, new df0.g() { // from class: iy.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79639a.m0((Throwable) obj);
            }
        });
    }

    public void q0(ThirdPartLinkAppType thirdPartLinkAppType) {
        this.f57947z = thirdPartLinkAppType;
    }

    public void r0(CodeMethod codeMethod) {
        this.f57938o.setValue(codeMethod);
    }

    public void s0(boolean z11) {
        this.f57946y = z11;
    }

    public void t0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.f57942s;
        }
        this.f57945x = str;
    }

    public void u0(String str) {
        this.f57944w = str;
    }

    public void v0(ThirdPartLinkNetworkType thirdPartLinkNetworkType) {
        this.A = thirdPartLinkNetworkType;
    }

    public void w0(String str) {
        this.f57942s = str;
    }

    public void x0(String str) {
        this.f57943v = str;
    }

    public void y0(String str) {
        this.f57941r = str;
    }
}
