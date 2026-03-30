package com.tplink.iot.viewmodel.quicksetup;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import uo.u;

/* JADX INFO: loaded from: classes5.dex */
public class QuickSetupVerifyPwdViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f61762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPIoTClientManager f61763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<Boolean> f61764c;

    class a implements g<CheckPasswordV2Result> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f61766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f61767c;

        a(String str, String str2, String str3) {
            this.f61765a = str;
            this.f61766b = str2;
            this.f61767c = str3;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CheckPasswordV2Result checkPasswordV2Result) throws Exception {
            int iD = r10.a.d(checkPasswordV2Result.getErrorCode());
            if (iD != 0) {
                throw new CloudException(iD, checkPasswordV2Result.getErrorMsg());
            }
            qb0.a.b("checkAccountPassword success");
            u.j(0, this.f61765a, this.f61766b, this.f61767c);
        }
    }

    class b implements g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f61770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f61771c;

        b(String str, String str2, String str3) {
            this.f61769a = str;
            this.f61770b = str2;
            this.f61771c = str3;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (!(th2 instanceof CloudException)) {
                qb0.a.b("checkAccountPassword network other error");
                u.f(11, this.f61769a, this.f61770b, this.f61771c);
                return;
            }
            int errCode = ((CloudException) th2).getErrCode();
            if (errCode != -20601) {
                qb0.a.b("checkAccountPassword cloud other error");
                u.f(errCode, this.f61769a, this.f61770b, this.f61771c);
            } else {
                qb0.a.b("checkAccountPassword cloud incorrect logout");
                QuickSetupVerifyPwdViewModel.this.s();
                u.e(errCode, this.f61769a, this.f61770b, this.f61771c);
            }
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            QuickSetupVerifyPwdViewModel.this.f61764c.postValue(Boolean.TRUE);
        }
    }

    class d implements g<io.reactivex.disposables.b> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            QuickSetupVerifyPwdViewModel.this.f61764c.postValue(null);
        }
    }

    public QuickSetupVerifyPwdViewModel(@NonNull Application application) {
        super(application);
        this.f61764c = new MutableLiveData<>();
        this.f61762a = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f61763b = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    @SuppressLint({"CheckResult"})
    private void q(String str, String str2, String str3) {
        this.f61762a.P(str2, str3, h.f64139a).R0(jf0.a.c()).N0(new a(str, str2, str3), new b(str, str2, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.f61763b.r2().G(jf0.a.c()).o(new d()).k(new c()).C();
    }

    public MutableLiveData<Boolean> r() {
        return this.f61764c;
    }

    public void t() {
        String password;
        String cloudUserName;
        String accountId;
        qb0.a.b("verify cloud");
        if (u10.a.g() == null || u10.a.g().e() == null) {
            password = "";
            cloudUserName = password;
            accountId = cloudUserName;
        } else {
            TCAccountBean tCAccountBeanE = u10.a.g().e();
            if (tCAccountBeanE == null || tCAccountBeanE.getCloudUserName() == null) {
                cloudUserName = "";
            } else {
                cloudUserName = tCAccountBeanE.getCloudUserName();
                qb0.a.b("username=" + cloudUserName);
            }
            if (tCAccountBeanE != null && tCAccountBeanE.getEmail() != null) {
                qb0.a.b("email=" + tCAccountBeanE.getEmail());
            }
            if (tCAccountBeanE == null || tCAccountBeanE.getAccountId() == null) {
                accountId = "";
            } else {
                accountId = tCAccountBeanE.getAccountId();
                qb0.a.b("accountId=" + accountId);
            }
            if (tCAccountBeanE == null || tCAccountBeanE.getPassword() == null) {
                password = "";
            } else {
                password = tCAccountBeanE.getPassword();
                qb0.a.b("password=" + password);
            }
        }
        qb0.a.b("verify cloud info");
        if (cloudUserName == null) {
            cloudUserName = "";
        }
        if (accountId == null) {
            accountId = "";
        }
        String str = password != null ? password : "";
        boolean zX1 = this.f61763b.X1();
        if (!TextUtils.isEmpty(cloudUserName) && !TextUtils.isEmpty(str)) {
            if (zX1) {
                q(accountId, cloudUserName, str);
            }
        } else if (zX1) {
            u.i(0, accountId, cloudUserName, str);
        } else {
            u.h(0, accountId, cloudUserName, str);
        }
    }
}
