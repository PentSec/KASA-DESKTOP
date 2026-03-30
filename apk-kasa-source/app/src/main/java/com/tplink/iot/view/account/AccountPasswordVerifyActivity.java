package com.tplink.iot.view.account;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.iot.Utils.e;
import com.tplink.iot.viewmodel.account.AccountPasswordVerifyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class AccountPasswordVerifyActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f49342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPRefreshableButton2 f49343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DrawableEditText f49344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AccountPasswordVerifyViewModel f49345d;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccountPasswordVerifyActivity.this.kh();
            AccountPasswordVerifyActivity.this.f49345d.p(AccountPasswordVerifyActivity.this.f49344c.getText().toString());
        }
    }

    class c implements Observer<n<CheckPasswordV2Result>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<CheckPasswordV2Result> nVar) {
            AccountPasswordVerifyActivity.this.nh(nVar);
        }
    }

    private void initView() {
        this.f49342a = (LinearLayout) findViewById(R.id.activity_account_password_verify_container);
        this.f49343b = (TPRefreshableButton2) findViewById(R.id.next_bt);
        this.f49344c = (DrawableEditText) findViewById(R.id.account_password_et);
        setToolbarTitle(R.string.common_change_password);
        this.f49343b.setEnabled(false);
        this.f49343b.setOnClickListener(new a());
        this.f49344c.f(new b());
        this.f49344c.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        this.f49344c.setErrorText((CharSequence) null);
    }

    private void lh() {
        f0.C(this, getString(R.string.account_check_pwd_invalid_psw));
    }

    private void mh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh(n<CheckPasswordV2Result> nVar) {
        if (nVar == null) {
            wb0.a.g(this);
            return;
        }
        this.f49343b.h();
        if (nVar.b() != 0) {
            mh();
            return;
        }
        CheckPasswordV2Result checkPasswordV2ResultA = nVar.a();
        if (checkPasswordV2ResultA == null) {
            lh();
            return;
        }
        int iD = r10.a.d(checkPasswordV2ResultA.getErrorCode());
        int lockedMinutes = checkPasswordV2ResultA.getLockedMinutes();
        if (iD == -20661) {
            e.g(this, lockedMinutes, this.f49345d.q());
            return;
        }
        if (iD != -20601) {
            if (iD != 0) {
                lh();
                return;
            } else {
                startActivityForResult(new Intent(this, (Class<?>) AccountChangePasswordActivity.class), 0);
                return;
            }
        }
        int remainAttempts = checkPasswordV2ResultA.getRemainAttempts();
        int failedAttempts = checkPasswordV2ResultA.getFailedAttempts();
        int remainAttempts2 = checkPasswordV2ResultA.getRemainAttempts() + checkPasswordV2ResultA.getFailedAttempts();
        if (failedAttempts == remainAttempts2) {
            e.g(this, lockedMinutes, this.f49345d.q());
        } else if (remainAttempts == 1) {
            e.i(this, remainAttempts, remainAttempts2, lockedMinutes);
        } else {
            oh();
        }
    }

    private void oh() {
        this.f49344c.setErrorText(R.string.account_check_pwd_incorrect_psw);
    }

    private void ph() {
        this.f49345d.r().observe(this, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean qh() {
        return this.f49344c.getText().toString().length() > 0;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 == -1) {
            finish();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_account_password_verify);
        this.f49345d = (AccountPasswordVerifyViewModel) ViewModelProviders.of(this).get(AccountPasswordVerifyViewModel.class);
        initView();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        ph();
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AccountPasswordVerifyActivity.this.f49343b.setEnabled(AccountPasswordVerifyActivity.this.qh());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
