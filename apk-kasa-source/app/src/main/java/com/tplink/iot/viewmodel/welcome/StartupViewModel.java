package com.tplink.iot.viewmodel.welcome;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libbaseui.base.core.FragmentStateReceiver;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libcloud.exception.CloudAccountV2Exception;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libcloud.repository.TCProtocolRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPHomeLoadingManager;

/* JADX INFO: loaded from: classes5.dex */
public class StartupViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r10.d f62367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TCProtocolRepository f62368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TCAccountRepository f62369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPHomeLoadingManager f62370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<Boolean> f62371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediatorLiveData<Integer> f62372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62373g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62374i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62375k;

    class a implements df0.g<Boolean> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            l.k();
            FragmentStateReceiver.i();
        }
    }

    class b implements df0.g<Boolean> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            StartupViewModel.this.F(bool);
        }
    }

    class c implements df0.g<io.reactivex.disposables.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            StartupViewModel.this.f62373g = System.currentTimeMillis();
        }
    }

    class d implements df0.g<Boolean> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                StartupViewModel.this.f62372f.postValue(0);
            } else {
                StartupViewModel.this.u();
                StartupViewModel.this.f62372f.postValue(1);
            }
        }
    }

    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudAccountV2Exception) {
                StartupViewModel.this.u();
                StartupViewModel.this.f62372f.postValue(1);
            } else {
                StartupViewModel.this.D();
                StartupViewModel.this.f62372f.setValue(2);
            }
        }
    }

    class f implements df0.a {
        f() {
        }

        @Override // df0.a
        public void run() throws Exception {
            StartupViewModel.this.f62375k = false;
        }
    }

    class g implements df0.g<io.reactivex.disposables.b> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            StartupViewModel.this.f62372f.setValue(null);
        }
    }

    public StartupViewModel(@NonNull Application application) {
        super(application);
        this.f62371e = new MutableLiveData<>();
        this.f62372f = new MediatorLiveData<>();
        this.f62374i = false;
        this.f62375k = false;
        this.f62367a = r10.d.H0();
        zp.a aVarG = u10.a.g();
        this.f62368b = (TCProtocolRepository) s7.b.a(aVarG, TCProtocolRepository.class);
        this.f62369c = (TCAccountRepository) s7.b.a(aVarG, TCAccountRepository.class);
        this.f62370d = (TPHomeLoadingManager) s7.b.a(aVarG, TPHomeLoadingManager.class);
    }

    private boolean A() {
        TCAccountBean tCAccountBeanD0 = this.f62369c.d0();
        if (tCAccountBeanD0 == null || TextUtils.isEmpty(tCAccountBeanD0.getCloudUserName())) {
            return false;
        }
        TCAccountBean tCAccountBeanH0 = this.f62367a.h0();
        return ((TextUtils.isEmpty(tCAccountBeanD0.getPassword()) || tCAccountBeanH0 == null || TextUtils.isEmpty(tCAccountBeanH0.getPassword())) && TextUtils.isEmpty(tCAccountBeanD0.getToken())) ? false : true;
    }

    private boolean B() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.f62369c.W0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(Boolean bool) {
        this.f62373g = System.currentTimeMillis() - this.f62373g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        this.f62369c.R();
    }

    private boolean y() {
        return kt.c.f() || m.i();
    }

    @SuppressLint({"CheckResult"})
    public void C(boolean z11) {
        this.f62375k = true;
        this.f62374i = true;
        boolean zY = y();
        boolean zE0 = z11 ? this.f62369c.E0() : this.f62369c.F0();
        boolean zG = wb0.b.g(getApplication());
        if (!m.i() && !zG) {
            qb0.a.d("StartupViewModel", "isNetworkAvailable=false");
            D();
            this.f62374i = false;
            this.f62372f.setValue(2);
            return;
        }
        qb0.a.d("StartupViewModel", "isAgreePrivacy=" + zY + "isAccountInfoValid=" + zE0);
        if (!zY || !zE0) {
            qb0.a.d("StartupViewModel", "verify not match");
            u();
            this.f62374i = false;
            this.f62372f.setValue(1);
            return;
        }
        if (!m.i()) {
            this.f62370d.K(this.f62369c.d0(), h.b(), B()).R0(jf0.a.c()).H(new g()).A(new f()).N0(new d(), new e());
            return;
        }
        this.f62372f.postValue(0);
        this.f62375k = false;
        this.f62369c.Q();
        this.f62370d.s(this.f62369c.d0(), h.b(), B());
    }

    public void E() {
        if (!this.f62374i) {
            this.f62371e.setValue(Boolean.valueOf(A() && y()));
        } else {
            if (this.f62375k) {
                return;
            }
            this.f62371e.setValue(Boolean.FALSE);
        }
    }

    public LiveData<Integer> v() {
        return this.f62372f;
    }

    public LiveData<Boolean> w() {
        return this.f62371e;
    }

    @SuppressLint({"CheckResult"})
    public void z() {
        this.f62368b.f().H(new c()).G(new b()).R0(jf0.a.c()).M0(new a());
    }
}
