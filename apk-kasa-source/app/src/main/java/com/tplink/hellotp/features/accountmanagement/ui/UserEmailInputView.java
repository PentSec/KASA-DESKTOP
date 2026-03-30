package com.tplink.hellotp.features.accountmanagement.ui;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.common.i;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class UserEmailInputView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EditText f11495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextInputLayout f11496b;

    public UserEmailInputView(Context context) {
        super(context);
    }

    private void f() {
        TextInputLayout textInputLayout = this.f11496b;
        textInputLayout.setHintTextAppearance(textInputLayout.isErrorEnabled() ? q.TextInputLayout_ErrorAppearance : q.TextInputLayout_HintAppearance);
    }

    public void a(TextWatcher textWatcher) {
        this.f11495a.addTextChangedListener(textWatcher);
    }

    public void b(TextView.OnEditorActionListener onEditorActionListener) {
        this.f11495a.setOnEditorActionListener(onEditorActionListener);
    }

    public void c() {
        this.f11496b.setErrorEnabled(false);
        f();
    }

    public boolean d() {
        this.f11496b.setErrorEnabled(false);
        String strTrim = this.f11495a.getText().toString().trim();
        if (i.i(strTrim)) {
            setErrorAndFocus(getContext().getString(p.error_account_empty));
            return false;
        }
        if (!strTrim.contains("@")) {
            setErrorAndFocus(getContext().getString(p.error_valid_email_address));
            return false;
        }
        if (i.h(strTrim)) {
            return true;
        }
        setErrorAndFocus(getContext().getString(p.error_valid_email_address));
        return false;
    }

    public void e() {
        this.f11495a.requestFocus();
    }

    public String getEtEmail() {
        return this.f11495a.getText().toString().trim();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f11496b = (TextInputLayout) findViewById(u7.i.layout_email);
        this.f11495a = (EditText) findViewById(u7.i.et_email);
    }

    public void setErrorAndFocus(String str) {
        this.f11496b.setError(str);
        f();
    }

    public void setEtEmail(String str) {
        if (str == null) {
            return;
        }
        this.f11495a.setText(str);
        this.f11495a.setSelection(str.length());
    }

    public void setOnEditFocusChangedListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f11495a.setOnFocusChangeListener(onFocusChangeListener);
    }

    public UserEmailInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public UserEmailInputView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
