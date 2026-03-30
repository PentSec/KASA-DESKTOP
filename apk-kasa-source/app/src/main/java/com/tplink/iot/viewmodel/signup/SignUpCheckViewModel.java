package com.tplink.iot.viewmodel.signup;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.libbaseui.base.utils.j;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import g80.t;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class SignUpCheckViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f62161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPIoTClientManager f62162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<Integer> f62163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<Integer> f62164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<Boolean> f62165e;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            SignUpCheckViewModel.this.f62163c.postValue(0);
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                SignUpCheckViewModel.this.f62163c.postValue(Integer.valueOf(((CloudException) th2).getErrCode()));
            } else {
                SignUpCheckViewModel.this.f62163c.postValue(-1);
            }
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            SignUpCheckViewModel.this.f62163c.postValue(0);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                SignUpCheckViewModel.this.f62163c.postValue(Integer.valueOf(((CloudException) th2).getErrCode()));
            } else {
                SignUpCheckViewModel.this.f62163c.postValue(-1);
            }
        }
    }

    class e implements df0.g<Integer> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) throws Exception {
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
            SignUpCheckViewModel.this.f62164d.postValue(Integer.valueOf(i11));
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (!(th2 instanceof CloudException)) {
                SignUpCheckViewModel.this.f62164d.postValue(-1);
                return;
            }
            CloudException cloudException = (CloudException) th2;
            if (-20104 == cloudException.getErrCode()) {
                SignUpCheckViewModel.this.f62164d.postValue(16);
            } else {
                SignUpCheckViewModel.this.f62164d.postValue(Integer.valueOf(cloudException.getErrCode()));
            }
        }
    }

    class g implements df0.g<io.reactivex.disposables.b> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            SignUpCheckViewModel.this.f62164d.setValue(null);
        }
    }

    class h implements df0.a {
        h() {
        }

        @Override // df0.a
        public void run() throws Exception {
            s30.e.p().f("");
            s30.e.p().a("");
            e70.e.t().clear();
            j.c();
            SignUpCheckViewModel.this.f62165e.postValue(Boolean.TRUE);
        }
    }

    class i implements df0.g<io.reactivex.disposables.b> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            SignUpCheckViewModel.this.f62165e.setValue(null);
        }
    }

    public SignUpCheckViewModel(@NonNull Application application) {
        super(application);
        this.f62163c = new MutableLiveData<>();
        this.f62164d = new MutableLiveData<>();
        this.f62165e = new MutableLiveData<>();
        this.f62161a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f62162b = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    @SuppressLint({"CheckResult"})
    public void r(String str) {
        if (this.f62161a.C0()) {
            this.f62161a.b0(str, com.tplink.libbaseui.base.core.h.f64139a).R0(jf0.a.c()).H(new g()).N0(new e(), new f());
        } else {
            this.f62164d.setValue(-99);
        }
    }

    public LiveData<Integer> s() {
        return this.f62164d;
    }

    public LiveData<Integer> t() {
        return this.f62163c;
    }

    public LiveData<Boolean> u() {
        return this.f62165e;
    }

    public void v() {
        this.f62162b.r2().G(jf0.a.c()).o(new i()).k(new h()).C();
    }

    public void w(String str) {
        this.f62161a.b1(str, t.e(Locale.getDefault())).G(jf0.a.c()).E(new a(), new b());
    }

    public void y(String str) {
        this.f62161a.r0(str, t.e(Locale.getDefault())).G(jf0.a.c()).E(new c(), new d());
    }
}
