package com.tplink.iot.view.signup;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.view.login.LoginActivity;
import com.tplink.iot.view.login.RetrieveAccountByEmailActivity;
import com.tplink.iot.viewmodel.login.LoginViewModel;
import com.tplink.iot.viewmodel.login.RetrieveAccountViewModel;
import com.tplink.iot.viewmodel.signup.SignUpCheckViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import uo.p;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class SignUpCheckMailboxActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RelativeLayout f56930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f56931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRefreshableButton2 f56932c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56937i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56938k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f56939o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f56940p;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f56945w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f56933d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f56934e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56935f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56936g = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f56941q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LoginViewModel f56942r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SignUpCheckViewModel f56943s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RetrieveAccountViewModel f56944v = null;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == -21002) {
                    com.tplink.iot.Utils.e.k(SignUpCheckMailboxActivity.this);
                    return;
                }
                if (iIntValue == -20623) {
                    SignUpCheckMailboxActivity.this.Eh();
                    SignUpCheckMailboxActivity.this.vh();
                } else if (iIntValue == 0) {
                    SignUpCheckMailboxActivity signUpCheckMailboxActivity = SignUpCheckMailboxActivity.this;
                    f0.Q(signUpCheckMailboxActivity, signUpCheckMailboxActivity.getString(R.string.account_email_resend_success_tip), null);
                } else {
                    SignUpCheckMailboxActivity signUpCheckMailboxActivity2 = SignUpCheckMailboxActivity.this;
                    f0.C(signUpCheckMailboxActivity2, signUpCheckMailboxActivity2.getString(R.string.common_operation_failed));
                    SignUpCheckMailboxActivity.this.vh();
                }
            }
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            SignUpCheckMailboxActivity.this.Fh(num);
        }
    }

    class c implements Observer<Integer> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            SignUpCheckMailboxActivity.this.Dh(num);
            p.v(SignUpCheckMailboxActivity.this.f56933d, num);
        }
    }

    class d implements Observer<n<LoginV2Result>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<LoginV2Result> nVar) {
            SignUpCheckMailboxActivity.this.zh(nVar != null ? (nVar.b() != 0 || nVar.a() == null) ? 1 : Integer.valueOf(r10.a.d(nVar.a().getErrorCode())) : null);
        }
    }

    class e implements Observer<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null) {
                f0.w(SignUpCheckMailboxActivity.this);
                return;
            }
            f0.j();
            NotificationUtils.z(SignUpCheckMailboxActivity.this);
            kt.c.d();
            vo.a.a(AppContext.f64084c);
            SignUpCheckMailboxActivity.this.uh();
        }
    }

    class f implements TPMaterialDialogV2.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            Intent intent = new Intent(SignUpCheckMailboxActivity.this, (Class<?>) SignUpByEmailActivity.class);
            intent.putExtra("SignUpEmail", SignUpCheckMailboxActivity.this.f56933d);
            SignUpCheckMailboxActivity.this.startActivity(intent);
            SignUpCheckMailboxActivity.this.finish();
        }
    }

    class g implements TPMaterialDialogV2.c {
        g() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            TextView textView = (TextView) view.findViewById(R.id.dialog_message_tv);
            textView.setText(R.string.account_not_exist_tip);
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.mipmap.ill_email_empty, 0, 0);
        }
    }

    class h implements TPMaterialDialogV2.d {
        h() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            SignUpCheckMailboxActivity.this.xh();
        }
    }

    private class i implements Runnable {
        private i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SignUpCheckMailboxActivity.this.f56938k > 0) {
                SignUpCheckMailboxActivity.th(SignUpCheckMailboxActivity.this);
            } else if (SignUpCheckMailboxActivity.this.f56938k == 0) {
                SignUpCheckMailboxActivity.this.f56932c.setEnabled(true);
                SignUpCheckMailboxActivity.th(SignUpCheckMailboxActivity.this);
            }
            SignUpCheckMailboxActivity.hh(SignUpCheckMailboxActivity.this);
            if (SignUpCheckMailboxActivity.this.f56937i < 1) {
                SignUpCheckMailboxActivity.this.vh();
                return;
            }
            TextView textView = SignUpCheckMailboxActivity.this.f56931b;
            SignUpCheckMailboxActivity signUpCheckMailboxActivity = SignUpCheckMailboxActivity.this;
            textView.setText(signUpCheckMailboxActivity.getString(R.string.account_email_resend_countdown, Integer.valueOf(signUpCheckMailboxActivity.f56937i)));
            SignUpCheckMailboxActivity.this.f56939o.postDelayed(SignUpCheckMailboxActivity.this.f56940p, 1000L);
        }

        /* synthetic */ i(SignUpCheckMailboxActivity signUpCheckMailboxActivity, a aVar) {
            this();
        }
    }

    private void Ah() {
        this.f56937i = 59;
        this.f56938k = 9;
        this.f56931b.setText(getString(R.string.account_email_resend_countdown, 59));
        this.f56931b.setAlpha(0.5f);
        this.f56931b.setEnabled(false);
        this.f56932c.setEnabled(false);
        this.f56939o.postDelayed(this.f56940p, 1000L);
    }

    private void Bh() {
        new TPMaterialDialogV2.Builder(this).setView(R.layout.layout_dialog_image_and_message).x(new g()).o(R.string.common_register, R.color.common_iot_main_blue, new f()).g(8, 8).l(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    private void Ch() {
        new TPMaterialDialogV2.Builder(this).i(R.string.activate_email_remind, R.color.common_iot_dark_black).o(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh(Integer num) {
        if (num == null) {
            this.f56941q = true;
            return;
        }
        this.f56941q = false;
        this.f56932c.h();
        int iIntValue = num.intValue();
        if (iIntValue != 16 && iIntValue != 17) {
            if (iIntValue != 19) {
                f0.C(this, getString(R.string.account_check_email_common_failed_tip));
                return;
            } else {
                Ch();
                return;
            }
        }
        if (this.f56945w == 6) {
            this.f56944v.r(this.f56933d);
        } else {
            xh();
            p.w(this.f56933d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh() {
        if (this.f56941q) {
            return;
        }
        new TPMaterialDialogV2.Builder(this).i(R.string.signup_use_email_already_reg, R.color.common_tplink_light_gray).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_login, R.color.common_iot_main_blue, new h()).g(8, 8).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh(Integer num) {
        if (num == null) {
            f0.y(this, getString(R.string.common_waiting));
            return;
        }
        f0.j();
        int iIntValue = num.intValue();
        if (iIntValue == -21002) {
            com.tplink.iot.Utils.e.k(this);
            return;
        }
        if (iIntValue == -20600) {
            Bh();
            return;
        }
        if (iIntValue == -20200) {
            f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
        } else if (iIntValue != 0) {
            f0.C(this, getString(R.string.common_operation_failed));
        } else {
            yh();
        }
    }

    private void Gh() {
        this.f56943s.t().observe(this, new a());
        this.f56944v.q().observe(this, new b());
        this.f56943s.s().observe(this, new c());
        this.f56942r.u().observe(this, new d());
        this.f56943s.u().observe(this, new e());
    }

    static /* synthetic */ int hh(SignUpCheckMailboxActivity signUpCheckMailboxActivity) {
        int i11 = signUpCheckMailboxActivity.f56937i;
        signUpCheckMailboxActivity.f56937i = i11 - 1;
        return i11;
    }

    private void initView() {
        this.f56930a = (RelativeLayout) findViewById(R.id.activity_check_mailbox_container);
        this.f56931b = (TextView) findViewById(R.id.email_resend_tv);
        this.f56932c = (TPRefreshableButton2) findViewById(R.id.check_email_login_btn);
        TextView textView = (TextView) findViewById(R.id.check_mail_title_tv);
        TextView textView2 = (TextView) findViewById(R.id.account_info_email_tv);
        TextView textView3 = (TextView) findViewById(R.id.check_email_hint);
        textView2.setText(this.f56933d.trim());
        this.f56939o = new Handler();
        this.f56940p = new i(this, null);
        Ah();
        int i11 = this.f56936g;
        if (1 == i11) {
            textView.setText(R.string.cloud_account_activate_account_title);
            textView3.setText(R.string.account_email_activate_tip);
            this.f56932c.setText(getString(R.string.activated_and_login));
        } else if (2 == i11) {
            textView.setText(R.string.check_reset_password_email);
            textView3.setText(R.string.account_reset_password_tip);
            this.f56932c.setText(getString(R.string.already_reset));
        }
        this.f56931b.setOnClickListener(this);
        this.f56932c.setOnClickListener(this);
    }

    static /* synthetic */ int th(SignUpCheckMailboxActivity signUpCheckMailboxActivity) {
        int i11 = signUpCheckMailboxActivity.f56938k;
        signUpCheckMailboxActivity.f56938k = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
        intent.setFlags(268468224);
        intent.putExtra("SignUpEmail", this.f56933d);
        intent.putExtra("SignUpPassword", "");
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        this.f56931b.setEnabled(true);
        this.f56931b.setAlpha(1.0f);
        this.f56931b.setText(getString(R.string.common_resend));
        this.f56939o.removeCallbacks(this.f56940p);
    }

    private void wh() {
        if (getIntent() == null) {
            return;
        }
        this.f56933d = getIntent().getStringExtra("SignUpEmail");
        String stringExtra = getIntent().getStringExtra("SignUpPassword");
        this.f56934e = stringExtra;
        if (this.f56933d == null) {
            this.f56933d = "";
        }
        if (stringExtra == null) {
            this.f56934e = "";
        }
        this.f56936g = getIntent().getIntExtra("EmailType", 1);
        int intExtra = getIntent().getIntExtra("IntoType", 4);
        this.f56945w = intExtra;
        if ((intExtra == 5 || intExtra == 6) && !TextUtils.isEmpty(this.f56933d)) {
            this.f56943s.w(this.f56933d);
        }
        this.f56935f = getIntent().getBooleanExtra("isFromLogin", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh() {
        Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
        intent.putExtra("SignUpEmail", this.f56933d);
        intent.putExtra("SignUpPassword", "");
        startActivity(intent);
        finish();
    }

    private void yh() {
        Intent intent = new Intent(this, (Class<?>) SignUpCheckMailboxActivity.class);
        intent.putExtra("SignUpEmail", this.f56933d);
        intent.putExtra("EmailType", 2);
        intent.addFlags(33554432);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh(Integer num) {
        if (num == null) {
            f0.w(this);
            return;
        }
        f0.j();
        int iIntValue = num.intValue();
        if (iIntValue == -20615 || iIntValue == -20601 || iIntValue == -20200) {
            f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
            return;
        }
        if (iIntValue != 0) {
            f0.C(this, getString(R.string.account_login_common_failed_tip));
            return;
        }
        kt.c.m();
        l.b(SignUpByEmailActivity.class);
        gotoMainActivity();
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.check_email_login_btn) {
            if (id2 != R.id.email_resend_tv) {
                return;
            }
            Ah();
            int i11 = this.f56936g;
            if (1 == i11) {
                this.f56943s.w(this.f56933d);
                return;
            } else {
                if (2 == i11) {
                    this.f56943s.y(this.f56933d);
                    return;
                }
                return;
            }
        }
        int i12 = this.f56936g;
        if (1 == i12) {
            this.f56943s.r(this.f56933d);
            return;
        }
        if (2 == i12) {
            if (!this.f56935f) {
                this.f56943s.v();
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("ResetAccountMail", this.f56933d.trim());
            setResult(-1, intent);
            l.b(RetrieveAccountByEmailActivity.class);
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_signup_check_mailbox);
        this.f56943s = (SignUpCheckViewModel) ViewModelProviders.of(this).get(SignUpCheckViewModel.class);
        this.f56942r = (LoginViewModel) ViewModelProviders.of(this).get(LoginViewModel.class);
        this.f56944v = (RetrieveAccountViewModel) ViewModelProviders.of(this).get(RetrieveAccountViewModel.class);
        wh();
        initView();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        Gh();
        p.s();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Runnable runnable = this.f56940p;
        if (runnable != null) {
            this.f56939o.removeCallbacks(runnable);
            this.f56940p = null;
        }
        super.onDestroy();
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
