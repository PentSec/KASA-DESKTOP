package com.tplink.iot.viewmodel.account;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libcloud.repository.TCAccountRepository;
import df0.g;

/* JADX INFO: loaded from: classes5.dex */
public class AccountChangeNameViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f57886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<String> f57888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<Integer> f57889d;

    class a implements Observer<TCAccountBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean == null) {
                AccountChangeNameViewModel.this.f57888c.setValue("");
                return;
            }
            AccountChangeNameViewModel.this.f57887b = tCAccountBean.getCloudUserName();
            AccountChangeNameViewModel.this.f57888c.setValue(tCAccountBean.getNickName());
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            AccountChangeNameViewModel.this.f57889d.postValue(0);
        }
    }

    class c implements g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            AccountChangeNameViewModel.this.f57889d.postValue(1);
        }
    }

    class d implements g<io.reactivex.disposables.b> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            AccountChangeNameViewModel.this.f57889d.setValue(-1);
        }
    }

    public AccountChangeNameViewModel(@NonNull Application application) {
        super(application);
        this.f57887b = null;
        this.f57888c = new MediatorLiveData<>();
        this.f57889d = new MutableLiveData<>();
        TCAccountRepository tCAccountRepository = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f57886a = tCAccountRepository;
        this.f57888c.addSource(tCAccountRepository.V(), new a());
    }

    public void r(String str) {
        if (TextUtils.isEmpty(this.f57887b)) {
            this.f57889d.setValue(1);
        } else {
            this.f57886a.k1(this.f57887b, str).G(jf0.a.c()).o(new d()).E(new b(), new c());
        }
    }

    public LiveData<String> s() {
        return this.f57888c;
    }

    public LiveData<Integer> t() {
        return this.f57889d;
    }
}
