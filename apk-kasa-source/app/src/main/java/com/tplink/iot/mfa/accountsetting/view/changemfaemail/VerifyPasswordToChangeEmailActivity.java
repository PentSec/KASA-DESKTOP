package com.tplink.iot.mfa.accountsetting.view.changemfaemail;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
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
import zy.n;

/* JADX INFO: compiled from: VerifyPasswordToChangeEmailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0014R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyPasswordToChangeEmailActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "qh", "initView", "rh", "nh", "mh", "sh", "th", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onPause", "Lcom/tplink/iot/databinding/ActivityVerifyPasswordBinding;", "a", "Lcom/tplink/iot/databinding/ActivityVerifyPasswordBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "Landroid/text/TextWatcher;", "c", "Landroid/text/TextWatcher;", "passwordTextWatcher", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyPasswordToChangeEmailActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityVerifyPasswordBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f46256d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher passwordTextWatcher = new a();

    /* JADX INFO: compiled from: VerifyPasswordToChangeEmailActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyPasswordToChangeEmailActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "Lpf0/j;", "onTextChanged", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            kotlin.jvm.internal.j.h(s11, "s");
            VerifyPasswordToChangeEmailActivity.this.mh();
            ActivityVerifyPasswordBinding activityVerifyPasswordBinding = VerifyPasswordToChangeEmailActivity.this.mBinding;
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

    private final void initView() {
        setToolbarTitle(R.string.verify_your_account);
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this.mBinding;
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding2 = null;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        activityVerifyPasswordBinding.f30530g.setNavigationIcon(R.mipmap.close);
        nh();
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding3 = this.mBinding;
        if (activityVerifyPasswordBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding3 = null;
        }
        activityVerifyPasswordBinding3.f30531i.setText(getString(R.string.verify_password_to_change_email));
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding4 = this.mBinding;
        if (activityVerifyPasswordBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding4 = null;
        }
        activityVerifyPasswordBinding4.f30524a.setText(getString(R.string.action_confirm));
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding5 = this.mBinding;
        if (activityVerifyPasswordBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityVerifyPasswordBinding2 = activityVerifyPasswordBinding5;
        }
        activityVerifyPasswordBinding2.f30524a.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mh() {
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this.mBinding;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        activityVerifyPasswordBinding.f30529f.setErrorEnabled(false);
    }

    private final void nh() {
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
        activityVerifyPasswordBinding3.f30529f.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerifyPasswordToChangeEmailActivity.oh(this.f46270a, view);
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
        activityVerifyPasswordBinding5.f30527d.requestFocus();
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding6 = this.mBinding;
        if (activityVerifyPasswordBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding6 = null;
        }
        activityVerifyPasswordBinding6.f30527d.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.m
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return VerifyPasswordToChangeEmailActivity.ph(this.f46271a, textView, i11, keyEvent);
            }
        });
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
    public static final void oh(VerifyPasswordToChangeEmailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this$0.mBinding;
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding2 = null;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        EditText editText = activityVerifyPasswordBinding.f30529f.getEditText();
        if (editText != null) {
            int selectionEnd = editText.getSelectionEnd();
            if (editText.getTransformationMethod() instanceof PasswordTransformationMethod) {
                editText.setTransformationMethod(null);
                ActivityVerifyPasswordBinding activityVerifyPasswordBinding3 = this$0.mBinding;
                if (activityVerifyPasswordBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityVerifyPasswordBinding2 = activityVerifyPasswordBinding3;
                }
                activityVerifyPasswordBinding2.f30529f.setEndIconDrawable(R.mipmap.text_visibility_on);
            } else {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                ActivityVerifyPasswordBinding activityVerifyPasswordBinding4 = this$0.mBinding;
                if (activityVerifyPasswordBinding4 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityVerifyPasswordBinding2 = activityVerifyPasswordBinding4;
                }
                activityVerifyPasswordBinding2.f30529f.setEndIconDrawable(R.mipmap.text_visibility_off);
            }
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ph(VerifyPasswordToChangeEmailActivity this$0, TextView textView, int i11, KeyEvent keyEvent) {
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
        MFASettingsViewModel mFASettingsViewModel = this$0.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding2 = this$0.mBinding;
        if (activityVerifyPasswordBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding2 = null;
        }
        EditText editText = activityVerifyPasswordBinding2.f30529f.getEditText();
        mFASettingsViewModel.z0(String.valueOf(editText != null ? editText.getText() : null));
        return true;
    }

    private final void qh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        mFASettingsViewModel.f1().observe(this, new Observer<n<CheckPasswordV2Result>>() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyPasswordToChangeEmailActivity$initViewModel$1
            /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onChanged(zy.n<com.tplink.cloud.bean.account.result.CheckPasswordV2Result> r8) {
                /*
                    Method dump skipped, instruction units count: 219
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyPasswordToChangeEmailActivity$initViewModel$1.onChanged(zy.n):void");
            }
        });
    }

    private final void rh() {
        ft.a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh() {
        f0.C(this, getString(R.string.account_check_pwd_invalid_psw));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void th() {
        ActivityVerifyPasswordBinding activityVerifyPasswordBinding = this.mBinding;
        if (activityVerifyPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyPasswordBinding = null;
        }
        activityVerifyPasswordBinding.f30529f.setError(getString(R.string.incorrect_password_forgot_password, getString(R.string.forgot_password_upper_first)));
        TextView textView = (TextView) findViewById(R.id.textinput_error);
        String string = getString(R.string.forgot_password_upper_first);
        kotlin.jvm.internal.j.g(string, "getString(R.string.forgot_password_upper_first)");
        w0.h(this, textView, R.string.incorrect_password_forgot_password, string, new w0.i() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.k
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                VerifyPasswordToChangeEmailActivity.uh(this.f46269a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(VerifyPasswordToChangeEmailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) RetrieveAccountByEmailActivity.class);
        intent.putExtra("isFromLogin", false);
        this$0.startActivity(intent);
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
        qh();
        initView();
        rh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }
}
