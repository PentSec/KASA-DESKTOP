package com.tplink.iot.viewmodel.signup;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libcloud.repository.TCProtocolRepository;
import df0.g;
import df0.l;
import g80.t;
import java.util.HashMap;
import java.util.Locale;
import ze0.e;

/* JADX INFO: loaded from: classes5.dex */
public class SignUpViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f62175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TCProtocolRepository f62176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<Boolean> f62177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<CloudException> f62178d;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            SignUpViewModel.this.f62178d.postValue(new CloudException(0, ""));
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                SignUpViewModel.this.f62178d.postValue((CloudException) th2);
            } else {
                SignUpViewModel.this.f62178d.postValue(new CloudException(-1, ""));
            }
        }
    }

    class c implements g<io.reactivex.disposables.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            SignUpViewModel.this.f62178d.setValue(null);
        }
    }

    class d implements l<Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f62182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f62183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f62185d;

        d(boolean z11, String str, String str2, String str3) {
            this.f62182a = z11;
            this.f62183b = str;
            this.f62184c = str2;
            this.f62185d = str3;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e apply(Integer num) throws Exception {
            if (num.intValue() == EnumAccountStatus.ACCOUNT_STATUS_NORMAL.getValue()) {
                return ze0.a.p(new CloudException(16, "ERR_ACCOUNT_REGISTERED"));
            }
            if (num.intValue() == EnumAccountStatus.ACCOUNT_STATUS_LOCKED.getValue()) {
                return ze0.a.p(new CloudException(17, "ERR_ACCOUNT_LOCKED"));
            }
            if (num.intValue() == EnumAccountStatus.ACCOUNT_STATUS_UNACTIVATED.getValue()) {
                return ze0.a.p(new CloudException(19, "MSG_ERR_ACCOUNT_UNACTIVATED"));
            }
            HashMap map = new HashMap();
            map.put("GlobalMarketing", Boolean.valueOf(this.f62182a));
            TCAccountRepository tCAccountRepository = SignUpViewModel.this.f62175a;
            String str = this.f62183b;
            return tCAccountRepository.Y0(str, ac0.b.b(str), this.f62184c, t.e(Locale.getDefault()), this.f62185d, h.f64139a, "NBU", map, h.f64140b, h.f64146h, h.f64147i);
        }
    }

    public SignUpViewModel(@NonNull Application application) {
        super(application);
        this.f62177c = new MutableLiveData<>();
        this.f62178d = new MutableLiveData<>();
        p7.b bVarC = s7.b.c(u10.a.g());
        this.f62175a = (TCAccountRepository) bVarC.a(TCAccountRepository.class);
        this.f62176b = (TCProtocolRepository) bVarC.a(TCProtocolRepository.class);
    }

    public LiveData<Boolean> q() {
        return this.f62177c;
    }

    public LiveData<CloudException> r() {
        return this.f62178d;
    }

    @SuppressLint({"CheckResult"})
    public void s(String str, String str2, String str3, boolean z11) {
        this.f62175a.c0(str, str3, h.f64139a).T(new d(z11, str, str2, str3)).G(jf0.a.c()).o(new c()).E(new a(), new b());
    }

    public void t() {
        boolean zG = this.f62176b.g();
        if (!zG) {
            this.f62176b.f().R0(jf0.a.c()).L0();
        }
        this.f62177c.setValue(Boolean.valueOf(zG));
    }
}
