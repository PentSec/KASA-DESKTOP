package com.tplink.iot.viewmodel.login;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.exception.CloudAccountV2Exception;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.IoTNetwork.TPHomeLoadingManager;
import java.util.Locale;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class LoginViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f61702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPHomeLoadingManager f61703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SingleLiveEvent<n<LoginV2Result>> f61704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<Integer> f61705d;

    class a implements df0.g<Boolean> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!bool.booleanValue()) {
                LoginViewModel.this.s();
                LoginViewModel.this.f61704c.postValue(new n(1, null));
            } else {
                LoginV2Result loginV2Result = new LoginV2Result();
                loginV2Result.setErrorCode(String.valueOf(0));
                LoginViewModel.this.f61704c.postValue(new n(0, loginV2Result));
            }
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            LoginViewModel.this.s();
            if (th2 instanceof CloudAccountV2Exception) {
                LoginViewModel.this.f61704c.postValue(new n(0, ((CloudAccountV2Exception) th2).getLoginV2Result()));
            } else if (th2 instanceof CloudException) {
                LoginViewModel.this.f61704c.postValue(new n(1, null));
            } else {
                LoginViewModel.this.f61704c.postValue(new n(1, null));
            }
        }
    }

    class c implements df0.g<io.reactivex.disposables.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            LoginViewModel.this.f61704c.setValue(null);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20662) {
                LoginViewModel.this.f61705d.postValue(5);
            } else {
                LoginViewModel.this.f61705d.postValue(2);
            }
        }
    }

    class e implements df0.a {
        e() {
        }

        @Override // df0.a
        public void run() throws Exception {
            LoginViewModel.this.f61705d.postValue(1);
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20662) {
                LoginViewModel.this.f61705d.postValue(6);
            } else {
                LoginViewModel.this.f61705d.postValue(4);
            }
        }
    }

    class g implements df0.a {
        g() {
        }

        @Override // df0.a
        public void run() throws Exception {
            LoginViewModel.this.f61705d.postValue(3);
        }
    }

    public LoginViewModel(@NonNull Application application) {
        super(application);
        this.f61704c = new SingleLiveEvent<>();
        this.f61705d = new MutableLiveData<>();
        this.f61702a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f61703b = (TPHomeLoadingManager) s7.b.a(u10.a.g(), TPHomeLoadingManager.class);
    }

    private boolean A() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    private void r(TCAccountBean tCAccountBean) {
        zp.a aVarG = u10.a.g();
        if (aVarG.e() != null) {
            String cloudUserName = aVarG.e().getCloudUserName();
            if (tCAccountBean.getCloudUserName() == null || tCAccountBean.getCloudUserName().equals(cloudUserName)) {
                return;
            }
            s7.b.b(aVarG);
            u10.a.o(cloudUserName);
            aVarG.d();
            this.f61703b = (TPHomeLoadingManager) s7.b.a(u10.a.c(tCAccountBean), TPHomeLoadingManager.class);
            this.f61702a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.f61702a.R();
    }

    @SuppressLint({"CheckResult"})
    public void B(String str, String str2) {
        TCAccountBean tCAccountBean = new TCAccountBean(str, str2);
        r(tCAccountBean);
        this.f61703b.J(tCAccountBean, h.b(), A(), false).R0(jf0.a.c()).o0(bf0.a.a()).H(new c()).N0(new a(), new b());
    }

    public LiveData<TCAccountBean> t() {
        return this.f61702a.V();
    }

    public LiveData<n<LoginV2Result>> u() {
        return this.f61704c;
    }

    public void v(String str, String str2) {
        this.f61702a.B0(str, str2, h.f64139a, h.f64140b, Locale.getDefault().toString()).G(jf0.a.c()).l(new e()).m(new d()).C();
    }

    public LiveData<Integer> w() {
        return this.f61705d;
    }

    public void y(String str, String str2) {
        this.f61702a.z0(str, str2, h.f64139a, h.f64140b, Locale.getDefault().toString()).B(new g()).E(new f()).R0(jf0.a.c()).L0();
    }

    public boolean z() {
        return this.f61702a.E0();
    }
}
