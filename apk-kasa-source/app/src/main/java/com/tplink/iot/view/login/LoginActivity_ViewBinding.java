package com.tplink.iot.view.login;

import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class LoginActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LoginActivity f55397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f55398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f55399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f55400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f55401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f55402g;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoginActivity f55403c;

        a(LoginActivity loginActivity) {
            this.f55403c = loginActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f55403c.signUp();
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoginActivity f55405c;

        b(LoginActivity loginActivity) {
            this.f55405c = loginActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f55405c.loginForget();
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoginActivity f55407c;

        c(LoginActivity loginActivity) {
            this.f55407c = loginActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f55407c.login();
        }
    }

    class d implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LoginActivity f55409a;

        d(LoginActivity loginActivity) {
            this.f55409a = loginActivity;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            this.f55409a.onPolicyCheckedChanged(compoundButton, z11);
        }
    }

    class e implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LoginActivity f55411a;

        e(LoginActivity loginActivity) {
            this.f55411a = loginActivity;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return this.f55411a.gotoDebugPage();
        }
    }

    @UiThread
    public LoginActivity_ViewBinding(LoginActivity loginActivity, View view) {
        this.f55397b = loginActivity;
        loginActivity.mAccountEmailEditText = (DrawableEditText) b.c.d(view, R.id.et_account_email, "field 'mAccountEmailEditText'", DrawableEditText.class);
        loginActivity.mAccountPasswordEditText = (DrawableEditText) b.c.d(view, R.id.et_account_password, "field 'mAccountPasswordEditText'", DrawableEditText.class);
        View viewC = b.c.c(view, R.id.tv_sign_up, "field 'mSignUpTextview' and method 'signUp'");
        loginActivity.mSignUpTextview = (TextView) b.c.b(viewC, R.id.tv_sign_up, "field 'mSignUpTextview'", TextView.class);
        this.f55398c = viewC;
        viewC.setOnClickListener(new a(loginActivity));
        View viewC2 = b.c.c(view, R.id.tv_login_forget, "field 'mLoginForgetTextview' and method 'loginForget'");
        loginActivity.mLoginForgetTextview = (TextView) b.c.b(viewC2, R.id.tv_login_forget, "field 'mLoginForgetTextview'", TextView.class);
        this.f55399d = viewC2;
        viewC2.setOnClickListener(new b(loginActivity));
        View viewC3 = b.c.c(view, R.id.btn_login, "field 'mLoginBtnTextview' and method 'login'");
        loginActivity.mLoginBtnTextview = (TextView) b.c.b(viewC3, R.id.btn_login, "field 'mLoginBtnTextview'", TextView.class);
        this.f55400e = viewC3;
        viewC3.setOnClickListener(new c(loginActivity));
        loginActivity.mIncorrectInfoTv = (TextView) b.c.d(view, R.id.tv_incorrect_info, "field 'mIncorrectInfoTv'", TextView.class);
        View viewC4 = b.c.c(view, R.id.cb_account_remember, "field 'mCbRememberMe' and method 'onPolicyCheckedChanged'");
        loginActivity.mCbRememberMe = (CheckBox) b.c.b(viewC4, R.id.cb_account_remember, "field 'mCbRememberMe'", CheckBox.class);
        this.f55401f = viewC4;
        ((CompoundButton) viewC4).setOnCheckedChangeListener(new d(loginActivity));
        View viewC5 = b.c.c(view, R.id.welcome_text, "method 'gotoDebugPage'");
        this.f55402g = viewC5;
        viewC5.setOnLongClickListener(new e(loginActivity));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        LoginActivity loginActivity = this.f55397b;
        if (loginActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f55397b = null;
        loginActivity.mAccountEmailEditText = null;
        loginActivity.mAccountPasswordEditText = null;
        loginActivity.mSignUpTextview = null;
        loginActivity.mLoginForgetTextview = null;
        loginActivity.mLoginBtnTextview = null;
        loginActivity.mIncorrectInfoTv = null;
        loginActivity.mCbRememberMe = null;
        this.f55398c.setOnClickListener(null);
        this.f55398c = null;
        this.f55399d.setOnClickListener(null);
        this.f55399d = null;
        this.f55400e.setOnClickListener(null);
        this.f55400e = null;
        ((CompoundButton) this.f55401f).setOnCheckedChangeListener(null);
        this.f55401f = null;
        this.f55402g.setOnLongClickListener(null);
        this.f55402g = null;
    }
}
