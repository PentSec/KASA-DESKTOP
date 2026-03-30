package com.tplink.iot.view.signup;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnCheckedChanged;
import butterknife.OnClick;
import butterknife.OnFocusChange;
import butterknife.OnTextChanged;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.login.CloudRegionChooseActivity;
import com.tplink.iot.view.login.LoginActivity;
import com.tplink.iot.viewmodel.signup.SignUpViewModel;
import com.tplink.iot.widget.PassWordEditText;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.login.CloudRegionCode;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import java.util.Arrays;
import uo.p;

/* JADX INFO: loaded from: classes5.dex */
public class SignUpByEmailActivity extends BaseActivity implements PassWordEditText.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MenuItem f56900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SignUpViewModel f56901b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f56902c = null;

    @BindView
    LinearLayout mLayoutContainer;

    @BindView
    CheckBox mRegisterAgreePolicyCBox;

    @BindView
    TextView mRegisterAgreePolicyText;

    @BindView
    TextView mRegisterBtnTextview;

    @BindView
    PassWordEditText mRegisterConfirmPswEditText;

    @BindView
    DrawableEditText mRegisterEmailEditText;

    @BindView
    PassWordEditText mRegisterPswEditText;

    @BindView
    TextView mRegisterTitle;

    @BindView
    CheckBox mSubscribeEmailCBox;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            SignUpByEmailActivity.this.lh();
        }
    }

    class b implements w0.h {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.h
        public void a() {
            SignUpByEmailActivity.this.oh();
        }
    }

    class c implements InputFilter {
        c() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
            if (!y0.d(SignUpByEmailActivity.this.mRegisterEmailEditText.getText().toString()) || SignUpByEmailActivity.this.mRegisterPswEditText.k()) {
                return null;
            }
            SignUpByEmailActivity.this.mRegisterEmailEditText.setHelpText((CharSequence) null);
            SignUpByEmailActivity.this.mRegisterEmailEditText.setErrorText(R.string.account_invalid_email_address);
            return "";
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null && bool.booleanValue()) {
                SignUpByEmailActivity.this.f56901b.s(SignUpByEmailActivity.this.mRegisterEmailEditText.getText().toString().trim(), SignUpByEmailActivity.this.mRegisterPswEditText.getText().toString(), SignUpByEmailActivity.this.f56902c, SignUpByEmailActivity.this.mSubscribeEmailCBox.isChecked());
            } else {
                SignUpByEmailActivity signUpByEmailActivity = SignUpByEmailActivity.this;
                f0.C(signUpByEmailActivity, signUpByEmailActivity.getString(R.string.no_internet_connection_tip));
            }
        }
    }

    class e implements Observer<CloudException> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudException cloudException) {
            SignUpByEmailActivity.this.sh(cloudException);
        }
    }

    class f implements TPMaterialDialogV3.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
        public void onClick(View view) {
            SignUpByEmailActivity.this.nh();
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(SignUpByEmailActivity.this, (Class<?>) LoginActivity.class);
            intent.putExtra("SignUpEmail", SignUpByEmailActivity.this.mRegisterEmailEditText.getText().toString().trim());
            SignUpByEmailActivity.this.setResult(-1, intent);
            SignUpByEmailActivity.this.finish();
        }
    }

    private void initView() {
        this.mRegisterEmailEditText.m();
        wb0.a.i(this);
        this.mRegisterEmailEditText.setEmailList(Arrays.asList(getResources().getStringArray(R.array.email)));
        if (getIntent() == null || getIntent().getStringExtra("SignUpEmail") == null) {
            this.mRegisterEmailEditText.setText("");
        } else {
            this.mRegisterEmailEditText.setText(getIntent().getStringExtra("SignUpEmail"));
        }
        Selection.setSelection(this.mRegisterEmailEditText.getText(), this.mRegisterEmailEditText.getText().length());
        w0.m(this, this.mRegisterAgreePolicyText, R.string.check_pp_tou, getString(R.string.about_item_title_privacy), getString(R.string.about_item_title_terms), new a(), new b());
        this.mRegisterTitle.setFocusable(true);
        this.mRegisterTitle.setFocusableInTouchMode(true);
        uh();
    }

    private boolean kh() {
        return ac0.b.c(this.mRegisterEmailEditText.getText().toString()) && y0.f(this.mRegisterPswEditText.getText().toString()) && this.mRegisterPswEditText.getText().toString().equals(this.mRegisterConfirmPswEditText.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        Intent intent = new Intent(this, (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_privacy));
        intent.putExtra("url", "https://www.tapo.com/app/privacy/?utm_source=tapo&utm_medium=app#privacy-policy");
        startActivity(intent);
        overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    private void mh() {
        wb0.a.g(this);
        Intent intent = new Intent(this, (Class<?>) CloudRegionChooseActivity.class);
        if (TextUtils.isEmpty(this.f56902c)) {
            intent.putExtra("REGION_CODE", ap.a.b(getApplicationContext()));
        } else {
            intent.putExtra("REGION_CODE", this.f56902c);
        }
        intent.putExtra("args_is_from_dashboard", false);
        startActivityForResult(intent, 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        f0.j();
        Intent intent = new Intent(this, (Class<?>) SignUpCheckMailboxActivity.class);
        intent.putExtra("SignUpEmail", this.mRegisterEmailEditText.getText().toString().trim());
        intent.putExtra("SignUpPassword", this.mRegisterPswEditText.getText().toString());
        intent.putExtra("EmailType", 1);
        startActivityForResult(intent, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        Intent intent = new Intent(this, (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_terms));
        intent.putExtra("url", "https://www.tapo.com/app/privacy/?utm_source=tapo&utm_medium=app#terms-of-use");
        startActivity(intent);
        overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    private void ph() {
        this.mRegisterEmailEditText.setFilters(new InputFilter[]{new c(), new InputFilter.LengthFilter(64)});
        this.mRegisterPswEditText.setOnTextChangeListener(this);
        this.mRegisterConfirmPswEditText.setOnTextChangeListener(this);
    }

    private void qh() {
        new TPMaterialDialogV3.Builder(this).h(R.string.resend_activation_email_confirm, R.color.common_iot_dark_black).n(R.string.common_resend, R.color.common_iot_main_blue, new f()).k(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).show();
    }

    private void rh() {
        TSnackbar.x(this, R.string.email_has_registered, -1).G(R.string.common_login, new g()).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(CloudException cloudException) {
        if (cloudException == null) {
            f0.y(this, getString(R.string.common_waiting));
            return;
        }
        f0.j();
        int errCode = cloudException.getErrCode();
        if (errCode != -20621) {
            if (errCode == -20615 || errCode == -20202 || errCode == -20200) {
                f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
                return;
            }
            if (errCode == 0) {
                nh();
                return;
            } else if (errCode == 19) {
                qh();
                return;
            } else if (errCode != 16 && errCode != 17) {
                f0.C(this, getString(R.string.account_login_common_failed_tip));
                return;
            }
        }
        rh();
    }

    private void th() {
        this.f56901b.q().observe(this, new d());
        this.f56901b.r().observe(this, new e());
    }

    private void uh() {
        boolean zF = ap.a.f(this.f56902c);
        this.mRegisterAgreePolicyCBox.setChecked(!zF);
        this.mSubscribeEmailCBox.setChecked(!zF);
    }

    private void vh() {
        if (kh() && this.mRegisterAgreePolicyCBox.isChecked()) {
            this.mRegisterBtnTextview.setEnabled(true);
        } else {
            this.mRegisterBtnTextview.setEnabled(false);
        }
    }

    @OnTextChanged
    void EditTextChanged() {
        if (y0.d(this.mRegisterEmailEditText.getText().toString())) {
            this.mRegisterEmailEditText.setErrorText(R.string.account_invalid_email_address);
        } else {
            this.mRegisterEmailEditText.setErrorText((CharSequence) null);
        }
        vh();
    }

    @Override // com.tplink.iot.widget.PassWordEditText.d
    public void P6(String str) {
        vh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (intent == null) {
            return;
        }
        if (i11 != 1001 || i12 != -1) {
            if (i11 == 0 && i12 == -1) {
                finish();
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("REGION_CODE");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f56902c = stringExtra;
        MenuItem menuItem = this.f56900a;
        if (menuItem != null) {
            menuItem.setTitle(CloudRegionCode.fromSymbol(stringExtra));
        }
        uh();
    }

    @OnFocusChange
    void onConfirmPswFocusChange(View view, boolean z11) {
        if (!z11 && !this.mRegisterConfirmPswEditText.getText().toString().isEmpty() && !this.mRegisterConfirmPswEditText.getText().toString().equals(this.mRegisterPswEditText.getText().toString())) {
            this.mRegisterConfirmPswEditText.setErrorText(R.string.account_check_pwd_passwords_not_match);
        }
        vh();
    }

    @OnClick
    void onContainerClicked() {
        wb0.a.g(this);
        this.mRegisterTitle.requestFocus();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_signup_by_email);
        ButterKnife.a(this);
        this.f56901b = (SignUpViewModel) ViewModelProviders.of(this).get(SignUpViewModel.class);
        this.f56902c = ap.a.a(this);
        initView();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        ph();
        th();
        p.t();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f56900a = menu.findItem(R.id.common_save);
        if (TextUtils.isEmpty(this.f56902c)) {
            this.f56900a.setTitle(R.string.login_region);
            return true;
        }
        String strC = ap.a.c(this, this.f56902c);
        if (TextUtils.isEmpty(strC)) {
            this.f56900a.setTitle(R.string.login_region);
            return true;
        }
        this.f56900a.setTitle(strC);
        return true;
    }

    @OnFocusChange
    void onEmailFocusChange(View view, boolean z11) {
        if (!z11 && !this.mRegisterEmailEditText.getText().toString().isEmpty() && !ac0.b.c(this.mRegisterEmailEditText.getText().toString())) {
            this.mRegisterEmailEditText.setErrorText(R.string.account_invalid_email_address);
        }
        vh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            wb0.a.g(this);
            finish();
            return false;
        }
        if (itemId != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        mh();
        return false;
    }

    @OnCheckedChanged
    void onPolicyCheckedChanged(CompoundButton compoundButton, boolean z11) {
        vh();
    }

    @OnClick
    void register() {
        wb0.a.g(this);
        this.f56901b.t();
    }
}
