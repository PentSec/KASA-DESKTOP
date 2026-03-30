package com.tplink.hellotp.features.accountmanagement.ui;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.common.i;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class UserPasswordInputView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextInputLayout f11499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditText f11500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f11501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f11502d;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CharSequence text = UserPasswordInputView.this.f11501c.getText();
            Context context = UserPasswordInputView.this.getContext();
            int i11 = p.kasa_2_0_password_field_show;
            if (text.equals(context.getString(i11))) {
                UserPasswordInputView.this.f11500b.setInputType(BR.monthSelectedListener);
                UserPasswordInputView.this.f11501c.setText(UserPasswordInputView.this.getContext().getString(p.kasa_2_0_password_field_hide));
            } else {
                UserPasswordInputView.this.f11500b.setInputType(BR.location);
                UserPasswordInputView.this.f11501c.setText(UserPasswordInputView.this.getContext().getString(i11));
            }
            UserPasswordInputView.this.f11500b.setSelection(UserPasswordInputView.this.f11500b.getText().length());
        }
    }

    public UserPasswordInputView(Context context) {
        super(context);
        this.f11502d = new a();
    }

    private void g() {
        TextInputLayout textInputLayout = this.f11499a;
        textInputLayout.setHintTextAppearance(textInputLayout.isErrorEnabled() ? q.TextInputLayout_ErrorAppearance : q.TextInputLayout_HintAppearance);
    }

    public void c(TextWatcher textWatcher) {
        this.f11500b.addTextChangedListener(textWatcher);
    }

    public void d() {
        this.f11499a.setErrorEnabled(false);
        g();
    }

    public boolean e() {
        this.f11499a.setErrorEnabled(false);
        switch (i.d(this.f11500b.getText().toString())) {
            case 1002:
                setErrorAndFocus(getContext().getString(p.error_password_more_than_30_characters));
                return false;
            case 1003:
                setErrorAndFocus(getContext().getString(p.error_allowed_password));
                return false;
            case 1004:
                setErrorAndFocus(getContext().getString(p.cloud_onboarding_create_an_account_at_least_characters, 6));
                return false;
            default:
                return true;
        }
    }

    public void f() {
        this.f11500b.requestFocus();
    }

    public String getEtPassword() {
        return this.f11500b.getText().toString();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f11499a = (TextInputLayout) findViewById(u7.i.layout_password);
        this.f11500b = (EditText) findViewById(u7.i.et_password);
        TextView textView = (TextView) findViewById(u7.i.tv_show);
        this.f11501c = textView;
        textView.setOnClickListener(this.f11502d);
    }

    public void setEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f11500b.setOnEditorActionListener(onEditorActionListener);
    }

    public void setError(String str) {
        this.f11499a.setError(str);
        g();
    }

    public void setErrorAndFocus(String str) {
        setError(str);
        this.f11500b.requestFocus();
    }

    public void setErrorHintTextColor() {
        this.f11499a.setErrorEnabled(true);
        this.f11499a.setHintTextAppearance(q.TextInputLayout_ErrorAppearance);
    }

    public void setHint(String str) {
        this.f11499a.setHint(str);
    }

    public void setIMEAction(int i11) {
        this.f11500b.setImeOptions(i11);
    }

    public void setOnEditFocusChangedListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f11500b.setOnFocusChangeListener(onFocusChangeListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f11500b.setOnFocusChangeListener(onFocusChangeListener);
    }

    public void setPassword(@NonNull String str) {
        this.f11500b.setText(str);
        this.f11500b.setSelection(str.length());
    }

    public UserPasswordInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11502d = new a();
    }

    public UserPasswordInputView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f11502d = new a();
    }
}
