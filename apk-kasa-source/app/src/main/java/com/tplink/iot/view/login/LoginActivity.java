package com.tplink.iot.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnCheckedChanged;
import butterknife.OnClick;
import butterknife.OnLongClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.debug.TapoDebugActivity;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.mfa.login.view.RequestTooMuchCodDialog;
import com.tplink.iot.mfa.login.view.VerifyLoginCodeActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.signup.SignUpByEmailActivity;
import com.tplink.iot.view.signup.SignUpCheckMailboxActivity;
import com.tplink.iot.viewmodel.login.LoginViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.debug.TapoDebugEntry;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplinkra.iot.ErrorConstants;
import uo.p;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/account/login")
public class LoginActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f55378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPMaterialDialogV3 f55379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55380c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55381d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f55382e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55383f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55384g = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LoginViewModel f55385i = null;

    @BindView
    DrawableEditText mAccountEmailEditText;

    @BindView
    DrawableEditText mAccountPasswordEditText;

    @BindView
    CheckBox mCbRememberMe;

    @BindView
    TextView mIncorrectInfoTv;

    @BindView
    TextView mLoginBtnTextview;

    @BindView
    TextView mLoginForgetTextview;

    @BindView
    TextView mSignUpTextview;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            LoginActivity.this.f55379b.t(-1, z11, z11 ? R.color.common_iot_main_blue : R.color.common_tplink_light_gray);
        }
    }

    class b implements Observer<TCAccountBean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            LoginActivity.this.Bh(tCAccountBean);
        }
    }

    class c implements Observer<n<LoginV2Result>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<LoginV2Result> nVar) {
            LoginActivity.this.xh(nVar);
        }
    }

    class d implements Observer<Integer> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            String strSh = LoginActivity.this.sh();
            String string = LoginActivity.this.mAccountPasswordEditText.getText().toString();
            if (num.intValue() == 1) {
                f0.j();
                VerifyLoginCodeActivity.Companion aVar = VerifyLoginCodeActivity.INSTANCE;
                LoginActivity loginActivity = LoginActivity.this;
                aVar.a(loginActivity, strSh, string, loginActivity.f55383f, CodeMethod.PUSH, true, LoginActivity.this.f55384g);
                return;
            }
            if (num.intValue() == 2) {
                f0.j();
                VerifyLoginCodeActivity.Companion aVar2 = VerifyLoginCodeActivity.INSTANCE;
                LoginActivity loginActivity2 = LoginActivity.this;
                aVar2.a(loginActivity2, strSh, string, loginActivity2.f55383f, CodeMethod.PUSH, false, LoginActivity.this.f55384g);
                return;
            }
            if (num.intValue() == 3) {
                f0.j();
                VerifyLoginCodeActivity.Companion aVar3 = VerifyLoginCodeActivity.INSTANCE;
                LoginActivity loginActivity3 = LoginActivity.this;
                aVar3.a(loginActivity3, strSh, string, loginActivity3.f55383f, CodeMethod.EMAIL, true, LoginActivity.this.f55384g);
                return;
            }
            if (num.intValue() == 4) {
                f0.j();
                VerifyLoginCodeActivity.Companion aVar4 = VerifyLoginCodeActivity.INSTANCE;
                LoginActivity loginActivity4 = LoginActivity.this;
                aVar4.a(loginActivity4, strSh, string, loginActivity4.f55383f, CodeMethod.EMAIL, false, LoginActivity.this.f55384g);
                return;
            }
            if (num.intValue() == 5) {
                LoginActivity.this.f55385i.y(strSh, string);
            } else if (num.intValue() == 6) {
                RequestTooMuchCodDialog.INSTANCE.a(LoginActivity.this.getSupportFragmentManager());
                f0.j();
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(LoginActivity.this, (Class<?>) SignUpByEmailActivity.class);
            intent.putExtra("SignUpEmail", LoginActivity.this.mAccountEmailEditText.getText().toString().trim());
            LoginActivity.this.startActivity(intent);
        }
    }

    class f implements TPMaterialDialogV2.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            LoginActivity.this.uh();
        }
    }

    class g implements w0.i {
        g() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            LoginActivity.this.th();
        }
    }

    class h implements w0.h {
        h() {
        }

        @Override // com.tplink.iot.Utils.w0.h
        public void a() {
            LoginActivity.this.vh();
        }
    }

    class i implements w0.i {
        i() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            LoginActivity.this.wh();
        }
    }

    class j implements TPMaterialDialogV3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CheckBox f55395a;

        j(CheckBox checkBox) {
            this.f55395a = checkBox;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
        public void onClick(View view) {
            LoginActivity.this.f55380c = true;
            kt.c.j(true);
            if (this.f55395a.isChecked()) {
                kt.c.k(true);
                kt.c.e();
                f00.a.c(true);
            }
            p.a(LoginActivity.this.mAccountEmailEditText.getText().toString());
        }
    }

    private void Ah() {
        new TPMaterialDialogV2.Builder(this).i(R.string.resend_activation_email_confirm, R.color.common_iot_dark_black).o(R.string.common_resend, R.color.common_iot_main_blue, new f()).l(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null && r10.d.H0().F() && TextUtils.isEmpty(this.f55381d) && !TextUtils.isEmpty(tCAccountBean.getCloudUserName())) {
            this.mAccountEmailEditText.setText(tCAccountBean.getCloudUserName());
            Selection.setSelection(this.mAccountEmailEditText.getText(), this.mAccountEmailEditText.getText().length());
        }
    }

    private void Ch() {
        this.mIncorrectInfoTv.setVisibility(0);
    }

    private void Dh() {
        if (this.f55378a == null) {
            this.f55378a = LayoutInflater.from(this).inflate(R.layout.privacy_policy_terms_of_use_dialog, (ViewGroup) null);
        }
        CheckBox checkBox = (CheckBox) this.f55378a.findViewById(R.id.cb_pp_tou);
        CheckBox checkBox2 = (CheckBox) this.f55378a.findViewById(R.id.cb_ueip);
        if (this.f55379b == null) {
            TextView textView = (TextView) this.f55378a.findViewById(R.id.tv_pp_tou);
            TextView textView2 = (TextView) this.f55378a.findViewById(R.id.tv_ueip);
            w0.m(this, textView, R.string.check_pp_tou, getString(R.string.about_item_title_privacy), getString(R.string.about_item_title_terms), new g(), new h());
            w0.j(textView2, getString(R.string.check_experience_improvement, getString(R.string.check_experience_improvement_sub_str)), getString(R.string.check_experience_improvement_sub_str), getResources().getColor(R.color.privacy_policy_dialog_link_text_color), new i());
            this.f55379b = new TPMaterialDialogV3.Builder(this).setTitle(R.string.privacy_message).setView(this.f55378a).setCancelable(false).c(false).o(R.string.common_continue, new j(checkBox2)).k(R.string.privacy_disagree_and_quit, R.color.common_iot_light_black, null).create();
            checkBox.setOnCheckedChangeListener(new a());
        }
        if (this.f55379b.isShowing()) {
            return;
        }
        boolean zF = ap.a.f(ap.a.a(getApplicationContext()));
        checkBox.setChecked(!zF);
        checkBox2.setChecked(!zF);
        this.f55379b.show();
    }

    private void Eh() {
        new TPMaterialDialogV2.Builder(this).i(R.string.account_login_expired, R.color.common_iot_dark_black).o(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    private void Fh() {
        this.f55385i.t().observe(this, new b());
        this.f55385i.u().observe(this, new c());
        this.f55385i.w().observe(this, new d());
    }

    private boolean Gh() {
        return this.mAccountEmailEditText.getText().toString().length() > 0;
    }

    private boolean Hh() {
        return Gh() && Ih();
    }

    private boolean Ih() {
        return this.mAccountPasswordEditText.getText().toString().length() > 0;
    }

    private void initView() {
        if (r10.d.H0().F()) {
            if (getIntent() != null) {
                this.f55381d = getIntent().getStringExtra("SignUpEmail");
                this.f55382e = getIntent().getStringExtra("SignUpPassword");
            }
            if (!TextUtils.isEmpty(this.f55381d)) {
                this.mAccountEmailEditText.setText(this.f55381d);
            }
            if (!TextUtils.isEmpty(this.f55382e)) {
                this.mAccountPasswordEditText.setText(this.f55382e);
            }
            Selection.setSelection(this.mAccountEmailEditText.getText(), this.mAccountEmailEditText.getText().length());
            Selection.setSelection(this.mAccountPasswordEditText.getText(), this.mAccountPasswordEditText.getText().length());
        }
        this.mAccountEmailEditText.f(this);
        this.mAccountPasswordEditText.f(this);
        this.mCbRememberMe.setChecked(r10.d.H0().F());
        boolean zF = kt.c.f();
        this.f55380c = zF;
        if (zF) {
            this.mAccountEmailEditText.m();
        } else {
            Dh();
        }
    }

    private void qh(Intent intent) {
        if (intent != null && intent.hasExtra("SignUpE_pwd_error") && intent.getBooleanExtra("SignUpE_pwd_error", false)) {
            Eh();
        }
    }

    private String rh() {
        return Gh() ? this.mAccountEmailEditText.getText().toString().trim() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String sh() {
        return this.mAccountEmailEditText.getText().toString().trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        Intent intent = new Intent(this, (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_privacy));
        intent.putExtra("url", "https://www.tapo.com/app/privacy/?utm_source=tapo&utm_medium=app#privacy-policy");
        startActivity(intent);
        overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        Intent intent = new Intent(this, (Class<?>) SignUpCheckMailboxActivity.class);
        intent.putExtra("SignUpEmail", this.mAccountEmailEditText.getText().toString().trim());
        intent.putExtra("SignUpPassword", this.mAccountPasswordEditText.getText().toString());
        intent.putExtra("EmailType", 1);
        intent.putExtra("IntoType", 5);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        Intent intent = new Intent(this, (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_terms));
        intent.putExtra("url", "https://www.tapo.com/app/privacy/?utm_source=tapo&utm_medium=app#terms-of-use");
        startActivity(intent);
        overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh() {
        Intent intent = new Intent(this, (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.check_experience_improvement_sub_str));
        intent.putExtra("url", kt.d.h());
        startActivity(intent);
        overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh(n<LoginV2Result> nVar) {
        if (nVar == null) {
            f0.w(this);
            return;
        }
        if (nVar.b() != 0 || nVar.a() == null) {
            f0.C(this, getString(R.string.account_login_common_failed_tip));
            return;
        }
        LoginV2Result loginV2ResultA = nVar.a();
        int iD = r10.a.d(loginV2ResultA.getErrorCode());
        int lockedMinutes = loginV2ResultA.getLockedMinutes();
        f0.j();
        if (iD == -23003) {
            com.tplink.iot.Utils.e.m(this);
            return;
        }
        if (iD == -20677) {
            this.f55383f = loginV2ResultA.getMfaProcessId();
            this.f55384g = loginV2ResultA.getMfaEmail();
            if (!TextUtils.isEmpty(loginV2ResultA.getAppServerUrl())) {
                r10.d.H0().h1(sh(), loginV2ResultA.getAppServerUrl());
            }
            this.f55385i.v(sh(), this.mAccountPasswordEditText.getText().toString());
            return;
        }
        if (iD == -20661) {
            com.tplink.iot.Utils.e.g(this, lockedMinutes, rh());
            return;
        }
        if (iD == -20615 || iD == -20200) {
            Ch();
            p.k(Integer.valueOf(iD), this.mAccountEmailEditText.getText().toString());
            return;
        }
        if (iD != -20004) {
            if (iD == 0) {
                kt.c.m();
                gotoMainActivity();
                yh();
                p.n();
                return;
            }
            switch (iD) {
                case ErrorConstants.APP_ACCOUNT_INACTIVE /* -20602 */:
                    Ah();
                    break;
                case ErrorConstants.APP_CREDENTIAL_MISMATCH /* -20601 */:
                    int failedAttempts = loginV2ResultA.getFailedAttempts();
                    int remainAttempts = loginV2ResultA.getRemainAttempts();
                    int remainAttempts2 = loginV2ResultA.getRemainAttempts() + loginV2ResultA.getFailedAttempts();
                    if (failedAttempts == remainAttempts2) {
                        com.tplink.iot.Utils.e.g(this, lockedMinutes, rh());
                    } else if (remainAttempts != 1) {
                        Ch();
                    } else {
                        com.tplink.iot.Utils.e.i(this, remainAttempts, remainAttempts2, lockedMinutes);
                    }
                    break;
                case -20600:
                    zh();
                    break;
            }
            return;
        }
        com.tplink.iot.Utils.e.l(this, lockedMinutes);
        f0.C(this, getString(R.string.account_login_common_failed_tip));
    }

    private void yh() {
        y00.b.f92962a.W();
    }

    private void zh() {
        TSnackbar.x(this, R.string.cloud_account_login_not_reg, 0).G(R.string.register_sign_up, new e()).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.mLoginBtnTextview.setEnabled(Hh());
        this.mIncorrectInfoTv.setVisibility(4);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f55380c) {
            return super.dispatchTouchEvent(motionEvent);
        }
        Dh();
        return false;
    }

    @OnLongClick
    boolean gotoDebugPage() {
        if (!q10.a.y()) {
            return true;
        }
        TapoDebugActivity.ci(this, TapoDebugEntry.LOGIN);
        return true;
    }

    @OnClick
    void login() {
        this.mIncorrectInfoTv.setVisibility(4);
        if (!wb0.b.g(this)) {
            f0.C(this, getString(R.string.no_internet_connection_tip));
        } else {
            this.f55385i.B(sh(), this.mAccountPasswordEditText.getText().toString());
            p.i();
        }
    }

    @OnClick
    void loginForget() {
        String strH;
        wb0.a.g(this);
        Intent intent = new Intent(this, (Class<?>) RetrieveAccountByEmailActivity.class);
        if (Gh()) {
            intent.putExtra("ResetAccountMail", this.mAccountEmailEditText.getText().toString().trim());
            strH = ac0.a.h(this.mAccountEmailEditText.getText().toString().trim());
        } else {
            strH = "";
        }
        startActivityForResult(intent, 100);
        p.g(strH);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (intent == null) {
            return;
        }
        if (i11 == 100 && i12 == -1) {
            String stringExtra = intent.getStringExtra("ResetAccountMail");
            if (!TextUtils.isEmpty(stringExtra)) {
                this.mAccountEmailEditText.setText(stringExtra);
                this.mAccountPasswordEditText.setText("");
                Selection.setSelection(this.mAccountEmailEditText.getText(), this.mAccountEmailEditText.getText().length());
            }
        } else if (i11 == 101 && i12 == -1) {
            String stringExtra2 = intent.getStringExtra("SignUpEmail");
            if (!TextUtils.isEmpty(stringExtra2)) {
                this.mAccountEmailEditText.setText(stringExtra2);
                this.mAccountPasswordEditText.setText("");
                Selection.setSelection(this.mAccountEmailEditText.getText(), this.mAccountEmailEditText.getText().length());
            }
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_login);
        ButterKnife.a(this);
        qh(getIntent());
        this.f55385i = (LoginViewModel) ViewModelProviders.of(this).get(LoginViewModel.class);
        initView();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        Fh();
        p.l();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null || !(intent.hasExtra("SignUpEmail") || intent.hasExtra("IS_FROM_START_UP_ACTIVITY"))) {
            this.mAccountPasswordEditText.setText("");
            this.mAccountEmailEditText.setText("");
        } else if (intent.hasExtra("SignUpEmail")) {
            this.mAccountEmailEditText.setText(intent.getStringExtra("SignUpEmail"));
            this.mAccountPasswordEditText.setText("");
            Selection.setSelection(this.mAccountPasswordEditText.getText(), this.mAccountPasswordEditText.getText().length());
        }
        qh(intent);
    }

    @OnCheckedChanged
    void onPolicyCheckedChanged(CompoundButton compoundButton, boolean z11) {
        r10.d.H0().o1(z11);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        String string = bundle.getString("email");
        if (this.mAccountEmailEditText == null || string == null || string.isEmpty()) {
            return;
        }
        this.mAccountEmailEditText.setText(string);
        Selection.setSelection(this.mAccountEmailEditText.getText(), this.mAccountEmailEditText.getText().length());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        k.a();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        DrawableEditText drawableEditText = this.mAccountEmailEditText;
        if (drawableEditText == null || drawableEditText.getText().toString().isEmpty()) {
            return;
        }
        bundle.putString("email", this.mAccountEmailEditText.getText().toString());
    }

    @OnClick
    void signUp() {
        wb0.a.g(this);
        startActivityForResult(new Intent(this, (Class<?>) SignUpByEmailActivity.class), 101);
        p.r();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
