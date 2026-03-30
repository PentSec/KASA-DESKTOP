package com.tplink.iot.view.signup;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.iot.widget.PassWordEditText;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class SignUpByEmailActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SignUpByEmailActivity f56910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f56911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f56912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f56913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f56914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f56915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f56916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextWatcher f56917i;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SignUpByEmailActivity f56918c;

        a(SignUpByEmailActivity signUpByEmailActivity) {
            this.f56918c = signUpByEmailActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f56918c.onContainerClicked();
        }
    }

    class b implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SignUpByEmailActivity f56920a;

        b(SignUpByEmailActivity signUpByEmailActivity) {
            this.f56920a = signUpByEmailActivity;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            this.f56920a.onPolicyCheckedChanged(compoundButton, z11);
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SignUpByEmailActivity f56922c;

        c(SignUpByEmailActivity signUpByEmailActivity) {
            this.f56922c = signUpByEmailActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f56922c.register();
        }
    }

    class d implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SignUpByEmailActivity f56924a;

        d(SignUpByEmailActivity signUpByEmailActivity) {
            this.f56924a = signUpByEmailActivity;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            this.f56924a.onEmailFocusChange(view, z11);
        }
    }

    class e implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SignUpByEmailActivity f56926a;

        e(SignUpByEmailActivity signUpByEmailActivity) {
            this.f56926a = signUpByEmailActivity;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            this.f56926a.onConfirmPswFocusChange(view, z11);
        }
    }

    @UiThread
    public SignUpByEmailActivity_ViewBinding(SignUpByEmailActivity signUpByEmailActivity, View view) {
        this.f56910b = signUpByEmailActivity;
        View viewC = b.c.c(view, R.id.ll_register_container, "field 'mLayoutContainer' and method 'onContainerClicked'");
        signUpByEmailActivity.mLayoutContainer = (LinearLayout) b.c.b(viewC, R.id.ll_register_container, "field 'mLayoutContainer'", LinearLayout.class);
        this.f56911c = viewC;
        viewC.setOnClickListener(new a(signUpByEmailActivity));
        signUpByEmailActivity.mRegisterTitle = (TextView) b.c.d(view, R.id.tv_register_title, "field 'mRegisterTitle'", TextView.class);
        signUpByEmailActivity.mRegisterAgreePolicyText = (TextView) b.c.d(view, R.id.cloud_register_agree_policy_text, "field 'mRegisterAgreePolicyText'", TextView.class);
        View viewC2 = b.c.c(view, R.id.cloud_register_agree_policy, "field 'mRegisterAgreePolicyCBox' and method 'onPolicyCheckedChanged'");
        signUpByEmailActivity.mRegisterAgreePolicyCBox = (CheckBox) b.c.b(viewC2, R.id.cloud_register_agree_policy, "field 'mRegisterAgreePolicyCBox'", CheckBox.class);
        this.f56912d = viewC2;
        ((CompoundButton) viewC2).setOnCheckedChangeListener(new b(signUpByEmailActivity));
        signUpByEmailActivity.mSubscribeEmailCBox = (CheckBox) b.c.d(view, R.id.cb_receive_email, "field 'mSubscribeEmailCBox'", CheckBox.class);
        View viewC3 = b.c.c(view, R.id.cloud_register_btn, "field 'mRegisterBtnTextview' and method 'register'");
        signUpByEmailActivity.mRegisterBtnTextview = (TextView) b.c.b(viewC3, R.id.cloud_register_btn, "field 'mRegisterBtnTextview'", TextView.class);
        this.f56913e = viewC3;
        viewC3.setOnClickListener(new c(signUpByEmailActivity));
        View viewC4 = b.c.c(view, R.id.cloud_register_email, "field 'mRegisterEmailEditText' and method 'onEmailFocusChange'");
        signUpByEmailActivity.mRegisterEmailEditText = (DrawableEditText) b.c.b(viewC4, R.id.cloud_register_email, "field 'mRegisterEmailEditText'", DrawableEditText.class);
        this.f56914f = viewC4;
        viewC4.setOnFocusChangeListener(new d(signUpByEmailActivity));
        signUpByEmailActivity.mRegisterPswEditText = (PassWordEditText) b.c.d(view, R.id.cloud_register_psw, "field 'mRegisterPswEditText'", PassWordEditText.class);
        View viewC5 = b.c.c(view, R.id.cloud_register_confirm_psw, "field 'mRegisterConfirmPswEditText' and method 'onConfirmPswFocusChange'");
        signUpByEmailActivity.mRegisterConfirmPswEditText = (PassWordEditText) b.c.b(viewC5, R.id.cloud_register_confirm_psw, "field 'mRegisterConfirmPswEditText'", PassWordEditText.class);
        this.f56915g = viewC5;
        viewC5.setOnFocusChangeListener(new e(signUpByEmailActivity));
        View viewC6 = b.c.c(view, R.id.edit_text, "method 'EditTextChanged'");
        this.f56916h = viewC6;
        f fVar = new f(signUpByEmailActivity);
        this.f56917i = fVar;
        ((TextView) viewC6).addTextChangedListener(fVar);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        SignUpByEmailActivity signUpByEmailActivity = this.f56910b;
        if (signUpByEmailActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f56910b = null;
        signUpByEmailActivity.mLayoutContainer = null;
        signUpByEmailActivity.mRegisterTitle = null;
        signUpByEmailActivity.mRegisterAgreePolicyText = null;
        signUpByEmailActivity.mRegisterAgreePolicyCBox = null;
        signUpByEmailActivity.mSubscribeEmailCBox = null;
        signUpByEmailActivity.mRegisterBtnTextview = null;
        signUpByEmailActivity.mRegisterEmailEditText = null;
        signUpByEmailActivity.mRegisterPswEditText = null;
        signUpByEmailActivity.mRegisterConfirmPswEditText = null;
        this.f56911c.setOnClickListener(null);
        this.f56911c = null;
        ((CompoundButton) this.f56912d).setOnCheckedChangeListener(null);
        this.f56912d = null;
        this.f56913e.setOnClickListener(null);
        this.f56913e = null;
        this.f56914f.setOnFocusChangeListener(null);
        this.f56914f = null;
        this.f56915g.setOnFocusChangeListener(null);
        this.f56915g = null;
        ((TextView) this.f56916h).removeTextChangedListener(this.f56917i);
        this.f56917i = null;
        this.f56916h = null;
    }

    class f implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SignUpByEmailActivity f56928a;

        f(SignUpByEmailActivity signUpByEmailActivity) {
            this.f56928a = signUpByEmailActivity;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.f56928a.EditTextChanged();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
