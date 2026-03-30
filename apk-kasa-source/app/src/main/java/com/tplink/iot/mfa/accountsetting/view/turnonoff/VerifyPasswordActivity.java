package com.tplink.iot.mfa.accountsetting.view.turnonoff;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityVerifyPasswordBinding;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.view.login.RetrieveAccountByEmailActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: VerifyPasswordActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0014J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR+\u0010%\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyPasswordActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "uh", "zh", "Ah", "initView", "rh", "qh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onPause", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "onBackPressed", "Lcom/tplink/iot/databinding/ActivityVerifyPasswordBinding;", "a", "Lcom/tplink/iot/databinding/ActivityVerifyPasswordBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "<set-?>", "c", "Lbg0/e;", "vh", "()Z", "yh", "(Z)V", "isTurnOn", "d", "Z", "isFromHome", "Landroid/text/TextWatcher;", "e", "Landroid/text/TextWatcher;", "passwordTextWatcher", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyPasswordActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityVerifyPasswordBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isFromHome;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f46387i = {kotlin.jvm.internal.m.e(new MutablePropertyReference1Impl(VerifyPasswordActivity.class, "isTurnOn", "isTurnOn()Z", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f46393f = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.e isTurnOn = bg0.a.f1272a.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher passwordTextWatcher = new b();

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyPasswordActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VerifyPasswordActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyPasswordActivity$a;", "", "Landroid/app/Activity;", "activity", "", "isTurnOnMfa", "isFromHome", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, boolean z11, boolean z12) {
            kotlin.jvm.internal.j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) VerifyPasswordActivity.class);
            intent.putExtra("IS_TURN_ON_MFA", z11);
            intent.putExtra("IS_FROM_HOME_TURN_MFA", z12);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: VerifyPasswordActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyPasswordActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "Lpf0/j;", "onTextChanged", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            kotlin.jvm.internal.j.h(s11, "s");
            VerifyPasswordActivity.this.qh();
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding = VerifyPasswordActivity.this.mBinding;
            if (activityVerifyPasswordBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityVerifyPasswordBinding = null;
            }
            activityVerifyPasswordBinding.f30524a.setEnabled(!TextUtils.isEmpty(s11));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah() {
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this.mBinding;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        activityVerifyPasswordBinding.f30529f.setError(getString(R.string.incorrect_password_forgot_password, getString(R.string.forgot_password_upper_first)));
        TextView textView = (TextView) findViewById(R.id.textinput_error);
        String string = getString(R.string.forgot_password_upper_first);
        kotlin.jvm.internal.j.g(string, "getString(R.string.forgot_password_upper_first)");
        w0.h(this, textView, R.string.incorrect_password_forgot_password, string, new w0.i() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.n
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                VerifyPasswordActivity.Bh(this.f46423a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(VerifyPasswordActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) RetrieveAccountByEmailActivity.class);
        intent.putExtra("isFromLogin", false);
        this$0.startActivity(intent);
    }

    private final void initView() {
        setToolbarTitle(R.string.verify_your_account);
        rh();
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = null;
        if (vh()) {
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding2 = this.mBinding;
            if (activityVerifyPasswordBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityVerifyPasswordBinding2 = null;
            }
            activityVerifyPasswordBinding2.f30531i.setText(getString(R.string.verify_your_account_turn_on_mfa_subtitle));
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding3 = this.mBinding;
            if (activityVerifyPasswordBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityVerifyPasswordBinding3 = null;
            }
            activityVerifyPasswordBinding3.f30524a.setText(getString(R.string.common_continue));
        } else {
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding4 = this.mBinding;
            if (activityVerifyPasswordBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityVerifyPasswordBinding4 = null;
            }
            activityVerifyPasswordBinding4.f30531i.setText(getString(R.string.verify_your_account_turn_off_mfa_subtitle));
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding5 = this.mBinding;
            if (activityVerifyPasswordBinding5 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityVerifyPasswordBinding5 = null;
            }
            activityVerifyPasswordBinding5.f30524a.setText(getString(R.string.smart_action_device_turn_off));
        }
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding6 = this.mBinding;
        if (activityVerifyPasswordBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding6 = null;
        }
        activityVerifyPasswordBinding6.f30524a.setEnabled(false);
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding7 = this.mBinding;
        if (activityVerifyPasswordBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding7 = null;
        }
        activityVerifyPasswordBinding7.f30524a.setOnClickListener(this);
        if (n00.a.d(this)) {
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding8 = this.mBinding;
            if (activityVerifyPasswordBinding8 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityVerifyPasswordBinding8 = null;
            }
            activityVerifyPasswordBinding8.f30527d.setGravity(5);
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding9 = this.mBinding;
            if (activityVerifyPasswordBinding9 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityVerifyPasswordBinding = activityVerifyPasswordBinding9;
            }
            activityVerifyPasswordBinding.f30526c.setGravity(5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh() {
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this.mBinding;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        activityVerifyPasswordBinding.f30529f.setErrorEnabled(false);
    }

    private final void rh() {
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this.mBinding;
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding2 = null;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        TextInputEditText textInputEditText = activityVerifyPasswordBinding.f30526c;
        MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        textInputEditText.setText(mFASettingsViewModel.J0());
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding3 = this.mBinding;
        if (activityVerifyPasswordBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding3 = null;
        }
        activityVerifyPasswordBinding3.f30529f.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerifyPasswordActivity.sh(this.f46421a, view);
            }
        });
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding4 = this.mBinding;
        if (activityVerifyPasswordBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding4 = null;
        }
        activityVerifyPasswordBinding4.f30527d.addTextChangedListener(this.passwordTextWatcher);
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding5 = this.mBinding;
        if (activityVerifyPasswordBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding5 = null;
        }
        activityVerifyPasswordBinding5.f30527d.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.m
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return VerifyPasswordActivity.th(this.f46422a, textView, i11, keyEvent);
            }
        });
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding6 = this.mBinding;
        if (activityVerifyPasswordBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding6 = null;
        }
        activityVerifyPasswordBinding6.f30527d.requestFocus();
        wb0.a.i(this);
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding7 = this.mBinding;
        if (activityVerifyPasswordBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityVerifyPasswordBinding2 = activityVerifyPasswordBinding7;
        }
        activityVerifyPasswordBinding2.f30524a.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(VerifyPasswordActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this$0.mBinding;
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding2 = null;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        TextInputEditText textInputEditText = activityVerifyPasswordBinding.f30527d;
        kotlin.jvm.internal.j.g(textInputEditText, "mBinding.etUserPassword");
        if (n00.a.d(this$0)) {
            textInputEditText.setGravity(5);
        }
        int selectionEnd = textInputEditText.getSelectionEnd();
        if (textInputEditText.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textInputEditText.setTransformationMethod(null);
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding3 = this$0.mBinding;
            if (activityVerifyPasswordBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityVerifyPasswordBinding2 = activityVerifyPasswordBinding3;
            }
            activityVerifyPasswordBinding2.f30529f.setEndIconDrawable(R.mipmap.text_visibility_on);
        } else {
            textInputEditText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding4 = this$0.mBinding;
            if (activityVerifyPasswordBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityVerifyPasswordBinding2 = activityVerifyPasswordBinding4;
            }
            activityVerifyPasswordBinding2.f30529f.setEndIconDrawable(R.mipmap.text_visibility_off);
        }
        if (selectionEnd >= 0) {
            textInputEditText.setSelection(selectionEnd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean th(VerifyPasswordActivity this$0, TextView textView, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 != 6) {
            return true;
        }
        wb0.a.g(this$0);
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this$0.mBinding;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        if (!activityVerifyPasswordBinding.f30524a.isEnabled()) {
            return true;
        }
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding2 = this$0.mBinding;
        if (activityVerifyPasswordBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding2 = null;
        }
        activityVerifyPasswordBinding2.f30524a.e();
        MFASettingsViewModel mFASettingsViewModel = this$0.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding3 = this$0.mBinding;
        if (activityVerifyPasswordBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding3 = null;
        }
        EditText editText = activityVerifyPasswordBinding3.f30529f.getEditText();
        mFASettingsViewModel.z0(String.valueOf(editText != null ? editText.getText() : null));
        return true;
    }

    private final void uh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        mFASettingsViewModel.f1().observe(this, new Observer<zy.n<CheckPasswordV2Result>>() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyPasswordActivity$initViewModel$1
            /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onChanged(zy.n<com.tplink.cloud.bean.account.result.CheckPasswordV2Result> r8) {
                /*
                    Method dump skipped, instruction units count: 254
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyPasswordActivity$initViewModel$1.onChanged(zy.n):void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean vh() {
        return ((Boolean) this.isTurnOn.getValue(this, f46387i[0])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(VerifyPasswordActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(VerifyPasswordActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    private final void yh(boolean z11) {
        this.isTurnOn.a(this, f46387i[0], Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh() {
        f0.C(this, getString(R.string.account_check_pwd_invalid_psw));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isFromHome) {
            com.tplink.iot.Utils.e.j(this, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.k
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    VerifyPasswordActivity.wh(this.f46420a, view);
                }
            });
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_continue) {
            MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
            if (mFASettingsViewModel == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                mFASettingsViewModel = null;
            }
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this.mBinding;
            if (activityVerifyPasswordBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityVerifyPasswordBinding = null;
            }
            EditText editText = activityVerifyPasswordBinding.f30529f.getEditText();
            mFASettingsViewModel.z0(String.valueOf(editText != null ? editText.getText() : null));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_verify_password);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…activity_verify_password)");
        this.mBinding = (ActivityVerifyPasswordBinding) contentView;
        Intent intent = getIntent();
        if (intent == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        yh(intent.getBooleanExtra("IS_TURN_ON_MFA", true));
        Intent intent2 = getIntent();
        if (intent2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.isFromHome = intent2.getBooleanExtra("IS_FROM_HOME_TURN_MFA", false);
        uh();
        initView();
        if (vh()) {
            ft.a.k();
        } else {
            ft.a.i();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (!this.isFromHome) {
            return super.onOptionsItemSelected(item);
        }
        if (item.getItemId() != 16908332) {
            return true;
        }
        com.tplink.iot.Utils.e.j(this, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.j
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                VerifyPasswordActivity.xh(this.f46419a, view);
            }
        });
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }
}
