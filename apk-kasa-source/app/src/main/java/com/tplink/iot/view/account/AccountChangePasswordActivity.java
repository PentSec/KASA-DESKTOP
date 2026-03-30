package com.tplink.iot.view.account;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.viewmodel.account.AccountChangePasswordViewModel;
import com.tplink.iot.widget.PassWordEditText;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTResponse;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import x7.i;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: loaded from: classes5.dex */
public class AccountChangePasswordActivity extends BaseActivity implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f49329a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPRefreshableButton2 f49330b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PassWordEditText f49331c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PassWordEditText f49332d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccountChangePasswordViewModel f49333e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o1 f49334f;

    class a implements PassWordEditText.d {
        a() {
        }

        @Override // com.tplink.iot.widget.PassWordEditText.d
        public void P6(String str) {
            AccountChangePasswordActivity.this.f49330b.setEnabled(AccountChangePasswordActivity.this.qh());
        }
    }

    class b implements PassWordEditText.d {
        b() {
        }

        @Override // com.tplink.iot.widget.PassWordEditText.d
        public void P6(String str) {
            AccountChangePasswordActivity.this.f49330b.setEnabled(AccountChangePasswordActivity.this.qh());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            wb0.a.g(AccountChangePasswordActivity.this);
            AccountChangePasswordActivity.this.kh();
        }
    }

    class d implements Observer<Integer> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            AccountChangePasswordActivity.this.nh(num);
        }
    }

    class e implements p000do.c<IOTResponse<vd0.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f49339a;

        e(r rVar) {
            this.f49339a = rVar;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            qb0.a.d("syncKasaDevicePwd", "" + th2.getMessage());
            this.f49339a.onError(th2);
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<vd0.c> iOTResponse) {
            qb0.a.d("syncKasaDevicePwd", FirebaseAnalytics.Param.SUCCESS);
            this.f49339a.onNext(Boolean.TRUE);
        }
    }

    private void initView() {
        setToolbarTitle(R.string.common_change_password);
        this.f49329a = (LinearLayout) findViewById(R.id.account_change_password_container);
        this.f49331c = (PassWordEditText) findViewById(R.id.activity_account_change_password_new_password_et);
        this.f49332d = (PassWordEditText) findViewById(R.id.activity_account_change_password_confirm_password_et);
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.next_bt);
        this.f49330b = tPRefreshableButton2;
        tPRefreshableButton2.setEnabled(false);
        this.f49331c.m();
        wb0.a.i(this);
        this.f49331c.setOnTextChangeListener(new a());
        this.f49332d.setOnTextChangeListener(new b());
        this.f49332d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: uu.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                this.f90976a.lh(view, z11);
            }
        });
        this.f49330b.setOnClickListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        if (qh()) {
            this.f49333e.v(this.f49331c.getText().toString());
        } else {
            this.f49330b.h();
            f0.C(this, getString(R.string.account_check_pwd_passwords_not_match));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(View view, boolean z11) {
        if (z11 || this.f49332d.getText().toString().isEmpty() || rh()) {
            return;
        }
        this.f49332d.setErrorText(R.string.account_check_pwd_passwords_not_match);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(TCAccountBean tCAccountBean, com.tplink.hellotp.domain.device.authentication.a aVar, r rVar) throws Exception {
        if (tCAccountBean == null || TextUtils.a(tCAccountBean.getPassword())) {
            rVar.onNext(Boolean.FALSE);
        } else {
            aVar.s0(tCAccountBean.getPassword()).c(new e(rVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh(Integer num) {
        if (num != null) {
            this.f49330b.h();
            if (num.intValue() != 0) {
                f0.C(this, getString(R.string.common_operation_failed));
            } else {
                oh().R0(jf0.a.c()).L0();
                startActivityForResult(new Intent(this, (Class<?>) AccountPasswordChangedActivity.class), 0);
            }
        }
    }

    private q<Boolean> oh() {
        final com.tplink.hellotp.domain.device.authentication.a aVar = (com.tplink.hellotp.domain.device.authentication.a) i.u().h().get(com.tplink.hellotp.domain.device.authentication.a.class);
        aVar.c(this);
        final TCAccountBean tCAccountBeanE = u10.a.g().e();
        return q.o(new s() { // from class: uu.b
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                this.f90977a.mh(tCAccountBeanE, aVar, rVar);
            }
        });
    }

    private boolean ph(String str) {
        return y0.f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean qh() {
        return ph(this.f49331c.getText().toString()) && ph(this.f49332d.getText().toString()) && rh();
    }

    private boolean rh() {
        return this.f49331c.getText().toString().equals(this.f49332d.getText().toString());
    }

    private void subscribeToViewModel() {
        this.f49333e.u().observe(this, new d());
    }

    @Override // kotlinx.coroutines.j0
    @NonNull
    public CoroutineContext getCoroutineContext() {
        return io.b.d(this.f49334f).getCoroutineContext();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
        } else {
            setResult(-1);
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_account_change_password);
        this.f49333e = (AccountChangePasswordViewModel) ViewModelProviders.of(this).get(AccountChangePasswordViewModel.class);
        initView();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        this.f49334f = io.b.c();
        subscribeToViewModel();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        wb0.a.g(this);
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
