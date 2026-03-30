package com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork.ui;

import android.content.Context;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.textfield.TextInputLayout;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class WifiPasswordInputView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f19877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AccessPoint f19878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextInputLayout f19879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EditText f19880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f19881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f19882f;

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if ((i11 != 5 && i11 != 6) || WifiPasswordInputView.this.f19877a == null) {
                return false;
            }
            WifiPasswordInputView.this.f19877a.onClick(textView);
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CharSequence text = WifiPasswordInputView.this.f19881e.getText();
            Context context = WifiPasswordInputView.this.getContext();
            int i11 = p.kasa_2_0_password_field_show;
            if (text.equals(context.getString(i11))) {
                WifiPasswordInputView.this.f19880d.setInputType(BR.monthSelectedListener);
                WifiPasswordInputView.this.f19881e.setText(WifiPasswordInputView.this.getContext().getString(p.kasa_2_0_password_field_hide));
            } else {
                WifiPasswordInputView.this.f19880d.setInputType(BR.location);
                WifiPasswordInputView.this.f19881e.setText(WifiPasswordInputView.this.getContext().getString(i11));
            }
            WifiPasswordInputView.this.f19880d.setSelection(WifiPasswordInputView.this.f19880d.getText().length());
        }
    }

    public WifiPasswordInputView(@NonNull Context context) {
        super(context);
        this.f19882f = new b();
    }

    public void d(TextWatcher textWatcher) {
        this.f19880d.addTextChangedListener(textWatcher);
    }

    public void e() {
        this.f19879c.setErrorEnabled(false);
    }

    public void f() {
        AccessPoint accessPoint;
        if (this.f19880d != null && (accessPoint = this.f19878b) != null) {
            if (TextUtils.isEmpty(accessPoint.getPassword())) {
                this.f19880d.requestFocus();
            } else {
                this.f19880d.setText(this.f19878b.getPassword());
            }
        }
        this.f19880d.setOnEditorActionListener(new a());
    }

    public boolean g() {
        this.f19879c.setErrorEnabled(false);
        if (this.f19878b == null) {
            return false;
        }
        String string = this.f19880d.getText().toString();
        if (this.f19878b.getKeyType() == AccessPointKeyType.WEP) {
            if (string.length() != 5 && string.length() != 13 && string.length() != 10 && string.length() != 26) {
                this.f19879c.setError(getContext().getString(p.error_incorrect_wep_password_length_4_5_ob3));
                return false;
            }
        } else if (this.f19878b.getKeyType() != AccessPointKeyType.NONE) {
            if (string.length() < 8) {
                this.f19879c.setError(getContext().getString(p.error_incorrect_wpa_password_length_4_4_ob3));
                return false;
            }
            if (string.length() > 64) {
                this.f19879c.setError(getContext().getString(p.error_incorrect_wep_password_length_4_5_ob3));
                return false;
            }
        }
        return true;
    }

    public String getEtPassword() {
        return this.f19880d.getText().toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f19879c = (TextInputLayout) findViewById(i.layout_password);
        this.f19880d = (EditText) findViewById(i.et_password);
        TextView textView = (TextView) findViewById(i.tv_show);
        this.f19881e = textView;
        textView.setOnClickListener(this.f19882f);
    }

    public void setAccessPoint(AccessPoint accessPoint) {
        this.f19878b = accessPoint;
    }

    public void setExternalOnClickListener(View.OnClickListener onClickListener) {
        this.f19877a = onClickListener;
    }

    public WifiPasswordInputView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19882f = new b();
    }

    public WifiPasswordInputView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f19882f = new b();
    }
}
