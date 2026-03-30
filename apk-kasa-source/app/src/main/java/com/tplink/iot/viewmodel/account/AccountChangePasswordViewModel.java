package com.tplink.iot.viewmodel.account;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.repository.TCAccountRepository;
import df0.g;
import kotlinx.coroutines.j0;
import x7.i;

/* JADX INFO: loaded from: classes5.dex */
public class AccountChangePasswordViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f57894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<Integer> f57897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.b f57898e;

    class a implements Observer<TCAccountBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean != null) {
                AccountChangePasswordViewModel.this.f57895b = tCAccountBean.getCloudUserName();
                AccountChangePasswordViewModel.this.f57896c = tCAccountBean.getPassword();
            }
        }
    }

    class b implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f57900a;

        class a implements df0.a {
            a() {
            }

            @Override // df0.a
            public void run() throws Exception {
                j0 j0VarD = io.b.d(io.b.c());
                com.tplink.hellotp.domain.device.authentication.a aVar = (com.tplink.hellotp.domain.device.authentication.a) i.u().h().get(com.tplink.hellotp.domain.device.authentication.a.class);
                aVar.c(j0VarD);
                aVar.s0(AccountChangePasswordViewModel.this.f57896c);
            }
        }

        b(String str) {
            this.f57900a = str;
        }

        @Override // df0.a
        public void run() throws Exception {
            AccountChangePasswordViewModel.this.f57897d.postValue(0);
            AccountChangePasswordViewModel.this.f57894a.M0(AccountChangePasswordViewModel.this.f57895b, this.f57900a, h.f64139a, h.f64140b, h.f64146h, h.f64147i, h.f64141c, h.f64142d, false).R0(jf0.a.c()).B(new a()).L0();
        }
    }

    class c implements g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            t7.a.i();
            AccountChangePasswordViewModel.this.f57897d.postValue(-1);
        }
    }

    class d implements g<io.reactivex.disposables.b> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            AccountChangePasswordViewModel.this.f57897d.setValue(null);
        }
    }

    public AccountChangePasswordViewModel(@NonNull Application application) {
        super(application);
        this.f57895b = null;
        this.f57896c = null;
        this.f57897d = new MediatorLiveData<>();
        this.f57898e = null;
        TCAccountRepository tCAccountRepository = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f57894a = tCAccountRepository;
        this.f57897d.addSource(tCAccountRepository.V(), new a());
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        io.reactivex.disposables.b bVar = this.f57898e;
        if (bVar != null) {
            bVar.dispose();
        }
        super.onCleared();
    }

    public LiveData<Integer> u() {
        return this.f57897d;
    }

    public void v(String str) {
        this.f57898e = this.f57894a.V0(this.f57895b, this.f57896c, str).G(jf0.a.c()).o(new d()).E(new b(str), new c());
    }
}
