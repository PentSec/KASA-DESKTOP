package com.tplink.iot.viewmodel.account;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.repository.TCAccountRepository;
import df0.g;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class AccountPasswordVerifyViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f57924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData<n<CheckPasswordV2Result>> f57925b;

    class a implements g<CheckPasswordV2Result> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CheckPasswordV2Result checkPasswordV2Result) throws Exception {
            AccountPasswordVerifyViewModel.this.f57925b.postValue(new n(0, checkPasswordV2Result));
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            AccountPasswordVerifyViewModel.this.f57925b.postValue(new n(1, null));
        }
    }

    class c implements g<io.reactivex.disposables.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            AccountPasswordVerifyViewModel.this.f57925b.setValue(null);
        }
    }

    public AccountPasswordVerifyViewModel(@NonNull Application application) {
        super(application);
        this.f57925b = new MutableLiveData<>();
        this.f57924a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
    }

    @SuppressLint({"CheckResult"})
    public void p(String str) {
        TCAccountRepository tCAccountRepository = this.f57924a;
        tCAccountRepository.P(tCAccountRepository.d0().getCloudUserName(), str, h.f64139a).R0(jf0.a.c()).H(new c()).N0(new a(), new b());
    }

    public String q() {
        zp.a aVarG = u10.a.g();
        String email = (aVarG == null || aVarG.e() == null) ? "" : aVarG.e().getEmail();
        return ac0.b.c(email) ? email : "";
    }

    public LiveData<n<CheckPasswordV2Result>> r() {
        return this.f57925b;
    }
}
