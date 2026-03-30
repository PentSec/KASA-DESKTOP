package com.tplink.iot.mfa.login;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.exception.CloudAccountV2Exception;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPHomeLoadingManager;
import df0.g;
import df0.l;
import java.util.Locale;
import ze0.e;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class VerifyLoginCodeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TCAccountRepository f46450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPHomeLoadingManager f46451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f46452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f46453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f46454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f46455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<n<LoginV2Result>> f46456g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<CodeMethod> f46457i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<n<CloudResult<Void>>> f46458k;

    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudAccountV2Exception) {
                VerifyLoginCodeViewModel.this.f46456g.postValue(new n(0, ((CloudAccountV2Exception) th2).getLoginV2Result()));
            } else {
                VerifyLoginCodeViewModel.this.f46456g.postValue(new n(1, null));
            }
        }
    }

    class b implements g<Boolean> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!bool.booleanValue()) {
                VerifyLoginCodeViewModel.this.f46456g.postValue(new n(1, null));
                return;
            }
            LoginV2Result loginV2Result = new LoginV2Result();
            loginV2Result.setErrorCode(String.valueOf(0));
            VerifyLoginCodeViewModel.this.f46456g.postValue(new n(0, loginV2Result));
        }
    }

    class c implements l<CodeMethod, e> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e apply(@NonNull CodeMethod codeMethod) throws Exception {
            if (CodeMethod.PUSH == codeMethod) {
                TCAccountRepository tCAccountRepository = VerifyLoginCodeViewModel.this.f46450a;
                VerifyLoginCodeViewModel verifyLoginCodeViewModel = VerifyLoginCodeViewModel.this;
                return tCAccountRepository.B0(verifyLoginCodeViewModel.f46452c, verifyLoginCodeViewModel.f46453d, h.f64139a, h.f64140b, Locale.getDefault().toString());
            }
            TCAccountRepository tCAccountRepository2 = VerifyLoginCodeViewModel.this.f46450a;
            VerifyLoginCodeViewModel verifyLoginCodeViewModel2 = VerifyLoginCodeViewModel.this;
            return tCAccountRepository2.A0(verifyLoginCodeViewModel2.f46452c, verifyLoginCodeViewModel2.f46453d, h.f64139a, h.f64140b, Locale.getDefault().toString());
        }
    }

    public VerifyLoginCodeViewModel(@NonNull Application application) {
        super(application);
        this.f46456g = new MutableLiveData<>();
        this.f46457i = new MutableLiveData<>();
        this.f46458k = new MutableLiveData<>();
        this.f46450a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f46451b = (TPHomeLoadingManager) s7.b.a(u10.a.g(), TPHomeLoadingManager.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        if (!(th2 instanceof CloudException)) {
            this.f46458k.postValue(new n<>(1, null));
        } else {
            CloudResult cloudResult = new CloudResult();
            cloudResult.setErrorCode(((CloudException) th2).getErrCode());
            this.f46458k.postValue(new n<>(1, cloudResult));
        }
    }

    private boolean y() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f46458k.postValue(new n<>(0, null));
    }

    public void B(CodeMethod codeMethod) {
        this.f46457i.setValue(codeMethod);
    }

    public void s(String str) {
        this.f46451b.I(this.f46450a.d0(), h.b(), y(), this.f46454e, this.f46457i.getValue().getType(), str).R0(jf0.a.c()).G(new b()).E(new a()).L0();
    }

    public LiveData<n<LoginV2Result>> t() {
        return this.f46456g;
    }

    public MutableLiveData<CodeMethod> u() {
        return this.f46457i;
    }

    public void v() {
        q.h0(this.f46457i.getValue()).T(new c()).l(new df0.a() { // from class: ht.a
            @Override // df0.a
            public final void run() throws Exception {
                this.f77532a.z();
            }
        }).m(new g() { // from class: ht.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77533a.A((Throwable) obj);
            }
        }).G(jf0.a.c()).C();
    }

    public LiveData<n<CloudResult<Void>>> w() {
        return this.f46458k;
    }
}
