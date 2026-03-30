package com.tplink.iot.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.Selection;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnFocusChange;
import butterknife.OnTextChanged;
import com.tplink.iot.Utils.e;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.signup.SignUpByEmailActivity;
import com.tplink.iot.view.signup.SignUpCheckMailboxActivity;
import com.tplink.iot.viewmodel.login.RetrieveAccountViewModel;
import com.tplink.iot.viewmodel.signup.SignUpCheckViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class RetrieveAccountByEmailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RetrieveAccountViewModel f55426a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SignUpCheckViewModel f55427b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55428c = true;

    @BindView
    DrawableEditText mResetEmailEt;

    @BindView
    Button mResetPwdButton;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            RetrieveAccountByEmailActivity.this.mh(num);
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            RetrieveAccountByEmailActivity.this.lh(num);
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            RetrieveAccountByEmailActivity.this.hh();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(RetrieveAccountByEmailActivity.this, (Class<?>) SignUpByEmailActivity.class);
            intent.putExtra("SignUpEmail", RetrieveAccountByEmailActivity.this.mResetEmailEt.getText().toString().trim());
            RetrieveAccountByEmailActivity.this.startActivity(intent);
            RetrieveAccountByEmailActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        Intent intent = new Intent(this, (Class<?>) SignUpCheckMailboxActivity.class);
        intent.putExtra("SignUpEmail", this.mResetEmailEt.getText().toString().trim());
        intent.putExtra("EmailType", 1);
        intent.putExtra("IntoType", 6);
        intent.addFlags(33554432);
        startActivity(intent);
    }

    private void ih() {
        Intent intent = new Intent(this, (Class<?>) SignUpCheckMailboxActivity.class);
        intent.putExtra("SignUpEmail", this.mResetEmailEt.getText().toString().trim());
        intent.putExtra("EmailType", 2);
        intent.putExtra("isFromLogin", this.f55428c);
        intent.addFlags(33554432);
        startActivity(intent);
        finish();
    }

    private void initView() {
        String stringExtra;
        this.mResetEmailEt.setEmailList(Arrays.asList(getResources().getStringArray(R.array.email)));
        this.mResetPwdButton.setEnabled(false);
        this.mResetEmailEt.setFocusable(true);
        this.mResetEmailEt.requestFocus();
        wb0.a.i(this);
        if (getIntent() != null && (stringExtra = getIntent().getStringExtra("ResetAccountMail")) != null) {
            this.mResetEmailEt.setText(stringExtra);
            Selection.setSelection(this.mResetEmailEt.getText(), this.mResetEmailEt.getText().length());
        }
        this.mResetEmailEt.m();
        boolean booleanExtra = getIntent().getBooleanExtra("isFromLogin", true);
        this.f55428c = booleanExtra;
        if (booleanExtra || TextUtils.isEmpty(this.f55426a.p())) {
            return;
        }
        this.mResetEmailEt.setText(this.f55426a.p());
        this.mResetEmailEt.setSelection(this.f55426a.p().length());
        wb0.a.g(this);
        this.mResetPwdButton.setEnabled(true);
    }

    private void jh() {
        TSnackbar.x(this, R.string.cloud_account_login_not_reg, -1).G(R.string.register_sign_up, new d()).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    private void kh() {
        new TPMaterialDialogV2.Builder(this).i(R.string.email_not_activated, R.color.common_iot_dark_black).o(R.string.common_activated, R.color.common_iot_main_blue, new c()).l(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh(Integer num) {
        if (num == null) {
            f0.y(this, getString(R.string.common_waiting));
        }
        f0.j();
        int iIntValue = num.intValue();
        if (iIntValue == -20200) {
            f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
            return;
        }
        switch (iIntValue) {
            case 16:
            case 17:
                this.f55426a.r(this.mResetEmailEt.getText().toString().trim());
                break;
            case 18:
                jh();
                break;
            case 19:
                kh();
                break;
            default:
                f0.C(this, getString(R.string.account_check_email_common_failed_tip));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh(Integer num) {
        if (num == null) {
            f0.y(this, getString(R.string.common_waiting));
            return;
        }
        f0.j();
        int iIntValue = num.intValue();
        if (iIntValue == -21002) {
            e.k(this);
            return;
        }
        if (iIntValue == -20600) {
            jh();
            return;
        }
        if (iIntValue == -20200) {
            f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
        } else if (iIntValue != 0) {
            f0.C(this, getString(R.string.common_operation_failed));
        } else {
            ih();
        }
    }

    private void nh() {
        this.f55426a.q().observe(this, new a());
        this.f55427b.s().observe(this, new b());
    }

    private void oh() {
        if (TextUtils.isEmpty(this.mResetEmailEt.getText().toString())) {
            this.mResetPwdButton.setEnabled(false);
        } else if (ac0.b.c(this.mResetEmailEt.getText().toString())) {
            this.mResetPwdButton.setEnabled(true);
        } else {
            this.mResetPwdButton.setEnabled(false);
        }
    }

    @OnTextChanged
    void EditTextChanged() {
        if (y0.d(this.mResetEmailEt.getText().toString())) {
            this.mResetEmailEt.setErrorText(R.string.account_invalid_email_address);
        } else {
            this.mResetEmailEt.setErrorText((CharSequence) null);
        }
        oh();
    }

    @OnClick
    void onContainerClicked() {
        wb0.a.g(this);
        this.mResetEmailEt.clearFocus();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_retrieve_account_by_email);
        ButterKnife.a(this);
        this.f55426a = (RetrieveAccountViewModel) ViewModelProviders.of(this).get(RetrieveAccountViewModel.class);
        this.f55427b = (SignUpCheckViewModel) ViewModelProviders.of(this).get(SignUpCheckViewModel.class);
        initView();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        wb0.a.g(this);
        finish();
        return false;
    }

    @OnFocusChange
    void onResetEmailFocusChange(View view, boolean z11) {
        if (z11) {
            this.mResetEmailEt.setErrorText((CharSequence) null);
        } else {
            if (this.mResetEmailEt.getText().toString().isEmpty() || ac0.b.c(this.mResetEmailEt.getText().toString())) {
                return;
            }
            this.mResetEmailEt.setErrorText(R.string.account_invalid_email_address);
        }
    }

    @OnClick
    void resetPwd() {
        wb0.a.g(this);
        this.f55427b.r(this.mResetEmailEt.getText().toString().trim());
    }
}
