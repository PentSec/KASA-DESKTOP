package com.tplink.iot.viewmodel.login;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.libcloud.repository.TCAccountRepository;
import df0.g;
import g80.t;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class RetrieveAccountViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f61713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData<Integer> f61714b;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            RetrieveAccountViewModel.this.f61714b.postValue(0);
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                RetrieveAccountViewModel.this.f61714b.postValue(Integer.valueOf(((CloudException) th2).getErrCode()));
            } else {
                RetrieveAccountViewModel.this.f61714b.postValue(-1);
            }
        }
    }

    class c implements g<io.reactivex.disposables.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            RetrieveAccountViewModel.this.f61714b.setValue(null);
        }
    }

    public RetrieveAccountViewModel(@NonNull Application application) {
        super(application);
        this.f61714b = new MutableLiveData<>();
        this.f61713a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
    }

    public String p() {
        return this.f61713a.V().getValue().getCloudUserName();
    }

    public LiveData<Integer> q() {
        return this.f61714b;
    }

    public void r(String str) {
        this.f61713a.r0(str, t.e(Locale.getDefault())).G(jf0.a.c()).o(new c()).E(new a(), new b());
    }
}
